//******************************************************************
//
//  MatListActionController.java
//  Copyright 2011 PSI AG. All rights reserved.
//  PSI PROPRIETARY/CONFIDENTIAL. Use is subject to license terms
//
// ******************************************************************

package de.psi.metals.gui.vamames.ingotman.action;

import java.util.ArrayList;
import java.util.List;

import de.psi.metals.gui.core.controller.RefreshResult;
import de.psi.metals.gui.core.controller.WidgetControllerUtil;
import de.psi.metals.gui.core.wincontent.action.DefaultActionController;
import de.psi.metals.gui.core.wincontent.action.policy.NotEmptySelectionPolicy;
import de.psi.metals.gui.core.wincontent.action.policy.SingleSelectionPolicy;
import de.psi.metals.gui.core.wincontent.composition.view.ViewIf;
import de.psi.metals.gui.core.wincontent.util.DialogUtil;
import de.psi.metals.gui.vamames.ingotman.constants.INGOTMANMAT_VD_Constants;
import de.psi.metals.gui.vamames.ingotman.resource.IngotManTxtRes;
import de.psi.metals.logistics.stockinventory.materialoverview.MaterialDlgInfoProvider;
import de.psi.metals.logistics.stockinventory.materialoverview.constant.MATRELOCATIONMAT_Constants;
import de.psi.metals.logistics.stockinventory.materialoverview.constant.MATRELOCATIONMAT_VD_Constants;
import de.psi.metals.production.business.TYPREREIGNISATTRIBUTUDT;
import de.psi.metals.production.common.EventContextFactory;
import de.psi.metals.production.sm.materialmanagement.business.DLGMATPESPRJControllerIf;
import de.psi.metals.production.sm.materialreceipt.business.DLGMATRECEIPTPESPRJControllerIf;
import de.psi.pjf.gui.base.basic.serviceregistry.ServiceRegistry;
import de.psi.pjf.gui.base.dataaccess.meta.GuiModelManagerIf;
import de.psi.pjf.gui.base.dataaccess.pdo.PdoWrapperFactoryIf;
import de.psi.pjf.gui.base.dataaccess.pdo.PdoWrapperIf;
import de.psi.pjf.gui.base.dataaccess.pdo.PdoWrapperUtil;
import de.psi.pjf.gui.gui.basic.action.ActionId;
import de.psi.pjf.gui.gui.pdomodel.PdmViewIf.PdmDataKind;
import de.psi.pjf.gui.gui.pdomodel.PdoSelectionModelIf;
import de.psi.pjf.gui.gui.wincontent.parameter.EditPanelParameter;

/**
 * @author created: NRogachev on 26.04.2011 15:25:23
 * @author last change: $Author: jfan $ on $Date: 2013-12-09 18:43:46 +0800 (周一, 09 十二月 2013) $
 * @version $Revision: 1359 $
 */
public class IngotManActionController extends DefaultActionController
{
    private final PdoWrapperFactoryIf pdoWrapperFactory = ServiceRegistry.get( PdoWrapperFactoryIf.class );
    private GuiModelManagerIf guiModelManager = ServiceRegistry.get( GuiModelManagerIf.class );
    public IngotManActionController()
    {
        super();
    }

    public IngotManActionController( ViewIf aView )
    {
        super( aView );
    }

    /**
     * See {@link IngotManActionRes#INGOTCONSUMPTION}.
     */
    @ActionId( IngotManActionRes.INGOTCONSUMPTION )
    public void bookOut()
    {
        final ViewIf view = getView();

        ArrayList<PdoWrapperIf> ingotSelectedPdos =(ArrayList)
            view.getViewHelper().getPdoSelectionModel().getSelectedPdos( PdmDataKind.NORMAL );
        
		if (confirmAction(ingotSelectedPdos, "ingotman.consumption.confirmMsg")) {
			for (PdoWrapperIf ingot : ingotSelectedPdos) {
				DLGMATPESPRJControllerIf controller = WidgetControllerUtil
						.createController(DLGMATPESPRJControllerIf.class, view,
								new RefreshResult(view));
				controller
						.bookoutmat(ingot
								.getString(INGOTMANMAT_VD_Constants.ME_ID),
								EventContextFactory.createEventContext(view
										.getViewId()),
								new ArrayList<TYPREREIGNISATTRIBUTUDT>());
			}
		}
    }


