//******************************************************************
//                                                                 
//  TransportMeansActionRes.java                                               
//  Copyright 2011 PSI AG. All rights reserved.              
//  PSI PROPRIETARY/CONFIDENTIAL. Use is subject to license terms
//                                                                 
// ******************************************************************

package de.psi.metals.logistics.transportexecution.meansoftransport.action;

import de.psi.metals.logistics.transportexecution.resource.TransportExecutionTxtRes;
import de.psi.pjf.gui.gui.basic.action.AbstractActionResProvider;
import de.psi.pjf.gui.gui.basic.action.ActionResourceBuilder;

public class TransportMeansActionRes extends AbstractActionResProvider
{
    public static final String TM_CREATETM = "tm.createtm";
    public static final String TM_DELETETM = "tm.deletetm";
    public static final String TM_DEREGISTERTM = "tm.deregistertm";
    public static final String TM_REGISTERTM = "tm.registertm";
    public static final String TM_SETMOD = "tm.setmod";
    public static final String TM_CREATEWO = "tm.createwo";
    public static final String TM_UNLOADTM = "tm.unloadtm";
    public static final String TM_UNLOADCONFIRM= "tm.unloadtmconf";

    @Override
    protected void build( ActionResourceBuilder aBuilder )
    {
        aBuilder.setDefaultTxtResName( TransportExecutionTxtRes.class.getSimpleName() );

        aBuilder.addEntry( TransportMeansActionRes.TM_CREATETM );
        aBuilder.addEntry( TransportMeansActionRes.TM_DELETETM );
        aBuilder.addEntry( TransportMeansActionRes.TM_DEREGISTERTM );
        aBuilder.addEntry( TransportMeansActionRes.TM_REGISTERTM );
        aBuilder.addEntry( TransportMeansActionRes.TM_SETMOD );
        aBuilder.addEntry( TransportMeansActionRes.TM_CREATEWO );
        aBuilder.addEntry( TransportMeansActionRes.TM_UNLOADTM );

    }

}
