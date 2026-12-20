//******************************************************************
//                                                                 
//  ProdControlActionConstraints.java                                               
//  Copyright 2012 PSI AG. All rights reserved.              
//  PSI PROPRIETARY/CONFIDENTIAL. Use is subject to license terms
//                                                                 
// ******************************************************************

package de.psi.metals.quality.qc.prodcontrol.action;

import java.util.List;

import de.psi.metals.gui.core.kernel.MetalsguiServiceMetaData;
import de.psi.metals.gui.core.wincontent.action.ActionConstraintsUtil;
import de.psi.metals.quality.qc.prodcontrol.ProdControlDlgInfoProvider;
import de.psi.pjf.gui.gui.appframe.window.CommonFrameActionConstants;
import de.psi.pjf.gui.gui.basic.action.ActionConstraintsBuilder;
import de.psi.pjf.gui.gui.basic.action.ActionConstraintsProviderIf;
import de.psi.pjf.gui.gui.basic.action.ActionLocation;
import de.psi.pjf.gui.gui.basic.action.ActionConstraintsBuilder.ActionEntry;
import de.psi.pjf.gui.gui.wincontent.CommonContentActionConstants;
import de.psi.pjf.kernel.contract.annotation.Service;

/**
 * All Actionconstraints of Productioncontrol .
 * 
 * @see add further links
 * @author created: THerber on 26.07.2011 17:07:45
 * @author last change: $Author: jli $ on $Date: 2013-11-29 18:50:33 +0800 (周五, 29 十一月 2013) $
 * @version $Revision: 1258 $
 */
@Service(pid= "ProdControlActionConstraints", spi = ActionConstraintsProviderIf.class, ranking = MetalsguiServiceMetaData.RANKING_SOLUTION )
public class ProdControlActionConstraintsPrj extends ProdControlActionConstraints
{

    private final ActionConstraintsBuilder builder = new ActionConstraintsBuilder();

    /**
     * {@inheritDoc}
     */
    public List< ActionConstraintsRecord > getActionConstraints()
    {
        // -- Mat Overview
        buildMatOvvConstraints();
        buildMatRecordConstraints();

        // -- Mat defect
        buildDefectListConstraints();
        buildDefectGraphicConstraints();

        // -- mat History
        buildPoStepDataConstraints();
        buildMatHistoryViewConstraints();
        buildHistQualityOperationsViewConstraints();
        buildSampleViewConstraints();
        buildScrapViewConstraints();
        buildHistDefectViewConstraints();
        buildHistTargetDataViewConstraints();

        // -- Process
        buildTargetDataViewConstraints();
        buildControledBlockViewConstraints();
        buildQualityOperationsViewConstraints();
        buildSamplesViewConstraints();
        buildPoDataViewConstraints();
        buildPoStepDataViewConstraints();

        // -- Mat rework
        buildReworkStepsActionConstraints();
        buildReworkViewConstraints();
        buildReworkTargetDataViewConstraints();

        // -- Quality target
        buildInspectionPlanConstraints();
        buildTestRequirementsConstraints();

        return builder.end();
    }

    protected void buildMatOvvConstraints()
    {
        builder.startViewId( ProdControlDlgInfoProvider.MATPC_LIST_VIEWID );
        builder.addDefaultActions();
        ActionConstraintsUtil.removeEditGroupComplete4List( builder );

        ActionEntry objGroup = builder.getAction( CommonFrameActionConstants.OBJECT_MENU );
        objGroup.addAction( ProdControlActionRes.MATSCRAPQM );
        objGroup.addAction( ProdControlActionRes.MATDISPOQM );
        objGroup.addAction( ProdControlActionRes.MATREGRADEQM );
        objGroup.addAction( ProdControlActionRes.MATERIAL_DEALLOCATE );
        objGroup.addAction( ProdControlActionRes.MATERIAL_UNBLOCK );
        objGroup.addAction( ProdControlActionRes.MATERIAL_REWORK );
        objGroup.addAction( ProdControlActionRes.MATERIAL_REWORK_CANCEL );
        objGroup.addAction( ProdControlActionResPrj.MATERIALDEROGATION_NEW );
        objGroup.addAction( ProdControlActionResPrj.MATERIALDEROGATION_DEL );       
    }

