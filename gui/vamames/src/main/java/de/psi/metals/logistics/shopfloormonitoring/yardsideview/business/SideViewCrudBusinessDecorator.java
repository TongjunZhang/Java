//******************************************************************
//                                                                 
//  SideViewCrudBusinessDecorator.java                                               
//  Copyright 2011 PSI AG. All rights reserved.              
//  PSI PROPRIETARY/CONFIDENTIAL. Use is subject to license terms
//                                                                 
// ******************************************************************

package de.psi.metals.logistics.shopfloormonitoring.yardsideview.business;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Connection;
import java.util.List;
import java.util.Map;

import de.psi.metals.gui.core.kernel.MetalsguiServiceMetaData;
import de.psi.metals.gui.core.serveraccess.TxContextIf;
import de.psi.metals.gui.core.serveraccess.TxContextSupportIf;
import de.psi.metals.gui.core.serveraccess.business.MetalsBusinessService;
import de.psi.metals.gui.core.serveraccess.business.Transactional;
import de.psi.metals.logistics.location.LOCATION_VD_Constants;
import de.psi.metals.logistics.location.LocationUtil;
import de.psi.metals.logistics.shopfloormonitoring.business.DLGYARDGRAPHICWTMPRJBusiness;
import de.psi.metals.logistics.shopfloormonitoring.business.TYPRSIDEVIEWCONTEXTUDT;
import de.psi.metals.logistics.shopfloormonitoring.yardsideview.constants.YARDSIDEVIEW_VD_Constants;
import de.psi.pjf.gui.base.basic.serviceregistry.ServiceRegistry;
import de.psi.pjf.gui.base.businessaccess.BusinessRegistryIf;
import de.psi.pjf.gui.base.businessaccess.controller.ControllerUtil;
import de.psi.pjf.gui.base.businessaccess.controller.command.CommandWorkerThread;
import de.psi.pjf.gui.base.dataaccess.crud.CrudBusinessIf;
import de.psi.pjf.gui.base.dataaccess.crud.JobInfo;
import de.psi.pjf.gui.base.dataaccess.crud.model.ListAnswerData;
import de.psi.pjf.gui.base.dataaccess.crud.model.ListRequestData;
import de.psi.pjf.gui.base.dataaccess.dto.DtoEnvelope;
import de.psi.pjf.gui.base.dataaccess.pdo.CompositePkIf;
import de.psi.pjf.gui.base.dataaccess.pdo.PdoWrapperIf;
import de.psi.pjf.gui.base.metamodel.PsiGuiBaseModelConstants;
import de.psi.pjf.log.LogFactory;
import de.psi.pjf.log.LogIf;

//TODO 29.11.2013 MRossoll: PATCH for PBT-PSIMETALSWTM-922 
//Crane terminal: NullPointerException in MaterialRenderer because XLENGTH is NULL
/**
 * Decorate CRUD business for pile correction: Before the read of data starts, something have to prepare in
 * PLSQL layer. A PLSQL call have to start before.
 * 
 * @author created: mrossoll on 21.04.2011 14:26:56
 * @author last change: $Author: Lchang $ on $Date: 2013-12-02 10:17:02 +0800 (周一, 02 十二月 2013) $
 * @version $Revision: 1268 $
 */
@MetalsBusinessService( spi =
{ CrudBusinessIf.class }, fqn = YARDSIDEVIEW_VD_Constants.FQN, ranking = MetalsguiServiceMetaData.RANKING_PRODUCT )
@Transactional
public class SideViewCrudBusinessDecorator implements CrudBusinessIf
{
    public static final int LOCATION_INDEX = 0;

    private static LogIf log = LogFactory.getLogger( SideViewCrudBusinessDecorator.class );
    private BusinessRegistryIf bizRegistry = ServiceRegistry.get( BusinessRegistryIf.class );
    private TxContextSupportIf txContextSup = ServiceRegistry.get( TxContextSupportIf.class );
    private CrudBusinessIf decoratedBiz;
    private BigDecimal PI_DEBUG = new BigDecimal( 1 );

