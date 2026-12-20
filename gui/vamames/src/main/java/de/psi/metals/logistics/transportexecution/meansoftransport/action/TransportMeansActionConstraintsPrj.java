//******************************************************************
//                                                                 
//  TransportMeansActionConstraints.java                                               
//  Copyright 2011 PSI AG. All rights reserved.              
//  PSI PROPRIETARY/CONFIDENTIAL. Use is subject to license terms
//                                                                 
// ******************************************************************

package de.psi.metals.logistics.transportexecution.meansoftransport.action;

import java.util.List;

import de.psi.metals.gui.core.kernel.MetalsguiServiceMetaData;
import de.psi.metals.gui.core.wincontent.action.ActionConstraintsUtil;
import de.psi.metals.logistics.transportexecution.meansoftransport.TransportMeansDlgInfoProvider;
import de.psi.pjf.gui.gui.appframe.window.CommonFrameActionConstants;
import de.psi.pjf.gui.gui.basic.action.ActionConstraintsBuilder;
import de.psi.pjf.gui.gui.basic.action.ActionConstraintsProviderIf;
import de.psi.pjf.gui.gui.basic.action.ActionConstraintsBuilder.ActionEntry;
import de.psi.pjf.gui.gui.wincontent.CommonContentActionConstants;
import de.psi.pjf.kernel.contract.annotation.Service;

/**
 * Action constraints for transport means.
 * 
 * @author created: Mingsheng Bai on Apr 13, 2011 12:03:30 AM
 * @author last change: $Author: Lchang $ on $Date: 2013-11-25 14:13:13 +0800 (周一, 25 十一月 2013) $
 * @version $Revision: 1179 $
 */
@Service( pid="TransportMeansActionConstraints", spi = ActionConstraintsProviderIf.class, ranking = MetalsguiServiceMetaData.RANKING_SOLUTION )
public class TransportMeansActionConstraintsPrj implements ActionConstraintsProviderIf
{

    private final ActionConstraintsBuilder builder = new ActionConstraintsBuilder();

    /**
     * {@inheritDoc}
     */
    public List< ActionConstraintsRecord > getActionConstraints()
    {
        buildTMConstraints();
        buildTMEditConstraints();
        buildTMMatConstraints();
        return builder.end();
    }

    private void buildTMConstraints()
    {
        builder.startViewId( TransportMeansDlgInfoProvider.TRANSPORTMEANS_LIST_VIEWID );
        builder.addDefaultActions();
        ActionConstraintsUtil.removeEditGroupComplete4List( builder );
        ActionEntry objGroup = builder.getAction( CommonFrameActionConstants.OBJECT_MENU );
        objGroup.addAction( TransportMeansActionRes.TM_CREATETM );
        objGroup.addAction( TransportMeansActionRes.TM_DELETETM );
        objGroup.addAction( TransportMeansActionRes.TM_DEREGISTERTM );
        objGroup.addAction( TransportMeansActionRes.TM_REGISTERTM );
        objGroup.addAction( TransportMeansActionRes.TM_SETMOD );
        objGroup.addAction( TransportMeansActionRes.TM_CREATEWO );
        objGroup.addAction( TransportMeansActionRes.TM_UNLOADTM );

        // kw/mr workaround to add actions in project specific version
        extendTMConstraints( objGroup );
    }

    // kw/mr workaround to add actions in project specific version
    protected void extendTMConstraints( ActionEntry aObjGroup )
    {
        // nothing to do here
    }

    private void buildTMEditConstraints()
    {
        builder.startViewId( TransportMeansDlgInfoProvider.TRANSPORTMEANS_EDIT_VIEWID );
        builder.addDefaultActions();
        ActionConstraintsUtil.removeEditGroupComplete4Edit( builder );
        ActionConstraintsUtil.removeNavigationGroupCompleteActionsActions( builder );
    }

    private void buildTMMatConstraints()
    {
        builder.startViewId( TransportMeansDlgInfoProvider.TRANSPORTMEANSMAT_LIST_VIEWID );
        builder.addDefaultActions();
        ActionConstraintsUtil.removeEditGroupComplete4Edit( builder );
        ActionConstraintsUtil.removeNavigationGroupCompleteActionsActions( builder );

        ActionEntry objGroup = builder.getAction( CommonFrameActionConstants.OBJECT_MENU );
        objGroup.removeAction( CommonContentActionConstants.REFRESH );
        ActionEntry viewGroup = builder.getAction( CommonFrameActionConstants.VIEW_MENU );
        viewGroup.removeAction( CommonFrameActionConstants.SHOW_FILTER );
    }

}


