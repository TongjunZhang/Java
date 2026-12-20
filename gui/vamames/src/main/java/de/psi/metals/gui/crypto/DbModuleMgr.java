/*
 * ********************************************************************
 * LicMgr.java $Revision: 3178 $
 *
 * Project:  base4jgui
 *
 * (C) Copyright PSI-BT Duesseldorf (Germany) 2009
 * All Rights Reserved
 *
 * Last Change: $Date: 2013-12-05 11:17:07 +0800 (周四, 05 十二月 2013) $ $Author: JBFan $
 * ======================================================================****
 */
package de.psi.metals.gui.crypto;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.math.BigDecimal;
import java.security.GeneralSecurityException;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;

import javax.swing.JOptionPane;

import org.jdom.Document;
import org.jdom.Element;
import org.jdom.JDOMException;
import org.jdom.input.SAXBuilder;

/**
 * Management of installed licenses. Licenses are read from the database and
 * evaluated.
 * <p>
 * The public interface has 2 methods: <br>
 * boolean hasLic() checks valid license for given module <br>
 * getError() returns a rough hint of where the problem was when no license was
 * found at all.
 * 
 * @author MWolf
 */
public final class DbModuleMgr {
	// set this only at development time!
	private static final boolean DEBUG = false;
	// some minimal info about problems when retrieving licenses.
	// These are transported to the user interface as 80501, etc.
	private static final int ERR_INIT = 1;
	// private static final int ERR_SQL = 2;
	private static final int ERR_OTHER = 5;
	static final String DATE_FORMAT = "yyyy/MM/dd HH:mm:ss";
	
	private static MgrImpl impl;
	private static int errCode = 0;