    protected void buildMatRecordConstraints()
    {
        builder.startViewId( ProdControlDlgInfoProvider.MATPC_EDIT_VIEWID );
        builder.addDefaultActions();
        ActionConstraintsUtil.removeEditGroupComplete4Edit( builder );
        // // TODO 15.10.2010 JLippke: later with own actions we have to use the other method
    }

    protected void buildDefectListConstraints()
    {
        builder.startViewId( ProdControlDlgInfoProvider.MATDEFECTPC_LIST_VIEWID );
        builder.addDefaultActions();
        ActionConstraintsUtil.removeEditGroupComplete4List( builder );

        ActionEntry objGroup = builder.getAction( CommonFrameActionConstants.OBJECT_MENU );
        objGroup.addAction( ProdControlActionRes.MATERIALDEFECT_NEW );
        objGroup.addAction( ProdControlActionRes.MATERIALDEFECT_EDIT );
        objGroup.addAction( ProdControlActionRes.MATERIALDEFECT_SETTLE );
    }

    protected void buildDefectGraphicConstraints()
    {
        builder.startViewId( ProdControlDlgInfoProvider.MATDEFECTGRAPHICPC_VIEWID );
    }

    protected void buildPoStepDataConstraints()
    {
        builder.startViewId( ProdControlDlgInfoProvider.PCPOSTEPDATA_MATHIST_EDIT_VIEWID );
        builder.addDefaultActions();
        ActionConstraintsUtil.removeEditGroupComplete4Edit( builder );
        ActionConstraintsUtil.removeNavigationGroupCompleteActionsActions( builder );
    }

    protected void buildMatHistoryViewConstraints()
    {
        builder.startViewId( ProdControlDlgInfoProvider.MATHISTPC_LIST_VIEWID );
        builder.addDefaultActions();
        ActionConstraintsUtil.removeEditGroupComplete4Edit( builder );
    }

    protected void buildHistQualityOperationsViewConstraints()
    {
        builder.startViewId( ProdControlDlgInfoProvider.PCQUALITYOPS_MATHIST_LIST_VIEWID );
        builder.addDefaultActions();
        ActionConstraintsUtil.removeEditGroupComplete4List( builder );
    }

    protected void buildSampleViewConstraints()
    {
        builder.startViewId( ProdControlDlgInfoProvider.PCSAMPLES_MATHIST_LIST_VIEWID );
        builder.addDefaultActions();
        ActionConstraintsUtil.removeEditGroupComplete4List( builder );
    }

    protected void buildScrapViewConstraints()
    {
        builder.startViewId( ProdControlDlgInfoProvider.SCRAPPC_LIST_VIEWID );
        builder.addDefaultActions();
        ActionConstraintsUtil.removeEditGroupComplete4Edit( builder );
    }

    protected void buildHistDefectViewConstraints()
    {
        builder.startViewId( ProdControlDlgInfoProvider.MATHISTDEFECTPC_LIST_VIEWID );
        builder.addDefaultActions();
        ActionConstraintsUtil.removeEditGroupComplete4List( builder );
    }

    protected void buildHistTargetDataViewConstraints()
    {
        builder.startViewId( ProdControlDlgInfoProvider.TARGETDATA_M_PC_LIST_VIEWID );
        builder.addDefaultActions();
        ActionEntry objGroup = builder.getAction( CommonFrameActionConstants.OBJECT_MENU );
        ActionEntry editGroup = objGroup.getAction( CommonContentActionConstants.EDIT_GROUP );
        editGroup.removeAction( CommonContentActionConstants.NEW );
        editGroup.removeAction( CommonContentActionConstants.DELETE );
        editGroup = objGroup.getAction( CommonContentActionConstants.TABLE_EDITGROUP );
        editGroup.removeAction( CommonContentActionConstants.TABLE_INSERT );
        editGroup.removeAction( CommonContentActionConstants.TABLE_DELETE );
    }

    protected void buildReworkTargetDataViewConstraints()
    {
        builder.startViewId( ProdControlDlgInfoProvider.TARGETDATA_PC_VD_RW_VIEWID );
        builder.addDefaultActions();
        ActionEntry objGroup = builder.getAction( CommonFrameActionConstants.OBJECT_MENU );
        objGroup.removeAction( CommonContentActionConstants.EDIT_GROUP );
        ActionEntry editGroup = objGroup.getAction( CommonContentActionConstants.TABLE_EDITGROUP );
        editGroup.removeAction( CommonContentActionConstants.TABLE_INSERT );
        editGroup.removeAction( CommonContentActionConstants.TABLE_DELETE );
    }

