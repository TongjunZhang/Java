//******************************************************************
//                                                                 
//  PrjFrameModule.java                                               
//  Copyright 2010 PSI AG. All rights reserved.              
//  PSI PROPRIETARY/CONFIDENTIAL. Use is subject to license terms
//                                                                 
// ******************************************************************

package de.psi.metals.gui.vamames.pda;

import de.psi.metals.gui.core.AbstractMetalsguiTopLevelModule;
import de.psi.metals.gui.core.appframe.window.creator.ContentViewCreator;
import de.psi.metals.gui.core.wincontent.composition.view.DynBorderLayoutViewTemplate;
import de.psi.metals.gui.dd.business.DdModelStorageIf; 
import de.psi.metals.gui.pda.MetalsguiPdaStartupModule;
import de.psi.metals.production.pda.common.PesPdaDynBorderLayoutViewTemplate;
import de.psi.metals.production.pda.em.EmPdaDialogInfoProvider;
import de.psi.metals.production.pda.em.config.EmPdaViewConfiguration;
import de.psi.metals.production.pda.ot.OtPdaDialogInfoProvider;
import de.psi.metals.production.pda.ot.config.OtPdaViewConfiguration;
import de.psi.metals.production.pda.pack.PackPdaDialogInfoProvider;
import de.psi.metals.production.pda.pack.config.PackPdaViewConfiguration;
import de.psi.metals.production.pda.pt.PtPdaDialogInfoProvider;
import de.psi.metals.production.pda.pt.config.PtPdaViewConfiguration;
import de.psi.metals.production.pda.sem.CutPlanPdaDialogInfoProvider;
import de.psi.metals.production.pda.sem.SemPdaDialogInfoProvider;
import de.psi.metals.production.pda.sem.action.config.CutPlanPdaViewConfiguration;
import de.psi.metals.production.pda.sem.action.config.SemPdaViewConfiguration;
import de.psi.metals.production.pda.sm.config.SmPdaViewConfiguration;
import de.psi.pjf.gui.base.basic.serviceregistry.ServiceRegistry;
import de.psi.pjf.gui.gui.appframe.window.viewtype.ViewCreatorRegistrationUtil;
import de.psi.pjf.gui.gui.auth.AuthStartupModule;
import de.psi.pjf.gui.gui.auth.NoSecurityStartupModule;
import de.psi.pjf.kernel.contract.ServiceMetaData;
import de.psi.pjf.prop.config.StartupConfigIf;

/**
 * Example of project startup module.
 * 
 * @author created: zliu on Mar 25, 2010 6:15:59 PM
 * @author last change: $Author: Lchang $ on $Date: 2013-12-09 16:05:35 +0800 (周一, 09 十二月 2013) $
 * @version $Revision: 1354 $
 */
public class VamamesPdaAppStartupModule extends AbstractMetalsguiTopLevelModule
{

    public VamamesPdaAppStartupModule()
    {
        addContainedModule( new MetalsguiPdaStartupModule() );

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
    protected void doWire(){
        registerViewTypes();
    }
    
    /**
     * Registers pda viewtypes manually in order to assign them the right
     * view creator.
     */
    @SuppressWarnings( { "unchecked", "rawtypes" } )
    public void registerViewTypes()
    {
        Class contentViewCreatorClass = ContentViewCreator.class;
        
  
        ViewCreatorRegistrationUtil.registerView(
            CutPlanPdaDialogInfoProvider.CUTPLAN_COMPOSITE_VIEWID, 
            DynBorderLayoutViewTemplate.class, 
            ServiceMetaData.RANKING_SOLUTION,
            ServiceMetaData.VENDOR_PSI_AG, 
            contentViewCreatorClass ); 
    }
    protected void doConfigure()
    {
        super.doConfigure();

        StartupConfigIf startupConfig = ServiceRegistry.get( StartupConfigIf.class ); 
        startupConfig.addConfiguration( new CutPlanPdaViewConfiguration().getConfiguration() );        
    }

    @Override
    protected void initAppMenu()
    {
        de.psi.pjf.gui.gui.basic.action.ActionResourceRegistryIf actionResReg = ServiceRegistry.get( de.psi.pjf.gui.gui.basic.action.ActionResourceRegistryIf.class );
        actionResReg.registerProvider( new PdaPrjActionRes() );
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
        ddModelStorage.declareModel( "WTM", "Project specific entity objects" );
        ddModelStorage.declareModel( "WTM-GUI", "Project specific GUI objects" );
        ddModelStorage.declareModel( "PES-S-GUI", "Project specific GUI objects" );
        ddModelStorage.declareModel( "CORE", "OT entity objects" );
        ddModelStorage.declareModel( "MG", "OT GUI objects" );
        ddModelStorage.declareModel( "PES-S", "PES-S" );
        ddModelStorage.declareModel( "PDS", "PDS" );
        ddModelStorage.declareModel( "CORE-GUI", "CORE-GUI" );
        ddModelStorage.declareModel( "OT-GUI", "CORE-GUI" );
        ddModelStorage.declareModel( "OT", "CORE-GUI" );
        ddModelStorage.declareModel( "EM", "CORE-GUI" );
        ddModelStorage.declareModel( "EM-GUI", "CORE-GUI" );
        ddModelStorage.declareModel( "POL", "POL" );
        ddModelStorage.declareModel( "POL-GUI", "POL" );
    }
    
  
}