	/**
	 * expired message
	 */
	public static String expiredMsg = "fDtvYXm+ESU9eDIc04nDEpvTX1BLiQOG4xxRKkhFDx+2OAVqbUUUBOfpMRt47MzOTlpIs6aJMyvX" + "\n"
			+ "qg1quz4Ka4erWrRciawHj70+zpdqCrW8rWKS336n4ws46CiG+fUwBdOBT9OtVhibjitHtX/ZjjTA" + "\n"
			+ "oGeBFfnSA/ruJ6Js+Vc=";
	/**
	 * parse date string to date
	 * 
	 * @param date
	 * @return
	 */
	public static final Date parseStr2Date(String date) {
		SimpleDateFormat fmt = new SimpleDateFormat(DATE_FORMAT);
		fmt.setTimeZone(TimeZone.getTimeZone("GMT"));
		try {
			return fmt.parse(date);
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return null;
	}
	
	/**
	 * 
	 * @return
	 * @throws UnsupportedEncodingException
	 */
	public static final String getWarningMessage(StringBuffer msg) throws UnsupportedEncodingException{
		
		return new String(getLicenseBytes(msg), "UTF-8");
	}

	/**
	 * get lic
	 * 
	 * @param value
	 * @return
	 */
	public static byte[] getLicenseBytes(StringBuffer value) {
		StringBuffer decryptStr = new StringBuffer();
		/*
		 * get RSACryptoEngine
		 */
		RSACryptoEngine rsaEngine = new RSACryptoEngine(
				new RSAStaticKeyProvider());
		/*
		 * decrypt
		 */
		for (int i = 1; i <= (value.length() / 176) + 1; i++) {
			String str = value.substring((i - 1) * 176,
					i * 176 > value.length() ? value.length() : i * 176);
			try {
				decryptStr.append(rsaEngine.decryptValue(str).trim());
			} catch (Exception ex) {

			}
		}

		byte[] val;
		try {
			val = decryptStr.toString().getBytes("UTF-8");
			return val;
		} catch (UnsupportedEncodingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return null;
	}

	/**
	 * encrypt str
	 * 
	 * @param licstr
	 */
	public static void getEncrypt(StringBuffer licstr) {
		// public static StringBuffer licstr = new StringBuffer(
		// "<?xml version=\"1.0\" encoding=\"UTF-8\"?><License><CheckDefinitions><CheckDefinition Name=\"DatabaseCreationDate\" Enabled=\"true\" /><CheckDefinition Name=\"UsagePeriod\" Enabled=\"true\" /><CheckDefinition Name=\"DatabaseIdentifier\" Enabled=\"true\" /></CheckDefinitions><Checks><DatabaseCreationDate>2013/03/07 15:41:57</DatabaseCreationDate><UsagePeriod From=\"2013/08/01 00:00:00\" To=\"2014/07/31 23:59:59\" /><DatabaseIdentifier>1926728837</DatabaseIdentifier></Checks><LicensedModules><Module>jismes</Module></LicensedModules></License>");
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
	}

	/**
	 * check license
	 * 
	 * @param conn
	 * @param moduleName
	 * @return
	 */
	public static final boolean hasLic(java.sql.Connection conn,
			String moduleName) {
		if (impl == null) {
			try {
				impl = new MgrImpl(conn);
			} catch (Exception e) {
				errCode = ERR_INIT;
				System.out.println("Unable to retrieve licenses: "
						+ e.toString());
				return false;
				// throw new RuntimeException("Unable to retrieve licenses", e);
			}
		}
		impl.connection = conn;
		errCode = 0;
		return impl.hasLic(moduleName);
	}

	// * ======================================================================
	/**
	 * License manager implementation.
	 */
	private static final class MgrImpl {
		private Connection connection;
		// private ArrayList<LicenseReader.License> lcache;
		// we only store encrypted data as member to inhibit maliciously
		// installing new licenses using reflection.
		private ArrayList<byte[]> lcache;
		private Checker checker;
		private DbValues dbValues;

		/**
		 * Exit message
		 */
		String exitMsg = "OdDsPILQPsBVZPnguQPlUNDIGzZJOa0DPOqTdg74HHGDfdsUdLcRRMQ1qb+qCeG4bQDWSARFJUTM" + "\n"
				+ "7mlQ8cZ37qSkkMRvawzaOsb+bM97yQv0QPH6S8WBjJQHj1WRckGfNvDp5GTG5dxgusygXQ/PqYyP" + "\n"
				+ "LZOaB/ehiBFUpoGjzHo=";
		
		private MgrImpl(Connection conn) throws SQLException,
				GeneralSecurityException {
			this.connection = conn;
			this.lcache = new ArrayList<byte[]>();
			Store store = new Store();
			store.read(connection, lcache);
			store = null;
		}

		/**
		 * check license
		 * 
		 * @param moduleName
		 * @return
		 */
		boolean hasLic(String moduleName) {
			Store store = new Store();

			// convert to cleartext and skip any unreadable input.
			// Unreadable entries are set to null.
			boolean licenseResult = true;
			// this must work since we did it already when reading it
			// from the DB:
			if (checker == null) {

				checker = new Checker();
			}
			if (dbValues == null) {
				dbValues = new DbValues(connection);
			}
			licenseResult = checker.getFlagValid(lcache, 
					dbValues);
			if( !licenseResult ){
				if(checker.getFlagExit()){
					try {
						JOptionPane.showMessageDialog(null, DbModuleMgr.getWarningMessage(new StringBuffer(exitMsg)), null, JOptionPane.ERROR_MESSAGE);
					} catch (UnsupportedEncodingException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
					System.exit(0);
				}
			}

			store = null;
			//added by Tzhang 2013-12-18
			licenseResult = true;
			return licenseResult;
		}
	} // class MgrImpl

	// * ======================================================================

	/**
	 * Check license fields
	 */
	private static final class Checker {
		// XML tag names for checks recognized by this Checker:
		static final String CK_DATABASEID = "DatabaseIdentifier";
		static final String CK_DATABASE_CRTIME = "DatabaseCreationDate";
		static final String CK_USAGE_PERIOD = "UsagePeriod";

		/**
		 * define
		 */
		static final String CHECKDEFINITIONS = "CheckDefinitions";
		static final String CHECKS = "Checks";
		static final String LICENSEMODULES = "LicensedModules";

		/**
		 * Map for storing check definitions
		 */
		Map<String, Boolean> checkDefines = new HashMap<String, Boolean>();
		/**
		 * Map for storing exit flag
		 */
		Map<String, Boolean> checkExits = new HashMap<String,Boolean>();
		/**
		 * Map for storing check values
		 */
		Map<String, Object> checkValues = new HashMap<String, Object>() ;	
		
		/**
		 * List for storing usage period
		 */
		List<Date> usagePeriod = new ArrayList<Date>();
		/**
		 * flag checked or not
		 */
		boolean flagChecked = false;
		/**
		 * flag valid
		 */
		boolean flagValid = false;
		
		/**
		 * flag whether exit
		 */
		boolean flagExit = false; 

		public boolean getFlagExit(){
			return flagExit;
		}
		/**
		 * parse xml
		 * 
		 * @param in
		 * @throws JDOMException
		 * @throws IOException
		 */
		public void parseXml(InputStream in) throws JDOMException, IOException {
			SAXBuilder saxReader = new SAXBuilder();
			Document document = saxReader.build(in);
			Element lics = document.getRootElement();
			List<Element> elements = lics.getChildren();
			for (Element iEle : elements) {
				/*
				 * get checkdefinition
				 */
				if (CHECKDEFINITIONS.equals(iEle.getName())) {
					List<Element> defines = iEle.getChildren();
					for (Element iDefine : defines) {
						/*
						 * set
						 */
						checkDefines.put(iDefine.getAttributeValue("Name"),
								"true".equals(iDefine.getAttributeValue(
										"Enabled").toLowerCase()) ? true
										: false);
						/*
						 * check whether stop application or not
						 */
						checkExits.put(iDefine.getAttributeValue("Name"),
								"true".equals(iDefine.getAttributeValue(
										"FlagExit").toLowerCase()) ? true
										: false);
					}
					/*
					 * get item for validation
					 */
				} else if (CHECKS.equals(iEle.getName())) {
					List<Element> checks = iEle.getChildren();
					for (Element iCheck : checks) {
						/*
						 * get usage period
						 */
						if (CK_USAGE_PERIOD.equals(iCheck.getName())) {
							/**
							 * check defintions
							 */
							if (checkDefines.get(CK_USAGE_PERIOD)) {
								if ("".equals(iCheck.getAttributeValue("From"))
										|| iCheck.getAttributeValue("From") == null) {
									break;
								} else if ("".equals(iCheck
										.getAttributeValue("To"))
										|| iCheck.getAttributeValue("To") == null) {
									break;
								}
								usagePeriod.add(parseStr2Date(iCheck
										.getAttributeValue("From")));
								usagePeriod.add(parseStr2Date(iCheck
										.getAttributeValue("To")));
								checkValues.put(CK_USAGE_PERIOD, usagePeriod);
								
							}
						} else if (CK_DATABASE_CRTIME.equals(iCheck.getName())) {
							if (checkDefines.get(CK_DATABASE_CRTIME)) {
								if ("".equals(iCheck.getText())
										|| iCheck.getText() == null) {
									break;
								}
								checkValues.put(CK_DATABASE_CRTIME,
										parseStr2Date(iCheck.getText()));
								
							}
						} else if (CK_DATABASEID.equals(iCheck.getName())) {
							if (checkDefines.get(CK_DATABASEID)) {
								if ("".equals(iCheck.getText())
										|| iCheck.getText() == null) {
									break;
								}
								checkValues
										.put(CK_DATABASEID, iCheck.getText());
								
							}
						}
					}

				} else if (LICENSEMODULES.equals(iEle.getName())) {

				}

			}
		}

		/**
		 * validation
		 * 
		 * @param dbValues
		 * @return
		 */
		public boolean doCheck(ArrayList<byte[]> lcache, DbValues dbValues) {
			for (byte[] bytes : lcache) {
				try {
					parseXml(new ByteArrayInputStream(bytes));
					boolean flag = checkDbId(dbValues)
							&& checkDbCreated(dbValues)
							&& checkUsagePeriod(dbValues);
					flagValid = flagValid || flag;
					clean();
				} catch (JDOMException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}

			}
			flagChecked = true;
			return flagValid;

		}
		
		private void clean(){
			checkValues = new HashMap<String, Object>();
			checkDefines = new HashMap<String, Boolean>();
			checkExits = new HashMap<String, Boolean>();
			usagePeriod = new ArrayList<Date>();
			
		}
		/**
		 * @param dbValues
		 */
		private final boolean checkDbId(DbValues dbValues) {
			/**
			 * judge whether check dbid or not
			 */
			
			if (checkValues.containsKey(CK_DATABASEID)) {
				if (dbValues.isValid()
						&& dbValues.getDbId() != null
						&& dbValues.getDbId().equalsIgnoreCase(
								(String) checkValues.get(CK_DATABASEID))) {
					return true;
				}
				flagExit = flagExit || checkExits.get(CK_DATABASEID);
				return false;
			}
			return true;
		}

		/**
		 * check database creation time
		 * 
		 * @param dbValues
		 */
		private final boolean checkDbCreated(DbValues dbValues) {
			/**
			 * judge whether check db creation time or not
			 */
			
			if (checkValues.containsKey(CK_DATABASE_CRTIME)) {
				if (dbValues.isValid()
						&& dbValues.getDbId() != null
						&& dbValues.getDbCreated().getTime() == ((Date) checkValues
								.get(CK_DATABASE_CRTIME)).getTime()) {
					return true;
				}
				flagExit = flagExit || checkExits.get(CK_DATABASE_CRTIME);
				return false;
			}
			return true;
		}

		/**
		 * check validation period
		 * 
		 * @param fromTo
		 * @return
		 */
		private final boolean checkUsagePeriod(DbValues dbValues) {

			/**
			 * judge whether check db creation time or not
			 */
			
			if (checkValues.containsKey(CK_USAGE_PERIOD)) {

				if (dbValues.isValid()
						&& dbValues.getDbId() != null
						&& dbValues.getDbCurrentDT().getTime() > ((List<Date>) checkValues
								.get(CK_USAGE_PERIOD)).get(0).getTime()
						&& dbValues.getDbCurrentDT().getTime() < ((List<Date>) checkValues
								.get(CK_USAGE_PERIOD)).get(1).getTime()) {
					return true;
				}
				flagExit = flagExit || checkExits.get(CK_USAGE_PERIOD);
				return false;
			}
			return true;
		}

		/**
		 * get validation
		 * 
		 * @param dbValues
		 * @return
		 */
		public boolean getFlagValid(ArrayList<byte[]> lcache, DbValues dbValues) {
			if (flagChecked) {
				return flagValid;
			} else {
				return doCheck(lcache, dbValues);
			}
		}

	} // class Checker

	// * ======================================================================

	/**
	 * Encapsulated chached Database identification values. readDb() must be
	 * called to update values from the database.
	 */
	private static final class DbValues {
		private String dbId;
		private Date dbCreated;
		private Date dbCurrentDT;
		private boolean valid = false;

		DbValues(Connection con) {
			readDb(con);
		}

		boolean isValid() {
			return valid;
		}

		Date getDbCreated() {
			return dbCreated;
		}

		String getDbId() {
			return dbId;
		}

		Date getDbCurrentDT() {
			return dbCurrentDT;
		}

		/**
		 * get db info dbid dbcreation date
		 * 
		 * @param con
		 */
		private void readDb(Connection con) {
			Statement stmt = null;
			ResultSet rs = null;
			try {
				stmt = con.createStatement();
				String sql = "SELECT DBID, TO_CHAR(CREATED,'YYYY/MM/DD HH24:MI:SS') DBCRATED, TO_CHAR(SYSDATE,'YYYY/MM/DD HH24:MI:SS') CURRENTDT FROM V$DATABASE";
				rs = stmt.executeQuery(sql);
				if (rs.next()) {
					dbId = rs.getString(1);
					dbCreated = parseStr2Date(rs.getString(2));
					dbCurrentDT = parseStr2Date(rs.getString(3));
					valid = true;
				} else {
					valid = false;
				}
			} catch (SQLException ex) {
				// log.debug("getSysDate: ", ex);
				valid = false;
			} finally {
				try {
					if (stmt != null) {
						stmt.close();
					}
				} catch (SQLException ignore) {
				}
			}
		}

	}

	// * ======================================================================

	/**
	 * Encapsulates license retrieval from persistent store (database),
	 * including decryption.
	 */
	private static final class Store {

		// void read(ArrayList<LicenseReader.License> outputList)
		void read(Connection connection, ArrayList<byte[]> outputList)
				throws SQLException, GeneralSecurityException {
			String sql = "SELECT LICENSE_ID, LICENSE_VALUE FROM LICENSES";
			Statement stmt = null;
			ResultSet rs = null;
			try {
				stmt = connection.createStatement();
				rs = stmt.executeQuery(sql);
				// security provider not found etc -> throws exception here!
				while (rs.next()) {
					// get license_id
					BigDecimal id = rs.getBigDecimal("LICENSE_ID");
					// get license_value
					StringBuffer value = new StringBuffer(
							rs.getString("LICENSE_VALUE"));

					byte[] val = getLicenseBytes(value);

					outputList.add(val);
				}
			} catch (SQLException ex) {
				// log.debug("getSysDate: ", ex);
				throw ex;
			} finally {
				try {
					if (stmt != null) {
						stmt.close();
					}
				} catch (SQLException ignore) {
				}
			}
		}

	} // class Store

}