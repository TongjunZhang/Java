//******************************************************************
//                                                                 
//  YardSideViewMaterialActionController.java                                               
//  Copyright 2011 PSI AG. All rights reserved.              
//  PSI PROPRIETARY/CONFIDENTIAL. Use is subject to license terms
//                                                                 
// ******************************************************************

package de.psi.metals.logistics.shopfloormonitoring.yardsideview.actions;

import java.awt.Color;
import java.awt.Point;
import java.awt.event.ActionEvent;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;
import java.util.Dictionary;
import java.util.Hashtable;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

import javax.swing.BorderFactory;
import javax.swing.BoundedRangeModel;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSlider;
import javax.swing.Popup;
import javax.swing.PopupFactory;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

import de.psi.metals.gui.core.wincontent.action.ActionStatePolicyIf;
import de.psi.metals.gui.core.wincontent.action.DefaultActionController;
import de.psi.metals.gui.core.wincontent.action.PrePostViewActionHandlerIf;
import de.psi.metals.gui.core.wincontent.composition.view.ViewIf;
import de.psi.metals.gui.core.wincontent.util.DialogUtil;
import de.psi.metals.logistics.shopfloormonitoring.commons.renderer.RendererManager;
import de.psi.metals.logistics.shopfloormonitoring.yardsideview.panel.SideView;
import de.psi.pjf.gui.base.basic.serviceregistry.ServiceRegistry;
import de.psi.pjf.gui.base.dataaccess.pdo.PdoWrapperIf;
import de.psi.pjf.gui.gui.basic.action.ActionId;
import de.psi.pjf.gui.gui.pdomodel.PdmViewIf.PdmDataKind;
import de.psi.pjf.log.LogFactory;
import de.psi.pjf.prop.config.StartupConfigIf;

//Todo mrossoll 28.08.2013: 
//  PATCH PBT-PSIMETALSWTM-832 Update MetalsGui from 0.7.5 -> 0.8.2
// Can be removed with WTM 5.06.
/**
 * Action controller for the side view, contains an action to adjust the y scale of the side view drawing.
 * @see add further links
 *
 * @author created: kwulf on 17.12.2012 14:33:10
 * @author last change: $Author: mrossoll $ on $Date: 2013-08-27 12:31:26 +0200 (Di, 27 Aug 2013) $
 * @version $Revision: 61568 $
 */
public class SideViewScalingActionController extends DefaultActionController
{
    /**
     * configuration parameter to set the max. available scaling factor for the side view scaling action.
     */
    public static final String WTM_SIDEVIEW_MAXSCALE = "wtm.sideview.maxscale";

    public static final String SCALE = "scale.sideview";
    public static final String SCALEGROUP = "scalegroup.sideview";

    public Object scaleActionSource;
    private Timer sliderTimer;
    private TimerTask sliderTimerTask;
    private Popup sliderPopup;
    
    protected int maxScalingfactor; 
    
    
    public SideViewScalingActionController( ViewIf aView )
    {
        super( aView );
        if ( !( DialogUtil.undecorateView( aView ) instanceof SideView ) )
        {
            throw new IllegalArgumentException( 
                "SideViewScalingController must only be used with a SideView!");
        }
        StartupConfigIf startupConfig = ServiceRegistry.get( StartupConfigIf.class );
        maxScalingfactor = startupConfig.getInt( WTM_SIDEVIEW_MAXSCALE, 10 );
    }

    @Override
    protected void configureActionValidation()
    {
        super.configureActionValidation();
        addPrePostHandler( SCALE, new PrePostViewActionHandlerIf()
        {
            
            @Override
            public void doBeforeActionPerformed( ActionEvent aEvent, ViewIf aView )
            {
                // get the source (the button) of the event, so we can show 
                // a popup at the location of the button
                scaleActionSource = aEvent.getSource();
            }
            
            @Override
            public void doAfterActionPerformed( ActionEvent aEvent, ViewIf aView )
            {
                // not used
            }
        } );
    }
    
