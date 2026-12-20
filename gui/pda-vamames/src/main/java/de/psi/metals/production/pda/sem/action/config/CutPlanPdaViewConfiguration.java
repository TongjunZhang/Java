//******************************************************************
//                                                                 
//  SemPdaViewConfiguration.java                                               
//  Copyright 2013 PSI AG. All rights reserved.              
//  PSI PROPRIETARY/CONFIDENTIAL. Use is subject to license terms
//                                                                 
// ******************************************************************

package de.psi.metals.production.pda.sem.action.config;

import de.psi.metals.gui.core.wincontent.composition.config.AbstractViewConfigurationExtension;
import de.psi.metals.gui.core.wincontent.composition.view.container.BorderLayoutPosition;
import de.psi.metals.gui.pda.config.PdaViewConfigurationUtils;
import de.psi.metals.production.pda.sem.CutPlanPdaDialogInfoProvider;
import de.psi.metals.production.pda.sem.SemPdaDialogInfoProvider; 
/**
 * View configuration for the PDA part of the component SEM.
 *
 * @author created: JLippke on 23.04.2013 14:18:18
 * @author last change: $Author: Lchang $ on $Date: 2013-12-09 16:05:35 +0800 (周一, 09 十二月 2013) $
 * @version $Revision: 1354 $   
 */
public class CutPlanPdaViewConfiguration extends AbstractViewConfigurationExtension
{
    private static final String ACTIVATOR_CUTPLAN = "CUTPLAN";
    
    {
        viewId( CutPlanPdaDialogInfoProvider.CUTPLAN_COMPOSITE_VIEWID );
        {
            PdaViewConfigurationUtils.setPdaMainViewDefaults( viewId );
            setActivator( ACTIVATOR_CUTPLAN );

            subViewPosition( BorderLayoutPosition.NORTH.toString() );
            {
                subViewId( CutPlanPdaDialogInfoProvider.PGZCUTPLAN_LIST_VIEWID );
                setSubViewNaviPublishingInfo( "CutPlan" );
            }
            subViewPosition( BorderLayoutPosition.CENTER.toString() );
            { 
                subViewId( CutPlanPdaDialogInfoProvider.PGZACUTPLAN_LIST_VIEWID );
                setSubViewNaviListeningInfo( "CutPlan" );
            }
        }
        viewId( CutPlanPdaDialogInfoProvider.PGZCUTPLAN_LIST_VIEWID );
        {
            PdaViewConfigurationUtils.setPdaInnerViewDefaults( viewId );
        }
        viewId( CutPlanPdaDialogInfoProvider.PGZACUTPLAN_LIST_VIEWID );
        {
            PdaViewConfigurationUtils.setPdaInnerViewDefaults( viewId );
            setMajorView( false );
        }
    }
}