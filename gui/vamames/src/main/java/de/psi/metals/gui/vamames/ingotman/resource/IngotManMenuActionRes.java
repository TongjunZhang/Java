// ******************************************************************
//                                                                 
// ShiftMenuActionsRes.java
// Copyright 2010 PSI AG. All rights reserved.
// PSI PROPRIETARY/CONFIDENTIAL. Use is subject to license terms
//                                                                 
// ******************************************************************

package de.psi.metals.gui.vamames.ingotman.resource;

import de.psi.metals.gui.vamames.ingotman.IngotManDlgInfoProvider;
import de.psi.pjf.gui.gui.basic.action.AbstractActionResProvider;
import de.psi.pjf.gui.gui.basic.action.ActionResourceBuilder;

/**
 * Action resources for actions within Shift.
 * 
 * @author created: Mingsheng Bai on Dec 15, 2010 1:15:58 AM
 * @author last change: $Author: jfan $ on $Date: 2011-12-22 16:25:09 +0800
 *         (Thu, 22 Dec 2011) $
 * @version $Revision: 1351 $
 */
public class IngotManMenuActionRes extends AbstractActionResProvider {
	/**
	 * {@inheritDoc}
	 */
	@Override
	protected void build(ActionResourceBuilder aBuilder) {
		aBuilder.setDefaultTxtResName(IngotManTxtRes.class.getSimpleName());
		aBuilder.addEntry(IngotManDlgInfoProvider.INGOTMAN_VIEWID.getViewType()
				.getId());
	}

}