    /**
     * See {@link IngotManActionRes#RETURNTOYARD}.
     */
    @ActionId( IngotManActionRes.RETURNTOYARD )
    public void changeLocation()
    {
        // getting wrappers list with selected materials
        List< PdoWrapperIf > selectedMaterials = getSelectedMaterials();
        if( selectedMaterials.size() == 0 )
        {
            throw new IllegalArgumentException( "No materials selected!" );
        }
        EditPanelParameter relocateMaterialParameter = new EditPanelParameter();
        PdoWrapperIf relocateMaterial = getMaterialRelocateWrapper( selectedMaterials );
        relocateMaterialParameter.setPdoWrapper( relocateMaterial );
        DialogUtil.startModalInputDialog( getView(), relocateMaterialParameter,
            MaterialDlgInfoProvider.MATRELOCATIONMAT_VIEWID, null );
        getView().refreshAction();
    }
    
    protected List< PdoWrapperIf > getSelectedMaterials()
    {
        PdoSelectionModelIf selectionModel = getView().getViewHelper().getPdoSelectionModel();
        List< PdoWrapperIf > selectedMaterialsWrappers =
            new ArrayList< PdoWrapperIf >( selectionModel.getSelectedPdos( PdmDataKind.NORMAL ) );
        return selectedMaterialsWrappers;
    }

    protected PdoWrapperIf getMaterialRelocateWrapper( List< PdoWrapperIf > aSelectedMaterialsWrappers )
    {
        // method creating wrapper (with selected materials data) for material relocate dialog

        PdoWrapperIf materialRealocateWrapper = pdoWrapperFactory.get( MATRELOCATIONMAT_Constants.FQN );


        List< PdoWrapperIf > materialsWrappers =
            PdoWrapperUtil.emptyWrapperList( MATRELOCATIONMAT_VD_Constants.FQN );

        for( PdoWrapperIf selectedWrapper : aSelectedMaterialsWrappers )
        {
            PdoWrapperIf materialWrapper = pdoWrapperFactory.get( MATRELOCATIONMAT_VD_Constants.FQN );
            String meId = selectedWrapper.getString( INGOTMANMAT_VD_Constants.ME_ID );
            
            materialWrapper.setValue( MATRELOCATIONMAT_VD_Constants.ME_ID, meId );
            materialsWrappers.add( materialWrapper );
        }
        materialRealocateWrapper.setValue( MATRELOCATIONMAT_Constants.MAT, materialsWrappers );
        return materialRealocateWrapper;
    }

    /**
     * See {@link IngotManActionRes.INGOTCANCELRECEIPT}.
     */
    @ActionId( IngotManActionRes.INGOTCANCELRECEIPT )
    public void cancelReceipt()
    {
        final ViewIf view = getView();

        PdoWrapperIf mat =
            view.getViewHelper().getPdoSelectionModel().getSelectedPdo( PdmDataKind.NORMAL );

        if( confirmAction( mat, "matovv.cancelreceipt.confirmMsg" ) )
        {
            DLGMATRECEIPTPESPRJControllerIf controller =
                WidgetControllerUtil.createController( DLGMATRECEIPTPESPRJControllerIf.class, view,
                    new RefreshResult( view ));
            controller.cancelmatreceipt( mat.getString( INGOTMANMAT_VD_Constants.ME_ID ),
                EventContextFactory.createEventContext( view.getViewId() ),
                new ArrayList< TYPREREIGNISATTRIBUTUDT >() );
        }
    }


    @Override
    protected void configureActionPolicies()
    {
        super.configureActionPolicies();
        addActionPolicy( IngotManActionRes.INGOTCANCELRECEIPT, new SingleSelectionPolicy() );
        addActionPolicy( IngotManActionRes.INGOTCONSUMPTION, new NotEmptySelectionPolicy() );
        addActionPolicy( IngotManActionRes.RETURNTOYARD, new NotEmptySelectionPolicy() );
    }
    
    @Override
    protected void configureActionValidation()
    {
    }

    private final boolean confirmAction( PdoWrapperIf aWrapper, String aResKey )
    {
        String id = aWrapper.getString( INGOTMANMAT_VD_Constants.BEZEICHNUNG );
        return DialogUtil.showConfirmOperationDialog( getView().getComponent(),
        	IngotManTxtRes.getResText( aResKey, id ) );
    }
    
    private final boolean confirmAction( List<PdoWrapperIf> aWrappers, String aResKey )
    {
    	String id = "";
    	for(PdoWrapperIf aWrapper : aWrappers){
    		id+=aWrapper.getString(INGOTMANMAT_VD_Constants.BEZEICHNUNG)+", ";
    	}
        return DialogUtil.showConfirmOperationDialog( getView().getComponent(),
            IngotManTxtRes.getResText( aResKey, id.substring(0,id.length()-2 )) );
    }
}
