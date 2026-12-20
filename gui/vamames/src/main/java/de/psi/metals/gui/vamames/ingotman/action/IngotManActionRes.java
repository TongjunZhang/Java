// ******************************************************************
//                                                                 
// ShiftActionRes.java
// Copyright 2010 PSI AG. All rights reserved.
// PSI PROPRIETARY/CONFIDENTIAL. Use is subject to license terms
//                                                                 
// ******************************************************************

package de.psi.metals.gui.vamames.ingotman.action;

import de.psi.metals.gui.vamames.ingotman.resource.IngotManTxtRes;
import de.psi.metals.production.sm.materialmanagement.action.MaterialManagementActionRes;
import de.psi.pjf.gui.gui.basic.action.AbstractActionResProvider;
import de.psi.pjf.gui.gui.basic.action.ActionResourceBuilder;

/**
 * Action resources for actions within Ingot Management.
 * 
 * @author last change: $Author: jfan $ on $Date: 2011-12-22 16:25:09 +0800
 *         (Thu, 22 Dec 2011) $
 * @version $Revision: 1359 $
 */
public class IngotManActionRes extends AbstractActionResProvider {

	public static final String INGOTRECEIPT = "MATEMERGRECEIPT.INGOT";
	public static final String RETURNTOYARD = "ingotman.returntoyard";
	public static final String INGOTCONSUMPTION = "ingotman.consumption";
	public static final String INGOTCANCELRECEIPT = "ingotman.receipt.cancel";
	public static final String DROSSINGOT = "MATEMERGRECEIPT.DROSSINGOT";

	@Override
	protected void build(ActionResourceBuilder aBuilder) {
		aBuilder.setDefaultTxtResName(IngotManTxtRes.class.getSimpleName());

		aBuilder.addEntry(IngotManActionRes.RETURNTOYARD);
		aBuilder.addEntry(IngotManActionRes.INGOTRECEIPT);
		aBuilder.addEntry(IngotManActionRes.INGOTCONSUMPTION);
		aBuilder.addEntry(IngotManActionRes.INGOTCANCELRECEIPT);
		aBuilder.addEntry(IngotManActionRes.DROSSINGOT);

	}

}
