package de.psi.metals.quality.qc.prodcontrol;

import de.psi.metals.gui.core.AbstractMetalsGuiStartupModule;
import de.psi.metals.quality.qc.prodcontrol.action.ProdControlActionResPrj;
import de.psi.pjf.gui.base.basic.serviceregistry.ServiceRegistry;
import de.psi.pjf.gui.gui.basic.action.ActionResourceRegistryIf;

/**
 * This startup module handles the menus for production control.
 * 
 * @author created: jli on 2013-11-29
 */
public class ProdControlStartupModulePrj extends AbstractMetalsGuiStartupModule
{

    public ProdControlStartupModulePrj()
    {
    }

    @Override
    public void doConfigure()
    {
    }

    @Override
    protected void initActions()
    {
        // resources
        ActionResourceRegistryIf actionResReg = ServiceRegistry.get( ActionResourceRegistryIf.class );
        actionResReg.registerProvider( new ProdControlActionResPrj() );
    }

    @Override
    protected void initAppMenu()
    {
    }

    @Override
    protected void initPdo()
    {
    }

    @Override
    protected void initReports()
    {
        // do nothing

    }
    @Override
    protected void initWidgets()
    {
    }

}
