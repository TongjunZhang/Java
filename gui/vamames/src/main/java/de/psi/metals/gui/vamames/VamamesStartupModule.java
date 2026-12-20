//******************************************************************
//                                                                 
//  PrjFrameModule.java                                               
//  Copyright 2010 PSI AG. All rights reserved.              
//  PSI PROPRIETARY/CONFIDENTIAL. Use is subject to license terms
//                                                                 
// ******************************************************************

package de.psi.metals.gui.vamames;

import de.psi.metals.gui.vamames.ingotman.IngotManStartupModule;
import de.psi.metals.quality.qc.prodcontrol.ProdControlStartupModulePrj;
import de.psi.pjf.gui.base.lifecycle.AbstractTopLevelModule;
import de.psi.pjf.gui.gui.auth.AuthStartupModule;
import de.psi.pjf.gui.gui.auth.NoSecurityStartupModule;
import de.psi.pjf.gui.stdwin.pos.PosModule;

/**
 * Example of project startup module.
 * 
 * @author created: zliu on Mar 25, 2010 6:15:59 PM
 * @author last change: $Author: jli $ on $Date: 2013-12-09 17:41:59 +0800 (周一, 09 十二月 2013) $
 * @version $Revision: 1356 $
 */
public class VamamesStartupModule extends AbstractTopLevelModule
{

    public VamamesStartupModule()
    {
    	addContainedModule( new PosModule() );
        // replace this no security module by ...
        // after introducing the auth server
    	String property = System.getProperty( "use.auth" );
        boolean doAuth = (property == null || "true".compareTo( property ) == 0);
        if( doAuth )
        {
        	// comment to activate auth
            addContainedModule( new AuthStartupModule() );
        }
        else
        {
            addContainedModule( new NoSecurityStartupModule() );
        }    
        
        //add Quality Decision menu with derogation action
        addContainedModule( new ProdControlStartupModulePrj() );
        
        /*
         *  add by Jiebin Fan on 2013-12-09 
         *  For Ingot management
         */
        addContainedModule( new IngotManStartupModule() );
    }

}