    @Override
    protected void configureActionPolicies()
    {
        super.configureActionPolicies();
        
        addActionPolicy( SCALE, new ActionStatePolicyIf()
        {
            
            @Override
            public boolean enableAction( ViewIf aView )
            {
                if ( aView.getViewHelper() == null )
                {
                    // we are in shutdown
                    return false;
                }
                SideView sideView = (SideView)DialogUtil.undecorateView( getView() ); 
                if( sideView.getYardSideViewContent() == null )
                {
                    //It could be that the context is not available yet.
                    // This problem occurs since MetalsGui 0.8.2
                    return false;
                }
                // return true if there is at least one scalable object
                List< PdoWrapperIf > pdoList = 
                    aView.getViewHelper().getPdoDataModel().getData( PdmDataKind.NORMAL );
                
                RendererManager rendererManager = 
                    sideView.getYardSideViewContent().getRendererManager();
                for ( PdoWrapperIf pdo: pdoList )
                {
                    
                    if ( rendererManager.getRenderer( pdo ).isScalableY( pdo ) )
                    {
                        return true;
                    }
                }
                return false;
            }
        });
    }
    
    protected SideView getSideView()
    {
        return (SideView)DialogUtil.undecorateView( getView() );
    }
    
    @ActionId( SCALE )
    public void scale()
    {
        LogFactory.getLogger( this.getClass() ).debug( "Start scaling" );
        if ( scaleActionSource instanceof JComponent )
        {
            JComponent source = (JComponent)scaleActionSource;
            JPanel panel = new JPanel();
            
            class SliderTimerTask extends TimerTask 
            {
                private Popup sliderPopup;
                
                SliderTimerTask( Popup aSliderPopup )
                {
                    sliderPopup = aSliderPopup;
                }
                
                @Override
                public void run()
                {
                    if ( sliderPopup != null)
                    {
                        sliderPopup.hide();
                    }
                }
            }
            
            
            JSlider slider = new JSlider( JSlider.VERTICAL, 0, maxScalingfactor * 100, 
                (int)(getSideView().getDrawingScaleY() * 100.) );
            Dictionary< Integer, JComponent > labelTable = new Hashtable< Integer, JComponent >();
            labelTable.put( new Integer(100), new JLabel("1") );
            labelTable.put( new Integer(maxScalingfactor * 100), 
                new JLabel( Integer.toString( maxScalingfactor ) ) );
            slider.setLabelTable( labelTable );
            slider.setPaintLabels( true );
            slider.addChangeListener( new ChangeListener()
            {
                
                @Override
                public void stateChanged( ChangeEvent aEvent )
                {
                    BoundedRangeModel model = ((JSlider)aEvent.getSource()).getModel();
                    getSideView().setDrawingScaleY( model.getValue() / 100. );
                    // if the slider is used, reset the timer
                    // so that the slider doesn't vanish as long as it is used
                    if ( sliderTimerTask != null)
                    {
                        sliderTimerTask.cancel();
                    }
                    sliderTimerTask = new SliderTimerTask( sliderPopup );
                    sliderTimer.schedule( sliderTimerTask, 4000 );
                }
            });
            panel.add( slider );
            panel.setBorder( BorderFactory.createLineBorder( Color.LIGHT_GRAY ) );
            
            Point locOnScreen = source.getLocationOnScreen();
            
            sliderPopup =  
                PopupFactory.getSharedInstance().getPopup( source, panel, 
                    locOnScreen.x, locOnScreen.y + source.getHeight() );
            
            class SliderFocusListener implements FocusListener
            {
                private Popup sliderPopup;
                
                SliderFocusListener( Popup aSliderPopup )
                {
                    sliderPopup = aSliderPopup;    
                }

                @Override
                public void focusLost( FocusEvent aEvent )
                {
                    if ( sliderPopup != null)
                    {
                        sliderPopup.hide();
                    }
                }
                
                @Override
                public void focusGained( FocusEvent aEvent )
                { // not used
                }
            }
            
            slider.addFocusListener( new SliderFocusListener( sliderPopup ) );
            
            panel.addComponentListener( new ComponentAdapter()
            {
                @Override
                public void componentShown( ComponentEvent aEvent )
                {
                   aEvent.getComponent().requestFocus();
                }
            });
            // create Task to hide the slider after some time (4s)
            sliderTimer = new Timer();
            sliderTimerTask = new SliderTimerTask( sliderPopup );
            sliderTimer.schedule( sliderTimerTask, 4000 );
            sliderPopup.show();
            slider.requestFocus();
        }
        else 
        {
            throw new IllegalArgumentException( "Action source is not a JComponent." );
        }
    }
    
    

}
