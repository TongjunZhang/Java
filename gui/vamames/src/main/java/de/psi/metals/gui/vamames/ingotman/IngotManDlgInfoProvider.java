// ******************************************************************
//                                                                 
// ShiftDlgInfoProvider.java
// Copyright 2010 PSI AG. All rights reserved.
// PSI PROPRIETARY/CONFIDENTIAL. Use is subject to license terms
//                                                                 
// ******************************************************************

package de.psi.metals.gui.vamames.ingotman;

import de.psi.metals.gui.core.kernel.MetalsguiServiceMetaData;
import de.psi.metals.gui.vamames.ingotman.constants.INGOTMANMAT_VD_Constants;
import de.psi.metals.gui.vamames.ingotman.panel.IngotManViewType;
import de.psi.pjf.gui.base.metamodel.PsiGuiBaseModelConstants;
import de.psi.pjf.gui.gui.appframe.dlgmanager.AbstractDlgInfoProvider;
import de.psi.pjf.gui.gui.appframe.dlgmanager.DlgInfoProviderIf;
import de.psi.pjf.gui.gui.appframe.window.creator.ListViewCreatorIf;
import de.psi.pjf.gui.gui.appframe.window.creator.ViewCreatorIf;
import de.psi.pjf.gui.gui.appframe.window.dialog.ViewId;
import de.psi.pjf.gui.gui.appframe.window.viewtype.ListViewType;
import de.psi.pjf.kernel.contract.annotation.Service;

/**
 * Definition of view identifiers.
 * 
 * @author created: Mingsheng Bai on Dec 15, 2010 1:17:31 AM
 * @author last change: $Author: jfan $ on $Date: 2011-12-22 16:25:09 +0800
 *         (Thu, 22 Dec 2011) $
 * @version $Revision: 1351 $
 */
@Service(spi = DlgInfoProviderIf.class, ranking = MetalsguiServiceMetaData.RANKING_PRODUCT)
public class IngotManDlgInfoProvider extends AbstractDlgInfoProvider {
	/* ============= Composition views ============= */
	public static final ViewId<ViewCreatorIf> INGOTMAN_VIEWID = new ViewId<ViewCreatorIf>(
			IngotManViewType.INSTANCE, PsiGuiBaseModelConstants.DEFAULT_FQN);
	
	/** View ID of Ingot Management */
	public static final ViewId<ListViewCreatorIf> INGOTMANMAT_LIST_VIEWID = new ViewId<ListViewCreatorIf>(
			ListViewType.INSTANCE, INGOTMANMAT_VD_Constants.FQN);
	
}
