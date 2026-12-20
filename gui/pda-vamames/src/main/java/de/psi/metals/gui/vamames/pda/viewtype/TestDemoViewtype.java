package de.psi.metals.gui.vamames.pda.viewtype;

//******************************************************************
//
//  PdaInputViewType.java
//  Copyright 2011 PSI AG. All rights reserved.
//  PSI PROPRIETARY/CONFIDENTIAL. Use is subject to license terms
//
// ******************************************************************

import de.psi.metals.gui.core.kernel.MetalsguiServiceMetaData;
import de.psi.pjf.gui.gui.appframe.window.creator.ViewCreatorIf;
import de.psi.pjf.gui.gui.appframe.window.viewtype.AbstractViewType;
import de.psi.pjf.gui.gui.appframe.window.viewtype.ViewTypeIf;
import de.psi.pjf.kernel.contract.annotation.Service;

/**
 * This view type is used to seperate different views in pda
 * by using different names. The creator implementation is 
 * chosen at registration in the startup module.
 *
 * @author created: nschulten on 29.06.2012 13:35:44
 * @author last change: $Author: CLiang $ on $Date: 2013-01-14 10:56:13 +0800 (周一, 14 一月 2013) $
 * @version $Revision: 1499 $
 */
@Service( ranking = MetalsguiServiceMetaData.RANKING_SOLUTION, spi = ViewTypeIf.class )
public class TestDemoViewtype extends AbstractViewType< ViewCreatorIf >
{

    private static final long serialVersionUID = -1L;

    public static final String VIEW_TYPE_ID = TestDemoViewtype.class.getSimpleName();
    public static final TestDemoViewtype INSTANCE = new TestDemoViewtype();

    public TestDemoViewtype()
    {
        super( VIEW_TYPE_ID, ViewCreatorIf.class );
    }

}
