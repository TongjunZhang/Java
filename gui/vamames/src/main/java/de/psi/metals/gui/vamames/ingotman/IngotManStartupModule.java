// ******************************************************************
//
// PaperInitStartupModule.java
// Copyright 2010 PSI AG. All rights reserved.
// PSI PROPRIETARY/CONFIDENTIAL. Use is subject to license terms
//
// ******************************************************************

package de.psi.metals.gui.vamames.ingotman;

import de.psi.metals.gui.core.AbstractMetalsGuiStartupModule;
import de.psi.metals.gui.core.appframe.mainframe.AppMenuUtil;
import de.psi.metals.gui.vamames.ingotman.action.IngotManActionRes;
import de.psi.metals.gui.vamames.ingotman.config.IngotManConfiguration;
import de.psi.metals.gui.vamames.ingotman.resource.IngotManMenuActionRes;
import de.psi.metals.production.sm.resource.StockManagementMenuActionRes;
import de.psi.pjf.gui.base.basic.serviceregistry.ServiceRegistry;
import de.psi.pjf.gui.gui.appframe.mainframe.AppMenuManagerIf;
import de.psi.pjf.gui.gui.basic.action.ActionGroup;
import de.psi.pjf.gui.gui.basic.action.ActionResourceRegistryIf;
import de.psi.pjf.prop.config.StartupConfigIf;

/**
 * Startup module for Ingot Management module.
 * 
 * @author last change: $Author: jfan $ on $Date: 2011-12-22 16:25:09 +0800
 *         (Thu, 22 Dec 2011) $
 * @version $Revision: 1351 $
 */
public class IngotManStartupModule extends AbstractMetalsGuiStartupModule {
	public IngotManStartupModule() {
	}

	@Override
	public void doConfigure() {
		StartupConfigIf startupConfig = ServiceRegistry
				.get(StartupConfigIf.class);
		startupConfig.addConfiguration(new IngotManConfiguration()
				.getConfiguration());
	}

	@Override
	protected void initAppMenu() {
		ActionResourceRegistryIf actionResReg = ServiceRegistry
				.get(ActionResourceRegistryIf.class);
		actionResReg.registerProvider(new IngotManMenuActionRes());
		
		AppMenuManagerIf appMenuMgr = ServiceRegistry.get( AppMenuManagerIf.class );
		ActionGroup stockManagementGroup =
	            appMenuMgr.getActionGroup().getOrAddGroup( StockManagementMenuActionRes.STOCKMANAGEMENT_GROUP );

		AppMenuUtil.addDialog(stockManagementGroup,
				IngotManDlgInfoProvider.INGOTMAN_VIEWID);
	}

	@Override
	protected void initPdo() {
	}

	@Override
	protected void initReports() {
	}

	@Override
	protected void initActions() {
		// TODO Auto-generated method stub
		ActionResourceRegistryIf actionResReg = ServiceRegistry
				.get(ActionResourceRegistryIf.class);
		actionResReg.registerProvider(new IngotManActionRes());
	}

}
