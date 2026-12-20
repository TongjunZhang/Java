//******************************************************************
//
//  MaterialManagementActionConstraints.java
//  Copyright 2011 PSI AG. All rights reserved.
//  PSI PROPRIETARY/CONFIDENTIAL. Use is subject to license terms
//
// ******************************************************************

package de.psi.metals.gui.vamames.production.sm.materialmanagement.action;

import java.util.List;

import de.psi.metals.gui.core.kernel.MetalsguiServiceMetaData;
import de.psi.metals.gui.core.wincontent.action.ActionConstraintsUtil;
import de.psi.metals.production.sm.materialmanagement.MaterialManagementDlgInfoProvider;
import de.psi.metals.production.sm.materialmanagement.action.MaterialManagementActionConstraints;
import de.psi.metals.production.sm.materialmanagement.action.MaterialManagementActionRes;
import de.psi.pjf.gui.gui.appframe.window.CommonFrameActionConstants;
import de.psi.pjf.gui.gui.basic.action.ActionConstraintsBuilder;
import de.psi.pjf.gui.gui.basic.action.ActionConstraintsBuilder.ActionEntry;
import de.psi.pjf.gui.gui.basic.action.ActionConstraintsProviderIf;
import de.psi.pjf.gui.gui.wincontent.CommonContentActionConstants;
import de.psi.pjf.kernel.contract.annotation.Service;

/**
 * The constraints for material management actions.
 *
 * @author created: mkaratayev on 18.04.2011 17:35:54
 * @author last change: $Author: xpeng $ on $Date: 2013-11-11 12:50:50 +0800 (周一, 11 十一月 2013) $
 * @version $Revision: 1039 $
 */
@Service(pid="MaterialManagementActionConstraints", spi = ActionConstraintsProviderIf.class, ranking = MetalsguiServiceMetaData.RANKING_SOLUTION )
public class MaterialManagementPrjActionConstraints extends MaterialManagementActionConstraints
{

    protected final ActionConstraintsBuilder builder = new ActionConstraintsBuilder();

    /**
     * {@inheritDoc}
     */
    @Override
    public List< ActionConstraintsRecord > getActionConstraints()
    {
        buildMaterialListConstraints();
        buildMaterialBaseConstraints();
        buildMaterialEditConstraints();
        buildStockEditConstraints();
        buildProductionOrderEditConstraints();
        buildMaterialEventListConstraints();
        buildMaterialDefectListConstraints();
        buildMaterialCharListConstraints();
        buildMaterialPparConstraints();
        buildCuttingPlanListConstraints();
        buildBatchEditConstraints();
        buildBundleEditConstraints();
        buildBatchCharEditConstraints();
        buildProductionOrderStepListConstraints();
        buildPDIListConstraints();
        buildPDOListConstraints();
        buildMaterialHistListConstraints();
        buildStockHistListConstraints();
        buildProductJournalListConstraints();
        buildInspectionListConstraints();
        buildInspectionCharactersListConstraints();
        buildMatLotOvvConstraints();
        return builder.end();
    }

    protected void buildMaterialListConstraints()
    {
        builder.startViewId( MaterialManagementDlgInfoProvider.MAT_LIST_VIEWID );
        builder.addDefaultActions();

        ActionEntry objGroup = builder.getAction( CommonFrameActionConstants.OBJECT_MENU );
        ActionEntry editGroup = objGroup.getAction( CommonContentActionConstants.EDIT_GROUP );
        editGroup.removeAction( CommonContentActionConstants.NEW );
        editGroup.removeAction( CommonContentActionConstants.DELETE );
        editGroup = objGroup.getAction( CommonContentActionConstants.TABLE_EDITGROUP );
        editGroup.removeAction( CommonContentActionConstants.TABLE_INSERT );
        editGroup.removeAction( CommonContentActionConstants.TABLE_DELETE );

        objGroup = builder.getAction( CommonFrameActionConstants.OBJECT_MENU );
        objGroup.addAction( MaterialManagementActionRes.MATOVV_PRINT_LABEL );
        objGroup.addAction( MaterialManagementActionRes.MATOVV_CHANGE_LOCATION );
        objGroup.addAction( MaterialManagementActionRes.MATOVV_CANCEL_RECEIPT );
        objGroup.addAction( MaterialManagementActionRes.MATOVV_BOOK_OUT );
        objGroup.addAction( MaterialManagementActionRes.MATOVV_CANCEL_BOOK_OUT );
//        xp 2013-11-03 disable actions
//        objGroup.addAction( MaterialManagementActionRes.MATOVV_CREATE_BUNDLE );
//        objGroup.addAction( MaterialManagementActionRes.MATOVV_MODIFY_BUNDLE );
//        objGroup.addAction( MaterialManagementActionRes.MATOVV_MATBULKSPLIT );
//        objGroup.addAction( MaterialManagementActionRes.MATOVV_MATBULKMERGE ); 
    }

   
}
