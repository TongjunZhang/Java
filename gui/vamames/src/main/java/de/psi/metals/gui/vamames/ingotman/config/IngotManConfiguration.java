// ******************************************************************
//                                                                 
// ShiftConfiguration.java
// Copyright 2010 PSI AG. All rights reserved.
// PSI PROPRIETARY/CONFIDENTIAL. Use is subject to license terms
//                                                                 
// ******************************************************************

package de.psi.metals.gui.vamames.ingotman.config;

import de.psi.metals.gui.core.wincontent.composition.config.AbstractViewConfigurationExtension;
import de.psi.metals.gui.core.wincontent.util.DefaultPresentationModes;
import de.psi.metals.gui.vamames.ingotman.IngotManDlgInfoProvider;

/**
 * This is configuration class for shift.
 * 
 * @author created: Mingsheng Bai on Jan 6, 2011 5:28:20 PM
 * @author last change: $Author: jfan $ on $Date: 2013-12-09 14:49:29 +0800 (周一, 09 十二月 2013) $
 * @version $Revision: 1351 $
 */
public class IngotManConfiguration extends AbstractViewConfigurationExtension 
{
    {
        //Register the compunded view
        viewId( IngotManDlgInfoProvider.INGOTMAN_VIEWID );
        {
            setDlgInfoShortcut( "ingotman" );
            setDlgInfoPresentationMode( DefaultPresentationModes.getDefaultListMode() );
        }
        
        //Register the master data view(one side)
        viewId( IngotManDlgInfoProvider.INGOTMANMAT_LIST_VIEWID);
        {
            setMajorView( true );
            setTableEditable( true );
            setFilterColSpan( 4 );
        }
        
    }
}