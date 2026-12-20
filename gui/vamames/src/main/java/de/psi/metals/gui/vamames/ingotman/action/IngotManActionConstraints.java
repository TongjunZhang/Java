// ******************************************************************
//                                                                 
// PaperInitActionConstraints.java
// Copyright 2010 PSI AG. All rights reserved.
// PSI PROPRIETARY/CONFIDENTIAL. Use is subject to license terms
//                                                                 
// ******************************************************************

package de.psi.metals.gui.vamames.ingotman.action;

import java.util.List;

import de.psi.metals.gui.core.kernel.MetalsguiServiceMetaData;
import de.psi.metals.gui.core.wincontent.action.ActionConstraintsUtil;
import de.psi.metals.gui.vamames.ingotman.IngotManDlgInfoProvider;
import de.psi.pjf.gui.gui.appframe.window.CommonFrameActionConstants;
import de.psi.pjf.gui.gui.basic.action.ActionConstraintsBuilder;
import de.psi.pjf.gui.gui.basic.action.ActionConstraintsBuilder.ActionEntry;
import de.psi.pjf.gui.gui.basic.action.ActionConstraintsProviderIf;
import de.psi.pjf.kernel.contract.annotation.Service;

/**
 * The constraints for ingot management actions.
 * 
 * @author last change: $Author: jfan $ on $Date: 2011-12-22 16:25:09 +0800
 *         (Thu, 22 Dec 2011) $
 * @version $Revision: 1351 $
 */
@Service(spi = ActionConstraintsProviderIf.class, ranking = MetalsguiServiceMetaData.RANKING_SOLUTION)
public class IngotManActionConstraints implements ActionConstraintsProviderIf {

	private final ActionConstraintsBuilder builder = new ActionConstraintsBuilder();

	/**
	 * {@inheritDoc}
	 */
	public List<ActionConstraintsRecord> getActionConstraints() {
		buildIngotManMatOvvConstraints();
		return builder.end();
	}
	
	protected void buildIngotManMatOvvConstraints() {
		builder.startViewId(IngotManDlgInfoProvider.INGOTMANMAT_LIST_VIEWID);
		builder.addDefaultActions();

		ActionEntry objGroup = builder
				.getAction(CommonFrameActionConstants.OBJECT_MENU);
		// Hide crud actions
		ActionConstraintsUtil.removeEditGroupComplete4List( builder );
		
		//Add actions
		objGroup.addAction(IngotManActionRes.INGOTRECEIPT);
		objGroup.addAction(IngotManActionRes.RETURNTOYARD);
		objGroup.addAction(IngotManActionRes.INGOTCONSUMPTION);
		objGroup.addAction(IngotManActionRes.INGOTCANCELRECEIPT);
		objGroup.addAction(IngotManActionRes.DROSSINGOT);
	}
	
}
