// ******************************************************************
//
// DbModule.java
// Copyright 2009 PSI AG. All rights reserved.
// PSI PROPRIETARY/CONFIDENTIAL. Use is subject to license terms
//
// ******************************************************************

package de.psi.metals.gui.core.serveraccess.db;

import java.awt.HeadlessException;
import java.io.UnsupportedEncodingException;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.List;

import javax.sql.DataSource;
import javax.swing.JOptionPane;

import org.hibernate.Session;

import de.psi.metals.gui.core.dataaccess.mapping.MappingManagerIf;
import de.psi.metals.gui.core.resource.CoreExceptionKeys;
import de.psi.metals.gui.core.serveraccess.DbModuleCfg;
import de.psi.metals.gui.core.serveraccess.DbModuleListenerIf;
import de.psi.metals.gui.core.serveraccess.DbSessionInitInfo;
import de.psi.metals.gui.core.serveraccess.LogicalDbSourceMgrIf;
import de.psi.metals.gui.core.serveraccess.TxContextIf;
import de.psi.metals.gui.core.serveraccess.TxContextSupportIf;
import de.psi.metals.gui.core.serveraccess.TxRunnableIf;
import de.psi.metals.gui.crypto.DbModuleMgr;
import de.psi.pjf.exc.SystemException;
import de.psi.pjf.gui.base.basic.serviceregistry.ServiceRegistry;
import de.psi.pjf.gui.base.lifecycle.SplashScreenIf;
import de.psi.pjf.log.LogFactory;
import de.psi.pjf.log.LogIf;
import de.psi.pjf.mda.metamodel.repository.ModelDescriptor;

/**
 * Database module management implementation class.
 * <p>
 * This class does not care about synchronisation. It assumes that the caller will do this (in this case the
 * {@link LogicalDbSourceMgrIf} implementation and the frameworks window management itself. Closing during
 * running transactions is possible but could lead to data base exceptions. But this class should not set the
 * corresponding local variables to null to prevent strange errors in these cases.
 *
 * @author created: zliu on 2009-12-21
 * @author last change: $Author: JBFan $ on $Date: 2009-12-29$
 * @version $Revision: 3178 $
 */
public class DbModule implements DbModuleIf
{

    private static LogIf log = LogFactory.getLogger( DbModule.class );

    private TxContextSupportIf txContextSupport = ServiceRegistry.get( TxContextSupportIf.class );

    private DbSessionInitInfo dbSessionInitInfo;
    private List< DbModuleListenerIf > listeners = new ArrayList< DbModuleListenerIf >();

    private DbModuleCfg dbModuleCfg;
    private DataSourceFactoryIf dataSourceFactory = ServiceRegistry.get( DataSourceFactoryIf.class );
    private DataSourceWrapperIf dataSourceWrapper;
    private TxRunnerFactoryIf txRunnerFactory = ServiceRegistry.get( TxRunnerFactoryIf.class );
    private boolean opened = false;
    /** This class initializes the mapping manager (hibernate mapping and session factory) on a
     * second thread. In case of an error of the DB login which is faster than the mapping init
     * this variable is used to prevent the init of the mapping manager. Otherwise this could
     * lead to memory leaks because no one would clean up the resources of the mapping manager.
     * Through this solution the user of DB module does not have to care about resources in error
     * situations.*/
    private boolean errorOnOpen = false;
    private MappingManagerIf mappingManager;

    private Boolean mappingsDone;

    private SplashScreenIf splashScreen = ServiceRegistry.get( SplashScreenIf.class );

    /**
     * Constructor.
     *
     * @param aDbModuleCfg
     */
    public DbModule( DbModuleCfg aDbModuleCfg, MappingManagerIf aMappingManager )
    {
        if( aDbModuleCfg == null )
        {
            throw new IllegalArgumentException( "Argument aDbModuleCfg must not be null" );
        }
        dbModuleCfg = aDbModuleCfg;
        if( aMappingManager == null )
        {
            throw new IllegalArgumentException( "Argument aMappingManager must not be null" );
        }
        mappingManager = aMappingManager;
    }

    public void close()
    {
        if( !isOpened() )
        {
            throw new IllegalStateException( " Database module is not opened" );
        }
        mappingManager.close();
        dataSourceWrapper.closeDataSource();
        opened = false;
    }

    private Connection getConnection()
    {
        try
        {
            Connection connection = getDataSource().getConnection();

            return connection;
        }
        catch( SQLException e )
        {
            throw new SystemException( e,
                CoreExceptionKeys.SERVERACCESS_DBMODULE_GET_CONNECTION_FROM_DATASOURCE_FAILED,
                e.getMessage() );
        }
    }

