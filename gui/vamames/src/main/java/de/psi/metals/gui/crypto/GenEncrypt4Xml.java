
package de.psi.metals.gui.crypto;
public class GenEncrypt4Xml {
	public static void getEncrypt() {
		StringBuffer licstr = new StringBuffer(
				// usage period package de.psi.metals.gui.crypto;true 9.1
				/*
				 * Beijing Dev
				"<?xml version=\"1.0\" encoding=\"UTF-8\"?><License><CheckDefinitions><CheckDefinition Name=\"DatabaseCreationDate\" Enabled=\"true\" FlagExit=\"true\"/><CheckDefinition Name=\"UsagePeriod\" Enabled=\"true\" FlagExit=\"false\"/><CheckDefinition Name=\"DatabaseIdentifier\" Enabled=\"true\" FlagExit=\"true\"/></CheckDefinitions><Checks><DatabaseCreationDate>2013/03/07 15:41:57</DatabaseCreationDate><UsagePeriod From=\"2013/09/01 00:00:00\" To=\"2014/07/31 23:59:59\" /><DatabaseIdentifier>1926728837</DatabaseIdentifier></Checks><LicensedModules><Module>jismes</Module></LicensedModules></License>");
				*/
				/*
				 * JiscoSite Dev
				 */
				"<?xml version=\"1.0\" encoding=\"UTF-8\"?><License><CheckDefinitions><CheckDefinition Name=\"DatabaseCreationDate\" Enabled=\"true\" FlagExit=\"true\"/><CheckDefinition Name=\"UsagePeriod\" Enabled=\"true\" FlagExit=\"false\"/><CheckDefinition Name=\"DatabaseIdentifier\" Enabled=\"true\" FlagExit=\"true\"/></CheckDefinitions><Checks><DatabaseCreationDate>2013/04/17 14:44:45</DatabaseCreationDate><UsagePeriod From=\"2013/09/01 00:00:00\" To=\"2014/07/31 23:59:59\" /><DatabaseIdentifier>1433877149</DatabaseIdentifier></Checks><LicensedModules><Module>jismes</Module></LicensedModules></License>");
				// usage period false 9.1
//				"<?xml version=\"1.0\" encoding=\"UTF-8\"?><License><CheckDefinitions><CheckDefinition Name=\"DatabaseCreationDate\" Enabled=\"true\" FlagExit=\"true\"/><CheckDefinition Name=\"UsagePeriod\" Enabled=\"false\" FlagExit=\"false\"/><CheckDefinition Name=\"DatabaseIdentifier\" Enabled=\"true\" FlagExit=\"true\"/></CheckDefinitions><Checks><DatabaseCreationDate>2013/03/07 15:41:57</DatabaseCreationDate><UsagePeriod From=\"2013/09/01 00:00:00\" To=\"2014/07/31 23:59:59\" /><DatabaseIdentifier>1926728837</DatabaseIdentifier></Checks><LicensedModules><Module>jismes</Module></LicensedModules></License>");
				// dbid true 192672883
//				"<?xml version=\"1.0\" encoding=\"UTF-8\"?><License><CheckDefinitions><CheckDefinition Name=\"DatabaseCreationDate\" Enabled=\"true\" FlagExit=\"true\"/><CheckDefinition Name=\"UsagePeriod\" Enabled=\"true\" FlagExit=\"false\"/><CheckDefinition Name=\"DatabaseIdentifier\" Enabled=\"true\" FlagExit=\"true\"/></CheckDefinitions><Checks><DatabaseCreationDate>2013/03/07 15:41:57</DatabaseCreationDate><UsagePeriod From=\"2013/08/01 00:00:00\" To=\"2014/07/31 23:59:59\" /><DatabaseIdentifier>192672883</DatabaseIdentifier></Checks><LicensedModules><Module>jismes</Module></LicensedModules></License>");
				// dbid false 192672883
//				"<?xml version=\"1.0\" encoding=\"UTF-8\"?><License><CheckDefinitions><CheckDefinition Name=\"DatabaseCreationDate\" Enabled=\"true\" FlagExit=\"true\"/><CheckDefinition Name=\"UsagePeriod\" Enabled=\"true\" FlagExit=\"false\"/><CheckDefinition Name=\"DatabaseIdentifier\" Enabled=\"false\" FlagExit=\"true\"/></CheckDefinitions><Checks><DatabaseCreationDate>2013/03/07 15:41:57</DatabaseCreationDate><UsagePeriod From=\"2013/08/01 00:00:00\" To=\"2014/07/31 23:59:59\" /><DatabaseIdentifier>192672883</DatabaseIdentifier></Checks><LicensedModules><Module>jismes</Module></LicensedModules></License>");
				// db creation date true 4.7
//				"<?xml version=\"1.0\" encoding=\"UTF-8\"?><License><CheckDefinitions><CheckDefinition Name=\"DatabaseCreationDate\" Enabled=\"true\" FlagExit=\"true\"/><CheckDefinition Name=\"UsagePeriod\" Enabled=\"true\" FlagExit=\"false\"/><CheckDefinition Name=\"DatabaseIdentifier\" Enabled=\"true\" FlagExit=\"true\"/></CheckDefinitions><Checks><DatabaseCreationDate>2013/04/07 15:41:57</DatabaseCreationDate><UsagePeriod From=\"2013/08/01 00:00:00\" To=\"2014/07/31 23:59:59\" /><DatabaseIdentifier>1926728837</DatabaseIdentifier></Checks><LicensedModules><Module>jismes</Module></LicensedModules></License>");
				// db creation date false 4.7
//				"<?xml version=\"1.0\" encoding=\"UTF-8\"?><License><CheckDefinitions><CheckDefinition Name=\"DatabaseCreationDate\" Enabled=\"false\" FlagExit=\"true\"/><CheckDefinition Name=\"UsagePeriod\" Enabled=\"true\" FlagExit=\"false\"/><CheckDefinition Name=\"DatabaseIdentifier\" Enabled=\"true\" FlagExit=\"true\"/></CheckDefinitions><Checks><DatabaseCreationDate>2013/04/07 15:41:57</DatabaseCreationDate><UsagePeriod From=\"2013/08/01 00:00:00\" To=\"2014/07/31 23:59:59\" /><DatabaseIdentifier>1926728837</DatabaseIdentifier></Checks><LicensedModules><Module>jismes</Module></LicensedModules></License>");
//				"License is invalid! Application will stop running!");
//				"License is expired!");
		StringBuffer encryptStr = new StringBuffer();
		for (int i = 1; i <= (licstr.length() / 117) + 1; i++) {
			String str = licstr.substring((i - 1) * 117,
					i * 117 > licstr.length() ? licstr.length() : i * 117);
			encryptStr.append(new RSACryptoEngine(new RSAStaticKeyProvider())
					.encryptValue(str).trim());
			System.out.println(encryptStr.length());
			System.out.println(str);
		}
		System.out.println(encryptStr);
		System.out.println(true||true);
	}

	public static void main(String[] args) {
		getEncrypt();
	}
}