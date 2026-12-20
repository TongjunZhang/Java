//******************************************************************
//                                                                 
//  LoadOverviewActionConstraints.java                                               
//  Copyright 2011 PSI AG. All rights reserved.              
//  PSI PROPRIETARY/CONFIDENTIAL. Use is subject to license terms
//                                                                 
// ******************************************************************

package de.psi.metals.shipping.loadoverview.action;

import java.util.List;

import de.psi.metals.gui.core.kernel.MetalsguiServiceMetaData;
import de.psi.metals.gui.core.wincontent.action.ActionConstraintsUtil;
import de.psi.metals.shipping.loadingexecution.action.LoadExecutionActionRes;
import de.psi.metals.shipping.loadingbuilding.action.LoadBuildingActionRes;
import de.psi.metals.shipping.loadoverview.LoadOverviewDlgInfoProvider;
import de.psi.pjf.gui.gui.appframe.window.CommonFrameActionConstants;
import de.psi.pjf.gui.gui.basic.action.ActionConstraintsBuilder;
import de.psi.pjf.gui.gui.basic.action.ActionConstraintsBuilder.ActionEntry;
import de.psi.pjf.gui.gui.basic.action.ActionConstraintsProviderIf.ActionConstraintsRecord;
import de.psi.pjf.gui.gui.basic.action.ActionConstraintsProviderIf;
import de.psi.pjf.kernel.contract.annotation.Service;

/**
 * The action constraints for load overview.
 * 
 * @author created: Mingsheng Bai on May 30, 2011 10:41:22 AM
 * @author last change: $Author: Lchang $ on $Date: 2013-11-22 10:47:49 +0800 (周五, 22 十一月 2013) $
 * @version $Revision: 1154 $
 */
@Service( pid="LoadOverviewActionConstraints",spi = ActionConstraintsProviderIf.class, ranking = MetalsguiServiceMetaData.RANKING_SOLUTION )
public class LoadOverviewActionConstraintsPrj implements ActionConstraintsProviderIf
{
    private final ActionConstraintsBuilder builder = new ActionConstraintsBuilder();

    /**
     * {@inheritDoc}
     */
    public List< ActionConstraintsRecord > getActionConstraints()
    {

        buildLoadOverviewConstraints();
        buildLoadHistoryConstraints();
        return builder.end();
    }

    /**
     * Build constraints for load overview.
     */
    private void buildLoadOverviewConstraints()
    {
        builder.startViewId( LoadOverviewDlgInfoProvider.LOADOVVLOADS_VD_VIEWID );
        builder.addDefaultActions();
        ActionConstraintsUtil.removeEditGroupComplete4Edit( builder );
        ActionEntry objGroup = builder.getAction( CommonFrameActionConstants.OBJECT_MENU );
        //objGroup.addAction( LoadBuildingActionRes.SP_BUILDING_LOADS_RELEASE );
        //objGroup.addAction( LoadBuildingActionRes.SP_BUILDING_LOADS_L4CHECK );
        //objGroup.addAction( LoadBuildingActionRes.SP_BUILDING_LOADS_MOTSPEC );

        //objGroup.addAction( LoadExecutionActionRes.SP_EXECUTION_ASSIGNMOT );
       // objGroup.addAction( LoadExecutionActionRes.SP_EXECUTION_ASSIGNSTAGING );
       // objGroup.addAction( LoadExecutionActionRes.SP_EXECUTION_DIRECTLOAD );
        objGroup.addAction( LoadExecutionActionRes.SP_EXECUTION_START );
       // objGroup.addAction( LoadExecutionActionRes.SP_EXECUTION_INTERRUPT );
        objGroup.addAction( LoadExecutionActionRes.SP_EXECUTION_VERIFY );
        objGroup.addAction( LoadExecutionActionRes.SP_EXECUTION_CLOSE );
        //objGroup.addAction( LoadExecutionActionRes.SP_EXECUTION_SECURE );
        //objGroup.addAction( LoadExecutionActionRes.SP_EXECUTION_REOPEN );
        objGroup.addAction( LoadExecutionActionRes.SP_EXECUTION_FINISH );
    }

    /**
     * build action constraints for load history.
     */
    private void buildLoadHistoryConstraints()
    {
        builder.startViewId( LoadOverviewDlgInfoProvider.LOADHISTORY_LIST_VIEWID );
        builder.addDefaultActions();
        ActionConstraintsUtil.removeEditGroupComplete4Edit( builder );
    }

}
