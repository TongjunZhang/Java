// ******************************************************************
//
// ProdJournalViewTemplate.java
// Copyright 2011 PSI AG. All rights reserved.
// PSI PROPRIETARY/CONFIDENTIAL. Use is subject to license terms
//
// ******************************************************************

package de.psi.metals.gui.vamames.ingotman.panel;

import de.psi.metals.gui.core.appframe.window.creator.ContentViewCreator;
import de.psi.metals.gui.core.wincontent.composition.view.AbstractCompoundView;
import de.psi.metals.gui.core.wincontent.composition.view.ViewIf;
import de.psi.metals.gui.core.wincontent.composition.view.container.SplitOrientation;
import de.psi.metals.gui.core.wincontent.composition.view.container.SplitPosition;
import de.psi.metals.gui.core.wincontent.composition.view.container.SplitTabbedViewContainer;
import de.psi.metals.gui.core.wincontent.composition.view.container.TabbedViewContainer;
import de.psi.metals.gui.core.wincontent.composition.view.container.ViewContainerIf;
import de.psi.metals.gui.core.wincontent.util.DefaultPresentationModes;
import de.psi.metals.gui.core.wincontent.util.DialogUtil;
import de.psi.metals.gui.vamames.ingotman.IngotManDlgInfoProvider;
import de.psi.metals.gui.vamames.ingotman.action.IngotManActionController;
import de.psi.metals.gui.vamames.ingotman.resource.IngotManTxtRes;
import de.psi.pjf.gui.base.basic.util.PresentationMode;
import de.psi.pjf.gui.base.metamodel.PsiGuiBaseModelConstants;
import de.psi.pjf.gui.gui.appframe.window.creator.ListViewCreatorIf;
import de.psi.pjf.gui.gui.appframe.window.creator.annotations.View;
import de.psi.pjf.gui.gui.appframe.window.dialog.ViewId;
import de.psi.pjf.gui.gui.basic.PanelParameterIf;
import de.psi.pjf.gui.gui.control.api.WidgetContextIf;
import de.psi.pjf.gui.gui.pdomodel.ViewHelperIf;
import de.psi.pjf.gui.gui.wincontent.api.ListPresentationModeConstants;
import de.psi.pjf.kernel.contract.ServiceMetaData;

/**
 * This view template is the dialog container for order MD.
 * It's view which summarize the {@link AbstractCompoundView}s of the dialog.
 * It organize these as 'Tabs'. 
 *
 * @author created: vmentzner on 30.06.2011 10:00:00
 * @author last change: $Author: jfan $ on $Date: 2013-12-09 14:49:29 +0800 (周一, 09 十二月 2013) $
 * @version $Revision: 1351 $   
 */
@View( ranking = ServiceMetaData.RANKING_PRODUCT, 
    vendor = ServiceMetaData.VENDOR_PSI_AG, 
    creatorImpl = ContentViewCreator.class, 
    viewType = IngotManViewType.class, 
    fqn = PsiGuiBaseModelConstants.DEFAULT_FQN )
public class IngotManViewTemplate extends AbstractCompoundView{

    protected ViewIf ingotListView;  // -- TOP
    protected ViewId< ListViewCreatorIf > ingotListViewId;

    public IngotManViewTemplate( WidgetContextIf aOwner, ViewHelperIf aHelper,
        PresentationMode aPresentationMode, PanelParameterIf aPanelParameter )
    {
        super( aOwner, aHelper, aPresentationMode, aPanelParameter );
        setTitle( DialogUtil.getTitle( aHelper.getViewId(), IngotManTxtRes.class ) );
        defineViewIds();
    }

    protected void defineViewIds()
    {
    	ingotListViewId = DialogUtil.inheritVariant(IngotManDlgInfoProvider.INGOTMANMAT_LIST_VIEWID, this );
    }

    /**
     * {@inheritDoc}
     */
    @Override
    protected ViewContainerIf createViewContainer()
    {
    	/**
    	 * add by jfan on 2013-10-15 for not loading data while open list view
    	 */
    	PresentationMode listMode = DefaultPresentationModes.getDefaultListMode();
        listMode.andProperties( (short)~ListPresentationModeConstants.MODE_PROPERTY_AUTOLIST );
    	
        ingotListView = createView( ingotListViewId, listMode );
    	//Composite view layout
        SplitTabbedViewContainer viewContainer =
            new SplitTabbedViewContainer( this, SplitOrientation.VERTICAL );
        
        // bottom
        TabbedViewContainer bottomTabbedViewContainer = new TabbedViewContainer( this );
        
        viewContainer.add( ingotListView, SplitPosition.TOP );
        viewContainer.add( bottomTabbedViewContainer, SplitPosition.BOTTOM );
       
        return viewContainer;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    protected void createActionControllers()
    {
        //Register ActionController For the MAT_VD
    	addActionController( ingotListViewId, new IngotManActionController() );
    }

    /**
     * {@inheritDoc} 
     */
    @Override
    protected void establishViewConnections()
    {
        super.establishViewConnections();
    }
}