    protected void buildTargetDataViewConstraints()
    {
        builder.startViewId( ProdControlDlgInfoProvider.TARGETDATA_PC_LIST_VIEWID );

        builder.addDefaultActions();
        ActionEntry objGroup = builder.getAction( CommonFrameActionConstants.OBJECT_MENU );
        ActionEntry editGroup = objGroup.getAction( CommonContentActionConstants.EDIT_GROUP );
        editGroup.removeAction( CommonContentActionConstants.NEW );
        editGroup.removeAction( CommonContentActionConstants.DELETE );
        editGroup = objGroup.getAction( CommonContentActionConstants.TABLE_EDITGROUP );
        editGroup.removeAction( CommonContentActionConstants.TABLE_INSERT );
        editGroup.removeAction( CommonContentActionConstants.TABLE_DELETE );
    }

    protected void buildControledBlockViewConstraints()
    {
        builder.startViewId( ProdControlDlgInfoProvider.PCCONTROLEDBLOCKS_LIST_VIEWID );
        builder.addDefaultActions();
        ActionConstraintsUtil.removeEditGroupComplete4List( builder );
    }

    protected void buildQualityOperationsViewConstraints()
    {
        builder.startViewId( ProdControlDlgInfoProvider.PCQUALITYOPS_PROCINFO_LIST_VIEWID );
        builder.addDefaultActions();
        ActionConstraintsUtil.removeEditGroupComplete4List( builder );
    }

    protected void buildSamplesViewConstraints()
    {
        builder.startViewId( ProdControlDlgInfoProvider.PCSAMPLES_PROCINFO_LIST_VIEWID );
        builder.addDefaultActions();
        ActionConstraintsUtil.removeEditGroupComplete4List( builder );

        builder.startViewId( ProdControlDlgInfoProvider.SAMPMAT_VIEWID );
        builder.addDefaultActions();
        ActionConstraintsUtil.removeEditGroupComplete4List( builder );
    }

    protected void buildPoDataViewConstraints()
    {
        builder.startViewId( ProdControlDlgInfoProvider.PCPODATA_EDIT_VIEWID );
        builder.addDefaultActions();
        ActionConstraintsUtil.removeEditGroupComplete4Edit( builder );
        ActionConstraintsUtil.removeNavigationGroupCompleteActionsActions( builder );
    }

    protected void buildPoStepDataViewConstraints()
    {
        builder.startViewId( ProdControlDlgInfoProvider.PCPOSTEPDATA_PROCINFO_EDIT_VIEWID );
        builder.addDefaultActions();
        ActionConstraintsUtil.removeEditGroupComplete4Edit( builder );
        ActionConstraintsUtil.removeNavigationGroupCompleteActionsActions( builder );
    }

    protected void buildReworkStepsActionConstraints()
    {
        builder.startViewId( ProdControlDlgInfoProvider.REWORK_ROUTE_STEPS_VIEWID );
        builder.addDefaultActions();
        ActionConstraintsUtil.removeEditGroupComplete4List( builder );

        ActionEntry objGroup = builder.getAction( CommonFrameActionConstants.OBJECT_MENU );
        objGroup.addAction( ProdControlActionRes.REWORK_ADD_STEP );
        objGroup.addAction( ProdControlActionRes.REWORK_REMOVE_STEP );
        objGroup.addAction( ProdControlActionRes.REWORK_ADD_LINE );
        objGroup.addAction( ProdControlActionRes.REWORK_REMOVE_LINE );
        objGroup.addAction( ProdControlActionRes.REWORK_MOVE_STEP_UP );
        objGroup.addAction( ProdControlActionRes.REWORK_MOVE_STEP_DOWN );
        // need to remove Filter
        ActionEntry viewGroup = builder.getAction( CommonFrameActionConstants.VIEW_MENU );
        viewGroup.removeAction( CommonFrameActionConstants.SHOW_FILTER );
    }

