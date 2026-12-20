//******************************************************************
//                                                                 
//  TransportMeansViewTemplate.java                                               
//  Copyright 2011 PSI AG. All rights reserved.              
//  PSI PROPRIETARY/CONFIDENTIAL. Use is subject to license terms
//                                                                 
// ******************************************************************

package de.psi.metals.logistics.transportexecution.meansoftransport.panel;

import de.psi.metals.gui.core.appframe.window.creator.ContentViewCreator;
import de.psi.metals.gui.core.wincontent.action.support.FilterActionController;
import de.psi.metals.gui.core.wincontent.action.support.NavigationActionController;
import de.psi.metals.gui.core.wincontent.composition.view.AbstractCompoundView;
import de.psi.metals.gui.core.wincontent.composition.view.ViewIf;
import de.psi.metals.gui.core.wincontent.composition.view.container.SplitOrientation;
import de.psi.metals.gui.core.wincontent.composition.view.container.SplitPosition;
import de.psi.metals.gui.core.wincontent.composition.view.container.SplitViewContainer;
import de.psi.metals.gui.core.wincontent.composition.view.container.TabbedViewContainer;
import de.psi.metals.gui.core.wincontent.composition.view.container.ViewContainerIf;
import de.psi.metals.gui.core.wincontent.util.DialogUtil;
import de.psi.metals.logistics.TransportMeansActionControllerPrj;
import de.psi.metals.logistics.transportexecution.meansoftransport.TransportMeansDlgInfoProvider;
import de.psi.metals.logistics.transportexecution.meansoftransport.TransportMeansViewType;
import de.psi.metals.logistics.transportexecution.meansoftransport.action.TransportMeansActionController;
import de.psi.metals.logistics.transportexecution.resource.TransportExecutionTxtRes;
import de.psi.pjf.gui.base.basic.util.PresentationMode;
import de.psi.pjf.gui.base.metamodel.PsiGuiBaseModelConstants;
import de.psi.pjf.gui.gui.appframe.window.creator.EditViewCreatorIf;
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
 * This view template for Transport Means overview.
 * 
 * @author created: Mingsheng Bai on Apr 12, 2011 8:03:06 PM
 * @author last change: $Author: Lchang $ on $Date: 2013-11-25 14:13:13 +0800 (周一, 25 十一月 2013) $
 * @version $Revision: 1179 $
 */
@View( pid="TransportMeansViewTemplate",ranking = ServiceMetaData.RANKING_SOLUTION, creatorImpl = ContentViewCreator.class, viewType = TransportMeansViewType.class, fqn = PsiGuiBaseModelConstants.DEFAULT_FQN )
public class TransportMeansViewTemplatePrj extends AbstractCompoundView
{

    private static final long serialVersionUID = 1L;
    private ViewIf tmOvvView;
    private ViewIf tmRecView;
    private ViewIf tmMatDetailsView;

    // kw/mr workaround to add actions in project specific version
    protected ViewId< ListViewCreatorIf > tmOvvViewId;
    protected ViewId< EditViewCreatorIf > tmRecViewId;
    protected ViewId< ListViewCreatorIf > tmMatDetailsViewId;

    private static String TYPESPLITITLE = "typeSplit";

    public TransportMeansViewTemplatePrj( WidgetContextIf aOwner, ViewHelperIf aHelper,
        PresentationMode aPresentationMode, PanelParameterIf aPanelParameter )
    {
        super( aOwner, aHelper, aPresentationMode, aPanelParameter );

        setTitle( DialogUtil.getTitle( aHelper.getViewId(), TransportExecutionTxtRes.class ) );
        defineViewIds();
    }

    protected void defineViewIds()
    {
        tmOvvViewId =
            DialogUtil.inheritVariant( TransportMeansDlgInfoProvider.TRANSPORTMEANS_LIST_VIEWID, this );
        tmRecViewId =
            DialogUtil.inheritVariant( TransportMeansDlgInfoProvider.TRANSPORTMEANS_EDIT_VIEWID, this );
        tmMatDetailsViewId =
            DialogUtil.inheritVariant( TransportMeansDlgInfoProvider.TRANSPORTMEANSMAT_LIST_VIEWID, this );
    }

    /**
     * {@inheritDoc}
     */
    @Override
    protected ViewContainerIf createViewContainer()
    {

        tmOvvView = createView( tmOvvViewId );
        tmRecView = createView( tmRecViewId );
        tmMatDetailsView = createView( tmMatDetailsViewId );

        TabbedViewContainer tabContainer = new TabbedViewContainer( this );

        tabContainer.add( tmOvvView, null );
        tabContainer.add( tmRecView, null );

        SplitViewContainer typeSplit = new SplitViewContainer( this, SplitOrientation.VERTICAL );

        typeSplit.add( tabContainer, SplitPosition.TOP );
        typeSplit.add( tmMatDetailsView, SplitPosition.BOTTOM );
        typeSplit.setTitle( TransportExecutionTxtRes.getTitle( TYPESPLITITLE ) );

        return typeSplit;
    }

    @Override
    protected void createActionControllers()
    {
        addActionController( tmOvvViewId, new NavigationActionController() );
        addActionController( tmOvvViewId, new FilterActionController() );
        addActionController( tmOvvViewId, new TransportMeansActionControllerPrj() );

        addActionController( tmMatDetailsViewId, new NavigationActionController() );
        addActionController( tmMatDetailsViewId, new FilterActionController() );
    }

    /**
     * {@inheritDoc}
     */
    @Override
    protected void establishViewConnections()
    {
        MediatorFlavourIf tmOVViewFlav = createFlavour( tmOvvViewId );
        tmMatDetailsView.startListening( ListNavigationIf.class, tmOVViewFlav );
        tmRecView.startListening( ListNavigationIf.class, tmOVViewFlav );
        tmOvvView.startPublishing( ListNavigationIf.class, tmOVViewFlav );
        super.establishViewConnections();
    }
}
