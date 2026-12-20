//******************************************************************
//                                                                 
//  ProdTrackingOTTxtRes.java                                               
//  Copyright 2011 PSI AG. All rights reserved.              
//  PSI PROPRIETARY/CONFIDENTIAL. Use is subject to license terms
//                                                                 
// ******************************************************************

package de.psi.metals.gui.vamames.ingotman.resource;

import java.text.MessageFormat;

import de.psi.metals.gui.core.resource.CoreTxtRes;
import de.psi.pjf.gui.base.basic.serviceregistry.ServiceRegistry;
import de.psi.pjf.i18n.ResourceFactoryIf;
import de.psi.pjf.i18n.ResourceIf;

/**
 * 
 * Resource class.
 * 
 * @author created: Mingsheng Bai on Jan 10, 2011 4:08:33 PM
 * @author last change: $Author: jfan $ on $Date: 2011-12-22 16:25:09 +0800
 *         (Thu, 22 Dec 2011) $
 * @version $Revision: 1351 $
 */
public class IngotManTxtRes {

	private static ResourceIf resource = ServiceRegistry.get(
			ResourceFactoryIf.class).getResource(
			IngotManTxtRes.class.getSimpleName());

	/**
	 * @see de.psi.pjf.gui.base.basic.resource.ResourceIf#
	 *      getResText(java.lang.String)
	 */
	public static String getResText(String aKey) {
		return resource.getResText(aKey);
	}

	/**
	 * Utility method to get the title from the resource by adding
	 * {@link CoreTxtRes#VIEW_TITLE_KEY} to the specified key.
	 */
	public static String getTitle(String aKey) {
		return resource.getResText(aKey + "." + CoreTxtRes.VIEW_TITLE_KEY);
	}

	/**
	 * Retrieve the string from the resource with the given <b>key</b>. The
	 * parameter <b>params</b> is used to replace {0}, {1}, ... in the message
	 * text by the corresponding parameter in <b>params</b>.
	 * 
	 * @param aKey
	 *            resource bundle key
	 * @param aParams
	 *            a list of Strings/Bigdecimals that are filled into the message
	 *            text
	 * @return formatted the resource string
	 */
	public static String getString(String aKey, Object[] aParams) {
		String txt = getResText(aKey);
		String ret = ((aParams == null) ? txt : MessageFormat.format(txt,
				aParams));
		return ret;
	}
	
	/**
     * @see ResourceIf#getResText(String, Object...)
     */
    public static String getResText( String aKey, Object ... aParameters )
    {
        return resource.getResText( aKey, aParameters );
    }
}