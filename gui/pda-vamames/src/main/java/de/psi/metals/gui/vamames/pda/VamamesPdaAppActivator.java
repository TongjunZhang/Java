// ******************************************************************
//
// PrjFrameActivator.java
// Copyright 2010 PSI AG. All rights reserved.
// PSI PROPRIETARY/CONFIDENTIAL. Use is subject to license terms
//
// ******************************************************************

package de.psi.metals.gui.vamames.pda;

import de.psi.pjf.gui.base.lifecycle.TopLevelModuleIf;
import de.psi.pjf.gui.base.startup.AbstractPsiGuiActivator;
import de.psi.pjf.kernel.contract.ServiceMetaData;

/**
 * A bundle activator for the project.
 *
 * @author created: JLippke on 04.05.2010 12:52:07
 * @author last change: $Author: LCMiao $ on $Date: 2013-09-18 16:35:37 +0800 (周三, 18 九月 2013) $
 * @version $Revision: 745 $
 */
public class VamamesPdaAppActivator extends AbstractPsiGuiActivator
{

    @Override
    protected TopLevelModuleIf createTopLevelModule(  )
    {
        return new VamamesPdaAppStartupModule();
    }

    @Override
    protected ServiceMetaData getTopLevelModuleModuleMetaData()
    {
        return new ServiceMetaData(
            VamamesPdaAppStartupModule.class.getName(),
            ServiceMetaData.RANKING_SOLUTION,
            ServiceMetaData.VENDOR_PSI_AG,
            "" );
    }
}
