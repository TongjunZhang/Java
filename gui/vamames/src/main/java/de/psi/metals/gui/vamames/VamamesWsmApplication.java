//******************************************************************
//                                                                 
//  MetalsGuiWsmApplication.java                                               
//  Copyright 2011 PSI AG. All rights reserved.              
//  PSI PROPRIETARY/CONFIDENTIAL. Use is subject to license terms
//                                                                 
// ******************************************************************

package de.psi.metals.gui.vamames;

import java.util.Map;
import java.util.prefs.Preferences;

import de.psi.metals.gui.core.serveraccess.DbModuleCfg;
import de.psi.metals.gui.core.serveraccess.LogicalDbSourceCfg;
import de.psi.metals.gui.core.serveraccess.LogicalDbSourceCfgMgrIf;
import de.psi.metals.gui.core.serveraccess.LogicalDbSourceMgrIf;
import de.psi.pjf.gui.base.basic.serviceregistry.ServiceRegistry;
import de.psi.pjf.gui.gui.wsm.WsmApplication;

/**
 * Special start-up application to configure the data source for the bridge application.
 *
 * @author created: MRossoll on 25.02.2011 14:34:00
 * @author last change: $Author: LCMiao $ on $Date: 2013-09-18 16:35:37 +0800 (周三, 18 九月 2013) $
 * @version $Revision: 745 $   
 */
public class VamamesWsmApplication extends WsmApplication 
{
    
    static 
    {
        /* Bad work around for Preference implementation of base4j: It looks like that we have copied the 
         * Preferences code of Java 1.4 into the base4j and put it into a package starting with "base4j". Sun 
         * used a system variable "java.util.prefs.PreferencesFactory" to gain the default implementation of 
         * the PreferenceFactory. base4j.pref.Config set this variable within its static class initialiser to 
         * its own implementation. If the SUN implementation is used for the first time after loading the 
         * Config class of base4j, it will throw an class cast exception because the interfaces for 
         * PreferenceFactory do not have the same package and are therefore different (PreferenceFactory from 
         * base4j.java.util.pref vs. java.util.pref). On the other hand this will work fine, if SUN can
         * initialise its Preference implementation first and base4j manipulates the variable afterwards. 
         * So the bridge uses the Preferences from base4j and the PSI prop component uses the SUN preferences.
         * It looks like that the calling order for the PES application is:
         *   1. Init Config class of base4j
         *   2. Uses Java Preferences --> Class cast exception
         * For WTM it works (seems to be the following calling order)
         *   1. Use Java Preferences --> works fine, everything is initialised
         *   2. Init Confi class of base4j
         *   3. Use base4j preferences
         *   
         * TODO 07.03.2011 JLippke: Remove the preferences stuff from base4j!
         */
        Preferences.userRoot();
    }
    
    @Override
    public Map< String, String > getConnectionData()
    {
        Map< String, String > connectionData = super.getConnectionData();

        LogicalDbSourceCfgMgrIf logicalDbSourceCfgMgr = ServiceRegistry.get( LogicalDbSourceCfgMgrIf.class );
        String logicalDbSourceId = logicalDbSourceCfgMgr.getSelectedLogicalDbSourceId();
        LogicalDbSourceCfg logicalDbSource = logicalDbSourceCfgMgr.getLogicalDbSource( logicalDbSourceId );
        DbModuleCfg[] dbModuleCfgs = logicalDbSource.getDbModuleCfgs();
        DbModuleCfg mainCfg = null;
        for(DbModuleCfg moduleCfg : dbModuleCfgs) 
        {
            if( LogicalDbSourceMgrIf.MAIN_DB_MODULE_ID.equals( moduleCfg.getDbModuleId() ) )
            {
                mainCfg = moduleCfg;
                break;
            }
        }        

        return connectionData;
    }
}


