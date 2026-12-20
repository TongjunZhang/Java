//******************************************************************
//
//  TransportMeansActionController.java
//  Copyright 2011 PSI AG. All rights reserved.
//  PSI PROPRIETARY/CONFIDENTIAL. Use is subject to license terms
//
// ******************************************************************

package de.psi.metals.logistics;

import java.math.BigDecimal;

import javax.swing.JOptionPane;
 
import de.psi.metals.gui.core.controller.WidgetControllerUtil;
import de.psi.metals.gui.core.wincontent.util.DialogUtil;
import de.psi.metals.logistics.transportexecution.meansoftransport.action.TransportMeansActionController;
import de.psi.metals.logistics.transportexecution.meansoftransport.action.TransportMeansActionRes;  
import de.psi.metals.logistics.transportexecution.meansoftransport.business.DLGTMPRJControllerIf; 
import de.psi.metals.logistics.transportexecution.resource.TransportExecutionTxtRes; 
import de.psi.pjf.gui.base.businessaccess.controller.command.CommandAction; 
import de.psi.pjf.gui.gui.basic.action.ActionId; 
import de.psi.pjf.gui.gui.controller.WidgetControllerIf.ResultHandlerIf;
 
/**
 * The action controller for transport means.
 * 
 * @author created: lchang  on Oct 13, 2013 11:55:15 PM
 * @author last change: $Author: Lchang $ on $Date: 2013-11-25 14:13:13 +0800 (周一, 25 十一月 2013) $
 * @version $Revision: 1179 $
 */
public class TransportMeansActionControllerPrj extends TransportMeansActionController
{
 
    

    @ActionId( TransportMeansActionRes.TM_UNLOADTM )
    public void unloadtm()
    {
        // Question/Confirmation
        String piTmbez = getSelectedTmBez();
        
        if( confirmUnload(piTmbez.toString()) )
        {             
 
            final DLGTMPRJControllerIf ctrl  =
            WidgetControllerUtil.createController( DLGTMPRJControllerIf.class,
                getView().getTopContentPanel().getContentContext(), new ResultHandlerIf()
                {
                    @Override
                    public void processResult( CommandAction aAction, Object aData )
                    {
                        getView().refreshAction();
                    }
                } );
           
           
             ctrl.setResultDestination( ctrl );
             ctrl.unloadtm( piTmbez );
        }      
        
    }
    
    private boolean confirmUnload(String TMBez) {
        // TODO Auto-generated method stub
        
        Object []obj = {TMBez}; 
        int answer = JOptionPane.showConfirmDialog( getView().getComponent(),
                TransportExecutionTxtRes.getResText( TransportMeansActionRes.TM_UNLOADCONFIRM,obj),
                DialogUtil.getMenutextFromAction( getView(), TransportMeansActionRes.TM_UNLOADTM ),
                JOptionPane.YES_NO_OPTION );

        return  answer == JOptionPane.YES_OPTION; 
     
    }
}
