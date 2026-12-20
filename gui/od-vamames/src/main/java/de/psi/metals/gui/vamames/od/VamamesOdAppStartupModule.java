//******************************************************************
//                                                                 
//  PrjFrameModule.java                                               
//  Copyright 2010 PSI AG. All rights reserved.              
//  PSI PROPRIETARY/CONFIDENTIAL. Use is subject to license terms
//                                                                 
// ******************************************************************

package de.psi.metals.gui.vamames.od;

import de.psi.metals.gui.core.AbstractMetalsguiTopLevelModule;
import de.psi.metals.gui.dd.business.DdModelStorageIf;
import de.psi.metals.quality.od.MetalsGuiOrderDressingStartupModule;
import de.psi.pjf.gui.base.basic.serviceregistry.ServiceRegistry;
import de.psi.pjf.gui.gui.auth.AuthStartupModule;
import de.psi.pjf.gui.gui.auth.NoSecurityStartupModule;


/**
 * Example of project startup module.
 * 
 * @author created: zliu on Mar 25, 2010 6:15:59 PM
 * @author last change: $Author: LCMiao $ on $Date: 2013-09-18 16:35:37 +0800 (周三, 18 九月 2013) $
 * @version $Revision: 745 $
 */
public class VamamesOdAppStartupModule extends AbstractMetalsguiTopLevelModule
{

    public VamamesOdAppStartupModule()
    {
        addContainedModule( new MetalsGuiOrderDressingStartupModule() );
        
        String property = System.getProperty( "use.auth" );
        boolean useAuth = (property == null || property.equalsIgnoreCase( Boolean.TRUE.toString() ));
        if( useAuth )
        {
            addContainedModule( new AuthStartupModule() );
        }
        else
        {
            addContainedModule( new NoSecurityStartupModule() );
        }        
    }

	@Override
	protected void initAppMenu() {
	}
	
	/**
     * Initializes other things for this module.
     */
    protected void initOthers()
    {
        declareModel4Dd();
        super.initOthers();
    }

    /**
     * For access to office views
     */
    private void declareModel4Dd()
    {
        DdModelStorageIf ddModelStorage = ServiceRegistry.get( DdModelStorageIf.class );

        // // initialize models
//        ddModelStorage.declareModel( "WTM", "Project specific entity objects" );
//        ddModelStorage.declareModel( "WTM-GUI", "Project specific GUI objects" );
//        ddModelStorage.declareModel( "PES-S-GUI", "Project specific GUI objects" );
//        ddModelStorage.declareModel( "CORE", "OT entity objects" );
//        ddModelStorage.declareModel( "MG", "OT GUI objects" );
//        ddModelStorage.declareModel( "PES-S", "PES-S" );
//        ddModelStorage.declareModel( "PDS", "PDS" );
//        ddModelStorage.declareModel( "CORE-GUI", "CORE-GUI" );
//        ddModelStorage.declareModel( "OT-GUI", "CORE-GUI" );
//        ddModelStorage.declareModel( "OT", "CORE-GUI" );
//        ddModelStorage.declareModel( "EM", "CORE-GUI" );
//        ddModelStorage.declareModel( "EM-GUI", "CORE-GUI" );
//        ddModelStorage.declareModel( "POL", "POL" );
//        ddModelStorage.declareModel( "POL-GUI", "POL" );
//        ddModelStorage.declareModel( "OD-GUI", "OD" );
    }

}
