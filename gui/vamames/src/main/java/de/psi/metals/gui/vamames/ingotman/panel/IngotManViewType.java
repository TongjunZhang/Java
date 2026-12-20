package de.psi.metals.gui.vamames.ingotman.panel;

// ******************************************************************
//                                                                 
// ProdJournalViewType.java
// Copyright 2010 PSI AG. All rights reserved.
// PSI PROPRIETARY/CONFIDENTIAL. Use is subject to license terms
//                                                                 
// ******************************************************************

import de.psi.metals.gui.core.kernel.MetalsguiServiceMetaData;
import de.psi.pjf.gui.gui.appframe.window.creator.ViewCreatorIf;
import de.psi.pjf.gui.gui.appframe.window.viewtype.AbstractViewType;
import de.psi.pjf.gui.gui.appframe.window.viewtype.ViewTypeIf;
import de.psi.pjf.kernel.contract.annotation.Service;

/**
 * View Type definition.
 * 
 * @author created: therber on 19.09.2011
 * @author last change: $Author: jfan $ on $Date: 2011-08-25 13:51:43 +0200
 *         (Do, 25 Aug 2011) $
 * @version $Revision: 1351 $
 */

@Service(ranking = MetalsguiServiceMetaData.RANKING_PRODUCT, spi = ViewTypeIf.class)
public class IngotManViewType extends AbstractViewType<ViewCreatorIf> {
	/**
	 * just for style
	 */
	public static final String VIEW_TYPE_ID = IngotManViewType.class.getSimpleName();
	public static final IngotManViewType INSTANCE = new IngotManViewType();

	public IngotManViewType() {
		super(VIEW_TYPE_ID, ViewCreatorIf.class);
	}
}