    public SideViewCrudBusinessDecorator( Connection aCon )
    {
        decoratedBiz = bizRegistry.getBusiness( PsiGuiBaseModelConstants.DEFAULT_FQN, CrudBusinessIf.class );
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List< JobInfo > batch( List< JobInfo > aJobList )
    {
        return decoratedBiz.batch( aJobList );
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public DtoEnvelope< Serializable > create( DtoEnvelope< Serializable > aDto )
    {
        return decoratedBiz.create( aDto );
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public DtoEnvelope< Serializable > get( DtoEnvelope< CompositePkIf > aPk )
    {
        return decoratedBiz.get( aPk );
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public ListAnswerData get( String aFqn, ListRequestData aListRequestData )
    {
        TxContextIf txContext = txContextSup.getTxContext();
        Connection con = txContext.getConnection();

        // Convert material list to PLSQL parameter
        final Map< String, Object > threadParams =
            CommandWorkerThread.getCommand( Thread.currentThread() ).getParams();

        List< Object > customParams = getCostumParameter( threadParams );

        TYPRSIDEVIEWCONTEXTUDT sideViewContext = createSideViewContext( customParams );
        DLGYARDGRAPHICWTMPRJBusiness biz = new DLGYARDGRAPHICWTMPRJBusiness( con );
        biz.setsideviewcontext( sideViewContext, PI_DEBUG );

        ListRequestData requestWithoutFilter = new ListRequestData();
        return decoratedBiz.get( aFqn, requestWithoutFilter );
    }

    /**
     * Reads the given parameter and creates and fills TYPRSIDEVIEWCONTEXTUDT.
     */
    protected TYPRSIDEVIEWCONTEXTUDT createSideViewContext( List< Object > aCustomParams )
    {
        Object obj = aCustomParams.get( LOCATION_INDEX );
        if( !(obj instanceof PdoWrapperIf) )
        {
            throw new IllegalStateException( "The first paramter(" + obj.getClass().getSimpleName()
                + ") is not the a pdo! " );
        }
        PdoWrapperIf location = (PdoWrapperIf)obj;
        TYPRSIDEVIEWCONTEXTUDT sideViewContext = createSideViewContext( location );
        return sideViewContext;
    }

    /**
     * Creates and fills a TYPRSIDEVIEWCONTEXTUDT based on the given location.
     */
    protected TYPRSIDEVIEWCONTEXTUDT createSideViewContext( PdoWrapperIf aLocation )
    {
        TYPRSIDEVIEWCONTEXTUDT locContext = new TYPRSIDEVIEWCONTEXTUDT();

        locContext.setFLAGNORMALIZEDVIEWCOORD( "Y" );
        locContext.setFLAGNORMALIZEDVIEWHEIGHT( "Y" );
        locContext.setFLAGNORMALIZEDVIEWWIDTH( "Y" );
        locContext.setFLAGPLACEHOLDERSENABLED( "Y" );
        
        PdoWrapperIf pdoLocation = LocationUtil.extractLocation( aLocation );
        if ( pdoLocation != null )
        {
            locContext.setFELDBEZ( pdoLocation.getString( LOCATION_VD_Constants.FELDBEZ ) );
            locContext.setREIHEBEZ( pdoLocation.getString( LOCATION_VD_Constants.REIHEBEZ ) );
            locContext.setPLATZBEZ( pdoLocation.getString( LOCATION_VD_Constants.PLATZBEZ ) );
            Long layerNo = pdoLocation.getLong( LOCATION_VD_Constants.LAGENR );
            if( layerNo == null )
            {
                locContext.setLAGENR( null );
            }
            else
            {
                locContext.setLAGENR( new BigDecimal(layerNo) );
            }
        }
        String locationId = LocationUtil.buildLocationId( 
            locContext.getFELDBEZ(), 
            locContext.getREIHEBEZ(),
            locContext.getPLATZBEZ(),
            locContext.getLAGENR()==null?null:locContext.getLAGENR().longValue());
        
        log.debug( "SideViewContext will be build with(" + locationId + ")!");

        return locContext;
    }

    @SuppressWarnings( "unchecked" )
    protected List< Object > getCostumParameter( Map< String, Object > aThreadParams )
    {
        String keyLocation = ControllerUtil.getKey4CustomParam( 0 );
        Object costumParams = aThreadParams.get( keyLocation );
        if( costumParams == null )
        {
            throw new IllegalStateException( "The location param is not set, "
                + "fill costum parameter of provider before refresh! " );
        }
        if( !(costumParams instanceof List) )
        {
            throw new IllegalStateException( "The first paramter(" + costumParams.getClass().getSimpleName()
                + ") is not a List! " );
        }
        return (List< Object >)costumParams;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Map< String, String > getCapabilities()
    {
        return decoratedBiz.getCapabilities();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Integer getTotalRowCount( String aFqn, ListRequestData aListRequestData )
    {
        return decoratedBiz.getTotalRowCount( aFqn, aListRequestData );
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void remove( DtoEnvelope< CompositePkIf > aPk )
    {
        decoratedBiz.remove( aPk );
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public DtoEnvelope< Serializable > update( DtoEnvelope< Serializable > aDto )
    {
        return decoratedBiz.update( aDto );
    }

    public CrudBusinessIf getDecoratedBiz()
    {
        return decoratedBiz;
    }

    public TxContextSupportIf getTxContextSup()
    {
        return txContextSup;
    }

    public BusinessRegistryIf getBizRegistry()
    {
        return bizRegistry;
    }

}
