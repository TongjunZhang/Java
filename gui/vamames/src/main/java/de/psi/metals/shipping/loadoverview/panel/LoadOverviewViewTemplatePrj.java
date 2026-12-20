//******************************************************************
//                                                                 
//  LoadOverviewViewTemplate.java                                               
//  Copyright 2011 PSI AG. All rights reserved.              
//  PSI PROPRIETARY/CONFIDENTIAL. Use is subject to license terms
//                                                                 
// ******************************************************************

package de.psi.metals.shipping.loadoverview.panel;

import de.psi.metals.gui.core.appframe.window.creator.ContentViewCreator;
import de.psi.metals.gui.core.wincontent.composition.view.AbstractCompoundView;
import de.psi.metals.gui.core.wincontent.composition.view.ViewIf;
import de.psi.metals.gui.core.wincontent.composition.view.container.BorderLayoutPosition;
import de.psi.metals.gui.core.wincontent.composition.view.container.BorderLayoutVariant;
import de.psi.metals.gui.core.wincontent.composition.view.container.DynBorderLayoutViewContainer;
import de.psi.metals.gui.core.wincontent.composition.view.container.ViewContainerIf;
import de.psi.metals.gui.core.wincontent.util.DialogUtil;
import de.psi.metals.shipping.loadingexecution.action.LoadPgLoadsExecutionActionController;
import de.psi.metals.shipping.loadingbuilding.action.LoadPgLoadsBuildingActionController;
import de.psi.metals.shipping.loadoverview.LoadOverviewDlgInfoProvider;
import de.psi.metals.shipping.loadoverview.LoadOverviewViewType;
import de.psi.metals.shipping.resource.ShippingTxtRes;
import de.psi.pjf.gui.base.basic.util.PresentationMode;
import de.psi.pjf.gui.base.metamodel.PsiGuiBaseModelConstants;
import de.psi.pjf.gui.gui.appframe.window.creator.ListViewCreatorIf;
import de.psi.pjf.gui.gui.appframe.window.creator.annotations.View;
import de.psi.pjf.gui.gui.appframe.window.dialog.ViewId;
import de.psi.pjf.gui.gui.basic.PanelParameterIf;
import de.psi.pjf.gui.gui.basic.mediator.MediatorFlavourIf;
import de.psi.pjf.gui.gui.control.api.WidgetContextIf;
import de.psi.pjf.gui.gui.mediator.ListNavigationIf;
import de.psi.pjf.gui.gui.pdomodel.ViewHelperIf;
import de.psi.pjf.kernel.contract.ServiceMetaData;

/**
 * View template for Loads Overview screen.
 * 
 * @author created: PPalacios on 13-03-2013 11:53:42
 * @author last change: $Author: Lchang $ on $Date: 2013-11-22 10:47:49 +0800 (周五, 22 十一月 2013) $
 * @version $Revision: 1154 $
 */
@View( pid="LoadOverviewViewTemplate", ranking = ServiceMetaData.RANKING_SOLUTION, creatorImpl = ContentViewCreator.class, viewType = LoadOverviewViewType.class, fqn = PsiGuiBaseModelConstants.DEFAULT_FQN )
public class LoadOverviewViewTemplatePrj extends AbstractCompoundView
{
    private static final long serialVersionUID = 1L;
    protected ViewIf loadOvvView;
    protected ViewIf loadOvvLoadView;
    protected ViewIf loadHistoryView;

    protected ViewId< ListViewCreatorIf > loadOverviewViewId;
    protected ViewId< ListViewCreatorIf > loadOvvLoadViewId;
    protected ViewId< ListViewCreatorIf > loadHistoryViewId;

    public LoadOverviewViewTemplatePrj( WidgetContextIf aOwner, ViewHelperIf aHelper,
        PresentationMode aPresentationMode, PanelParameterIf aPanelParameter )
    {
        super( aOwner, aHelper, aPresentationMode, aPanelParameter );
        setTitle( DialogUtil.getTitle( aHelper.getViewId(), ShippingTxtRes.class ) );
        defineViewIds();
    }

    protected void defineViewIds()
    {
        loadOverviewViewId =
            DialogUtil.inheritVariant( LoadOverviewDlgInfoProvider.LOADOVVLOADS_VD_VIEWID, this );
        loadOvvLoadViewId =
            DialogUtil.inheritVariant( LoadOverviewDlgInfoProvider.LOADOVVLOADCONTENT_VD_VIEWID, this );
        loadHistoryViewId =
            DialogUtil.inheritVariant( LoadOverviewDlgInfoProvider.LOADHISTORY_LIST_VIEWID, this );
    }

    @Override
    protected void createActionControllers()
    {
        addActionController( loadOverviewViewId, new LoadPgLoadsBuildingActionController() );
        addActionController( loadOverviewViewId, new LoadPgLoadsExecutionActionController() );
    }

    @Override
    protected ViewContainerIf createViewContainer()
    {
        loadOvvView = createView( loadOverviewViewId );
        loadOvvLoadView = createView( loadOvvLoadViewId );
        loadHistoryView = createView( loadHistoryViewId );

        DynBorderLayoutViewContainer container =
            new DynBorderLayoutViewContainer( this, BorderLayoutVariant.NORTH_SOUTH_WEST_EAST );
        container.add( loadOvvView, BorderLayoutPosition.NORTH );
        container.add( loadOvvLoadView, BorderLayoutPosition.SOUTH );
        //container.add( loadHistoryView, BorderLayoutPosition.SOUTH );

        return container;
    }

    @Override
    protected void establishViewConnections()
    {
        // Publishing of shipping programs
        MediatorFlavourIf loadsProgramsListFlav = createFlavour( loadOvvView.getViewId() );
        loadOvvLoadView.startListening( ListNavigationIf.class, loadsProgramsListFlav );
        //loadHistoryView.startListening( ListNavigationIf.class, loadsProgramsListFlav );
        loadOvvView.startPublishing( ListNavigationIf.class, loadsProgramsListFlav );

        super.establishViewConnections();
    }

}
