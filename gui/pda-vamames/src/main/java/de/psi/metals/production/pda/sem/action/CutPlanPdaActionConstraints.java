//******************************************************************
//                                                                 
//  SemPdaActionConstraints.java                                               
//  Copyright 2013 PSI AG. All rights reserved.              
//  PSI PROPRIETARY/CONFIDENTIAL. Use is subject to license terms
//                                                                 
// ******************************************************************

package de.psi.metals.production.pda.sem.action;

import java.util.List;

import de.psi.metals.gui.core.kernel.MetalsguiServiceMetaData;
import de.psi.metals.gui.core.wincontent.action.ActionConstraintsUtil;
import de.psi.metals.gui.pda.action.PdaActionConstraintsUtil;
import de.psi.metals.production.pda.action.PesPdaActionConstraintsUtil;
import de.psi.metals.production.pda.sem.CutPlanPdaDialogInfoProvider;
import de.psi.metals.production.pda.sem.SemPdaDialogInfoProvider;
import de.psi.pjf.gui.gui.appframe.window.CommonFrameActionConstants;
import de.psi.pjf.gui.gui.basic.action.ActionConstraintsBuilder;
import de.psi.pjf.gui.gui.basic.action.ActionConstraintsBuilder.ActionEntry;
import de.psi.pjf.gui.gui.basic.action.ActionConstraintsProviderIf;
import de.psi.pjf.kernel.contract.annotation.Service;

/**
 * Action constraints for the component SEM.
 *
 * @author created: JLippke on 23.04.2013 14:17:39
 * @author last change: $Author: Lchang $ on $Date: 2013-12-09 16:05:35 +0800 (周一, 09 十二月 2013) $
 * @version $Revision: 1354 $   
 */
@Service( spi = ActionConstraintsProviderIf.class, ranking = MetalsguiServiceMetaData.RANKING_PRODUCT )
public class CutPlanPdaActionConstraints implements ActionConstraintsProviderIf
{
    protected final ActionConstraintsBuilder builder = new ActionConstraintsBuilder();

    /**
     * {@inheritDoc} 
     */
    @Override
    public List< ActionConstraintsRecord > getActionConstraints()
    {
         buildCutPlanPgzConstraints();
         buildCutPlanPgzaConstraints();
        
        return builder.end();
    }
    
    protected void buildCutPlanPgzConstraints()
    {
        builder.startViewId( CutPlanPdaDialogInfoProvider.PGZCUTPLAN_LIST_VIEWID );
        PdaActionConstraintsUtil.setPdaDefaultsToBuilder( builder );
         //ActionConstraintsUtil.removeEditGroupComplete4List( builder );
       //  ActionEntry aObjGroup = PesPdaActionConstraintsUtil.getObjGroup( builder);
        ActionConstraintsUtil.removeEditGroupComplete4List( builder );

     }

    protected void buildCutPlanPgzaConstraints()
    {
        builder.startViewId( CutPlanPdaDialogInfoProvider.PGZACUTPLAN_LIST_VIEWID );
        PdaActionConstraintsUtil.setPdaDefaultsToBuilder( builder );
        //ActionConstraintsUtil.removeEditGroupComplete4List( builder );
      //  ActionEntry aObjGroup = PesPdaActionConstraintsUtil.getObjGroup( builder);
       ActionConstraintsUtil.removeEditGroupComplete4List( builder );

    }
}