    protected void buildReworkViewConstraints()
    {

        builder.startViewId( ProdControlDlgInfoProvider.REWORK_ROUTE_HEAD_VIEWID );
        builder.addDefaultActions();
        ActionConstraintsUtil.removeEditGroupComplete4Edit( builder );
        ActionConstraintsUtil.removeNavigationGroupCompleteActionsActions( builder );

        builder.startViewId( ProdControlDlgInfoProvider.REWORKTEMPLATE_VIEWID );
        builder.addDefaultActions();

        ActionEntry e;
        e = builder.addAction( ProdControlActionRes.REWORK_CANEL_REWORK );
        e.addRepresentation( ActionLocation.CONTENT );
        e = builder.addAction( ProdControlActionRes.REWORK_CREATE_TEPLATE );
        e.addRepresentation( ActionLocation.CONTENT );
        e = builder.addAction( ProdControlActionRes.REWORK_CLOSE );
        e.addRepresentation( ActionLocation.CONTENT );
        e = builder.addAction( ProdControlActionRes.REWORK_NEXT );
        e.addRepresentation( ActionLocation.CONTENT );
        builder.removeAction( CommonContentActionConstants.OK );
        builder.removeAction( CommonContentActionConstants.CLOSE );
    }

    protected void buildInspectionPlanConstraints()
    {
        builder.startViewId( ProdControlDlgInfoProvider.IPLAN2MAT_LIST_VIEWID );
        builder.addDefaultActions();
        ActionConstraintsUtil.removeEditGroupComplete4List( builder );
        ActionEntry viewGroup = builder.getAction( CommonFrameActionConstants.VIEW_MENU );
        viewGroup.removeAction( CommonFrameActionConstants.SHOW_FILTER );
        ActionEntry objGroup = builder.getAction( CommonFrameActionConstants.OBJECT_MENU );
        objGroup.addAction( ProdControlActionRes.QTARGETS_IPLAN_REAPPLY_RULES );
        
        builder.startViewId( ProdControlDlgInfoProvider.POINSPLANCH_LIST_VIEWID );
        builder.addDefaultActions();
        ActionConstraintsUtil.removeEditGroupComplete4List( builder );
        viewGroup = builder.getAction( CommonFrameActionConstants.VIEW_MENU );
        viewGroup.removeAction( CommonFrameActionConstants.SHOW_FILTER );
    }

    protected void buildTestRequirementsConstraints()
    {
        builder.startViewId( ProdControlDlgInfoProvider.TESTREQ_LIST_VIEWID );
        builder.addDefaultActions();
        ActionEntry objGroup = builder.getAction( CommonFrameActionConstants.OBJECT_MENU );
        ActionEntry viewGroup = builder.getAction( CommonFrameActionConstants.VIEW_MENU );
        viewGroup.removeAction( CommonFrameActionConstants.SHOW_FILTER );
        objGroup.addAction( ProdControlActionRes.QTARGETS_REAPPLY_RULES );

        builder.startViewId( ProdControlDlgInfoProvider.TESTSUMMARY2MAT_LIST_VIEWID );
        builder.addDefaultActions();

        objGroup = builder.getAction( CommonFrameActionConstants.OBJECT_MENU );
        ActionConstraintsUtil.removeEditGroupComplete4List( builder );

        viewGroup = builder.getAction( CommonFrameActionConstants.VIEW_MENU );
        viewGroup.removeAction( CommonFrameActionConstants.SHOW_FILTER );

        objGroup.addAction( ProdControlActionRes.QTARGETS_COLLECT_DATA );
        objGroup.addAction( ProdControlActionRes.QTARGETS_NEW_UNPLANNED_INSP );
        objGroup.addAction( ProdControlActionRes.QTARGETS_NEW_UNPLANNED_SAMPLE );
        objGroup.addAction( ProdControlActionRes.QTARGETS_DELETE_TEST );
        objGroup.addAction( ProdControlActionRes.QTARGETS_SELECT_TEST );

        builder.startViewId( ProdControlDlgInfoProvider.RESULT2TEST_LIST_VIEWID );
        builder.addDefaultActions();
        ActionConstraintsUtil.removeEditGroupComplete4List( builder );
        viewGroup = builder.getAction( CommonFrameActionConstants.VIEW_MENU );
        viewGroup.removeAction( CommonFrameActionConstants.SHOW_FILTER );

        builder.startViewId( ProdControlDlgInfoProvider.RESULTSUMMARY2TEST_LIST_VIEWID );
        builder.addDefaultActions();
        ActionConstraintsUtil.removeEditGroupComplete4List( builder );
        objGroup = builder.getAction( CommonFrameActionConstants.OBJECT_MENU );

    }
}
