package de.psi.metals.quality.qc.prodcontrol.action;

import de.psi.metals.quality.qc.resource.QualityControlTxtRes;
import de.psi.pjf.gui.gui.basic.action.AbstractActionResProvider;
import de.psi.pjf.gui.gui.basic.action.ActionResourceBuilder;

/**
 * Action resources for all actions within production control.
 * 
 * @author created: jli on 2013-11-29
 */
public class ProdControlActionResPrj extends AbstractActionResProvider
{

    /**
     * creating a new derogation.
     */
    public static final String MATERIALDEROGATION_NEW = "MATDEROGATION.NEW";

    /**
     * delete a exist derogation.
     */
    public static final String MATERIALDEROGATION_DEL = "MATDEROGATION.DEL";


    /** 
     * {@inheritDoc}
     */
    @Override
    protected void build( ActionResourceBuilder aBuilder )
    {
        aBuilder.setDefaultTxtResName( QualityControlTxtRes.class.getSimpleName() );

        aBuilder.addEntry( MATERIALDEROGATION_NEW );
        aBuilder.addEntry( MATERIALDEROGATION_DEL );
    }

}