    public void open( DbSessionInitInfo aDbSessionInitInfo )
    {
        if( isOpened() )
        {
            throw new IllegalStateException( "Database module is already opened" );
        }
        if( aDbSessionInitInfo == null )
        {
            throw new IllegalArgumentException( "Argument aDbSessionInitInfo can not be null" );
        }
        this.dbSessionInitInfo = aDbSessionInitInfo;

        errorOnOpen = false;

        log.info( "Opening DbModule [" + dbModuleCfg.getDbModuleId() + "]" );
        splashScreen.setInitPhaseString("connecting to server: " + dbModuleCfg.getDbModuleId(), 0);
        // we initialize the mappings and build the session factory in parallel to opening the DB
        // because creating the session factory is a quite expensive operation -> it may take up to
        // 2s.
        mappingsDone = false;
        initializeMappingsAsync();
        try
        {
            dataSourceWrapper = dataSourceFactory.createDataSource( dbModuleCfg, dbSessionInitInfo );
            dataSourceWrapper.addDbSourceListener( new DbSourceListenerIf()
            {

                @Override
                public void connectionOpened( DbModuleCfg aDbModuleCfg, Connection aConnection )
                {
                    fireConnectionOpened( aConnection );
                }

                @Override
                public void connectionAcquired( DbModuleCfg aDbModuleCfg, Connection aConnection )
                {
                    fireConnectionAcquired( aConnection );
                }

                @Override
                public void connectionReleased( DbModuleCfg aDbModuleCfg )
                {
                    fireConnectionReleased();
                }

            } );
            dataSourceWrapper.openDataSource();
        }
        catch( Exception e )
        {
            synchronized( mappingsDone )
            {
                //see variable comment
                errorOnOpen = true;
                if( mappingsDone )
                {
                    mappingManager.close();
                }
            }

            /**
             * Just throw exception, LogicalDbSourceMgr will care about it's mandatory or not.
             */
            throw new SystemException( e, CoreExceptionKeys.SERVERACCESS_DBMODULE_CANNOT_OPEN_EXC,
                dbModuleCfg.getDbModuleId(), e.getMessage() );
        }

        opened = true;

        // synchronize with the initialize mapping thread
        if( !mappingsDone )
        {
            synchronized( mappingsDone )
            {
                if( !mappingsDone )
                {
                    mappingManager.init();
                    mappingsDone = true;
                }
            }
        }
    }

    private void initializeMappingsAsync()
    {
        //see variable comment
        if( mappingsDone || errorOnOpen )
        {
            return;
        }
        Runnable r = new Runnable()
        {

            @Override
            public void run()
            {
                synchronized( mappingsDone )
                {
                    if( mappingsDone || errorOnOpen )
                    {
                        return;
                    }
                    mappingManager.init();
                    mappingsDone = true;
                }
            }

        };
        new Thread( r ).start();
    }

    public String getDbModuleId()
    {
        return dbModuleCfg.getDbModuleId();
    }

    @Override
    public boolean isOpened()
    {
        return opened;
    }

    @Override
    public void reinit( DbSessionInitInfo aDbSessionInitInfo )
    {
        // reinit all connections without closing the module.
        if( aDbSessionInitInfo == null )
        {
            throw new IllegalArgumentException( "Argument aDbSessionInitInfo can not be null" );
        }
        this.dbSessionInitInfo = aDbSessionInitInfo;
        dataSourceWrapper.reinitDataSource( aDbSessionInitInfo );

        // set db module opened and rebuild session factory.
        opened = true;
    }

    @Override
    public void reinitMappings()
    {
        long startTime = System.currentTimeMillis();
        // TODO 16.11.2010 tchrzan: we don't have to reinit mappings if we use the cache for the mappings.
        // this means cache is a concept known to db module and not a private staff of the provider??
        // if we use cache and the cache has been changed since we used for the first connect
        // or to get very sure we could compare the configuration current and new: if they have the same
        // # of mappings then we don't have to build the session factory

        log.debug( "reinitializing mapping for db module: " + getDbModuleId() );

        mappingManager.init();

        opened = true;

        long duration = System.currentTimeMillis() - startTime;
        log.info( "Reinit Hibernate mappings used (ms): " + duration );
    }

    @Override
    public void addMappings( ModelDescriptor[] aDescriptors )
    {
        mappingManager.addMappings( aDescriptors );

        opened = true;
    }

