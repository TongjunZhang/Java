//******************************************************************
//                                                                 
//  SemPdaDialogInfoProvider.java                                               
//  Copyright 2013 PSI AG. All rights reserved.              
//  PSI PROPRIETARY/CONFIDENTIAL. Use is subject to license terms
//                                                                 
// ******************************************************************

package de.psi.metals.production.pda.sem;

import de.psi.metals.gui.core.kernel.MetalsguiServiceMetaData; 
import de.psi.metals.production.pda.constants.PGZACUTPLANPDA_VD_Constants;
import de.psi.metals.production.pda.constants.PGZCUTPLANPDA_VD_Constants;
import de.psi.pjf.gui.gui.appframe.dlgmanager.AbstractDlgInfoProvider;
import de.psi.pjf.gui.gui.appframe.dlgmanager.DlgInfoProviderIf;
import de.psi.pjf.gui.gui.appframe.window.creator.ListViewCreatorIf;
import de.psi.pjf.gui.gui.appframe.window.creator.ViewCreatorIf;
import de.psi.pjf.gui.gui.appframe.window.dialog.ViewId;
import de.psi.pjf.gui.gui.appframe.window.viewtype.ListViewType;
import de.psi.pjf.kernel.contract.annotation.Service;

/***
 * 
 * TODO Describe the type  (The first line - until the first dot -
 * will interpret as the brief description).
 * @see add further links
 *
 * @author created: lchang on Dec 9, 2013 10:51:23 AM
 * @author last change: $Author: Lchang $ on $Date: 2013-12-09 16:05:35 +0800 (周一, 09 十二月 2013) $
 * @version $Revision: 1354 $
 */
@Service( spi = DlgInfoProviderIf.class, ranking = MetalsguiServiceMetaData.RANKING_SOLUTION )
public class CutPlanPdaDialogInfoProvider extends AbstractDlgInfoProvider
{

    /**
     * View Id for the program screen. 
     */
    public static final ViewId< ViewCreatorIf > CUTPLAN_COMPOSITE_VIEWID = new ViewId< ViewCreatorIf >(
        PdaCutPlanViewType.INSTANCE );
    
    
 
    /**
     * View Id for the list of PGZAs. 
     */
    public static final ViewId< ListViewCreatorIf > PGZACUTPLAN_LIST_VIEWID = 
        new ViewId< ListViewCreatorIf >( ListViewType.INSTANCE, PGZACUTPLANPDA_VD_Constants.FQN );
    
    
    
    /**
     * View Id for the list of PGZAs. 
     */
    public static final ViewId< ListViewCreatorIf > PGZCUTPLAN_LIST_VIEWID = 
        new ViewId< ListViewCreatorIf >( ListViewType.INSTANCE, PGZCUTPLANPDA_VD_Constants.FQN );
    
}


