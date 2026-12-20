

//******************************************************************
//
//  PdaProgramViewType.java
//  Copyright 2011 PSI AG. All rights reserved.
//  PSI PROPRIETARY/CONFIDENTIAL. Use is subject to license terms
//
// ******************************************************************

package de.psi.metals.production.pda.sem;

import de.psi.metals.gui.core.kernel.MetalsguiServiceMetaData;
import de.psi.pjf.gui.gui.appframe.window.creator.ViewCreatorIf;
import de.psi.pjf.gui.gui.appframe.window.viewtype.AbstractViewType;
import de.psi.pjf.gui.gui.appframe.window.viewtype.ViewTypeIf;
import de.psi.pjf.kernel.contract.annotation.Service;

/***
 * 
 * TODO Describe the type  (The first line - until the first dot -
 * will interpret as the brief description).
 * Combine the PGZ and PGZA view as cutplan view 
 * @see add further links
 *
 * @author created: lchang on Dec 8, 2013 4:35:07 PM
 * @author last change: $Author: Lchang $ on $Date: 2013-12-09 16:05:35 +0800 (周一, 09 十二月 2013) $
 * @version $Revision: 1354 $
 */
@Service( ranking = MetalsguiServiceMetaData.RANKING_PRODUCT, spi = ViewTypeIf.class )
public class PdaCutPlanViewType extends AbstractViewType< ViewCreatorIf >
{

    private static final long serialVersionUID = -1L;

    public static final String VIEW_TYPE_ID = PdaCutPlanViewType.class.getSimpleName();
    public static final PdaCutPlanViewType INSTANCE = new PdaCutPlanViewType();

    public PdaCutPlanViewType()
    {
        super( VIEW_TYPE_ID, ViewCreatorIf.class );
     }

}
