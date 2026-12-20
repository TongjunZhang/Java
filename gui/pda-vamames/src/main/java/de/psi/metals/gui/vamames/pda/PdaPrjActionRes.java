// ******************************************************************
//                                                                 
// PdaCommonActionRes.java
// Copyright 2012 PSI AG. All rights reserved.
// PSI PROPRIETARY/CONFIDENTIAL. Use is subject to license terms
//                                                                 
// ******************************************************************

package de.psi.metals.gui.vamames.pda;

  
import de.psi.metals.production.pda.constants.PesPdaIconConstants;
import de.psi.metals.production.pda.resource.PesPdaCommonTxtRes;
import de.psi.metals.production.pda.sem.PdaCutPlanViewType;
import de.psi.pjf.gui.gui.basic.action.AbstractActionResProvider;
import de.psi.pjf.gui.gui.basic.action.ActionResourceBuilder;

/**
 * Action resources for actions within PDA Standard events.
 * 
 * @author created: rdubisz on 14.06.2012
 * @author last change: $Author: Lchang $ on $Date: 2013-12-09 16:05:35 +0800 (周一, 09 十二月 2013) $
 * @version $Revision: 1354 $
 */
public class PdaPrjActionRes extends AbstractActionResProvider
{
//    public static final String BYPROD = "MATPRODUCTION.BYPRODUCT";
 
    
    @Override
    protected void build( ActionResourceBuilder aBuilder )
    {
        aBuilder.setDefaultTxtResName( PesPdaCommonTxtRes.class.getSimpleName() );  
        
        /**
         * View Types
         */
        aBuilder.addEntry( PdaCutPlanViewType.VIEW_TYPE_ID ).setIconName( 
                PesPdaIconConstants.PROGRAM_ICON );
  
    }
}