    @Override
    public void runTransaction( TxRunnableIf aTxRunnable)
    {
        Connection connection = getConnection();
        Session hibernateSession = null;
        try
        {
			if (!DbModuleMgr.hasLic(connection, null)) {
				try {
					JOptionPane.showMessageDialog(null, DbModuleMgr
							.getWarningMessage(new StringBuffer(
									DbModuleMgr.expiredMsg)), null,
							JOptionPane.ERROR_MESSAGE);
				} catch (HeadlessException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				} catch (UnsupportedEncodingException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
            log.debug( "db module +" + dbModuleCfg.getDbModuleId() + ", start transaction" );
            hibernateSession = mappingManager.getSessionFactory().openSession( connection );
            MyTxContext txContext = new MyTxContext( connection, hibernateSession );
            TxRunnerIf txRunner = txRunnerFactory.create( txContext, dbModuleCfg );
            txContext.setTxRunner( txRunner );
            // set txContext so it is available for transaction proxys of the
            // business classes
            txContextSupport.setTxContext( txContext );

            txRunner.runTransaction( aTxRunnable );

            fireConnectionReleased();
        }
        finally
        {
            log.debug( "db module +" + dbModuleCfg.getDbModuleId() + ", finish transaction" );
            txContextSupport.removeTxContext();
            // closing hibernate session to detach object of this session
            try
            {
                if( hibernateSession != null )
                {
                    hibernateSession.close();
                }
            }
            catch( Throwable e )
            {
                // not that much we can do
                log.error( "Error closing a hibernate session", e );
            }
            // return the connection to the connection pool
            try
            {
                // if somebody else already closed it this is doing nothing
                connection.close();
            }
            catch( Throwable e )
            {
                // not that much we can do
                log.error( "Error closing a connection (returning to pool)", e );
            }
        }
    }

    @Override
    public void addDbModuleListener( DbModuleListenerIf aListener )
    {
        // avoid duplicates
        synchronized( listeners )
        {
            if( !listeners.contains( aListener ) )
            {
                listeners.add( aListener );
            }
        }
    }

    @Override
    public void removeDbModuleListener( DbModuleListenerIf aListener )
    {
        // this is silent if the listener is not in the list
        synchronized( listeners )
        {
            listeners.remove( aListener );
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void removeAllDbModuleListeners()
    {
        synchronized( listeners )
        {
            listeners.clear();
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public DataSource getDataSource()
    {
        if( !isOpened() )
        {
            throw new IllegalStateException( "Database module is not opened" );
        }
        return dataSourceWrapper.getDataSource();
    }

    /**
     * Return the listener list as array (copy) to prevent {@link ConcurrentModificationException}, for the
     * case that other threads add new listeners during the current firing.
     */
    private DbModuleListenerIf[] getDbModuleListeners()
    {
        DbModuleListenerIf[] listenerArray;
        synchronized( listeners )
        {
            listenerArray = new DbModuleListenerIf[ listeners.size() ];
            listenerArray = listeners.toArray( listenerArray );
            return listenerArray;
        }
    }

    private void fireConnectionOpened( Connection aConnection )
    {
        for( DbModuleListenerIf listener : getDbModuleListeners() )
        {
            listener.connectionOpened( dbModuleCfg, aConnection );
        }
    }

    private void fireConnectionAcquired( Connection aConnection )
    {
        for( DbModuleListenerIf listener : getDbModuleListeners() )
        {
            listener.connectionAcquired( dbModuleCfg, aConnection );
        }
    }

    private void fireConnectionReleased()
    {
        for( DbModuleListenerIf listener : getDbModuleListeners() )
        {
            listener.connectionReleased( dbModuleCfg );
        }
    }

    private void fireTransactionStarted( TxContextIf aTxContext )
    {
        for( DbModuleListenerIf listener : getDbModuleListeners() )
        {
            listener.transactionStarted( dbModuleCfg, aTxContext );
        }
    }

    private void fireTransactionBeforeFinish( TxContextIf aTxContext )
    {
        for( DbModuleListenerIf listener : getDbModuleListeners() )
        {
            listener.transactionBeforeFinish( dbModuleCfg, aTxContext );
        }
    }

    private void fireTransactionFinished()
    {
        for( DbModuleListenerIf listener : getDbModuleListeners() )
        {
            listener.transactionFinished( dbModuleCfg );
        }
    }

    private void fireTransactionRolledback()
    {
        for( DbModuleListenerIf listener : getDbModuleListeners() )
        {
            listener.transactionRolledback( dbModuleCfg );
        }
    }

    private class MyTxContext implements TxContextIf, TxListenerIf
    {

        private Connection connection;
        private Session hibernateSession;
        private TxRunnerIf txRunner;

        MyTxContext( Connection aConnection, Session aHibernateSession )
        {
            connection = aConnection;
            hibernateSession = aHibernateSession;
        }

        @Override
        public String getDbModuleId()
        {
            return DbModule.this.getDbModuleId();
        }

        void setTxRunner( TxRunnerIf aTxRunner )
        {
            txRunner = aTxRunner;
            txRunner.addTxListener( this );
        }

        @Override
        public Connection getConnection()
        {
            return connection;
        }

        @Override
        public Session getHibernateSession()
        {
            return hibernateSession;
        }

        @Override
        public void runSubTransaction( TxRunnableIf aTxRunnable )
        {
            txRunner.runSubTransaction( aTxRunnable );
        }

        @Override
        public void transactionBeforeFinish( DbModuleCfg aDbModuleCfg, TxContextIf aTxContextIf )
        {
            fireTransactionBeforeFinish( aTxContextIf );
        }

        @Override
        public void transactionFinished( DbModuleCfg aDbModuleCfg )
        {
            fireTransactionFinished();
        }

        @Override
        public void transactionRolledback( DbModuleCfg aDbModuleCfg )
        {
            fireTransactionRolledback();
        }

        @Override
        public void transactionStarted( DbModuleCfg aDbModuleCfg, TxContextIf aTxContextIf )
        {
            fireTransactionStarted( aTxContextIf );
        }
    }
}
