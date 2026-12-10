package io.mosip.testrig.pmpuiv2.utility;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.apache.log4j.Logger;
import org.reflections.Reflections;
import org.testng.TestListenerAdapter;
import org.testng.TestNG;
import org.testng.xml.XmlClass;
import org.testng.xml.XmlSuite;
import org.testng.xml.XmlTest;

import io.mosip.testrig.pmpuiv2.dbaccess.DBManager;
import io.mosip.testrig.pmpuiv2.fw.util.AdminTestUtil;
import io.mosip.testrig.pmpuiv2.fw.util.CertificateGenerationUtil;
import io.mosip.testrig.pmpuiv2.kernel.util.ConfigManager;
import io.mosip.testrig.pmpuiv2.pages.BasePage;

public class TestRunner {
	static TestListenerAdapter tla = new TestListenerAdapter();
	public static List<String> knownIssues = new ArrayList<>();
	public static String jarUrl = TestRunner.class.getProtectionDomain().getCodeSource().getLocation().getPath();
	public static String uin = "";
	public static String perpetualVid = "";
	public static String onetimeuseVid = "";
	public static String temporaryVid = "";

	static TestNG testNg;
	private static final Logger logger = Logger.getLogger(TestRunner.class);

	public static void main(String[] args) throws Exception {
		AdminTestUtil.initialize();
		CertificateGenerationUtil.generateAllCertificates();
		try (BufferedReader br = new BufferedReader(new FileReader(getResourcePath() + "/config/knownIssues.txt"))) {
			String line;
			while ((line = br.readLine()) != null) {
				if (!line.trim().isEmpty()) {
					knownIssues.add(line.trim());
				}
			}
			logger.info("Known Issues Loaded: " + knownIssues);
		} catch (Exception e) {
			logger.warn("knownIssues.txt not found or unreadable: " + e.getMessage());
		}
		startTestRunner();

	}

	public static void startTestRunner() throws Exception {
		String loginLangConfig = ConfigManager.getloginlang();
		String[] languages = (loginLangConfig == null || loginLangConfig.trim().isEmpty())
				? new String[] { loginLangConfig }
				: loginLangConfig.split(",");

		for (int i = 0; i < languages.length; i++) {
			String lang = languages[i] == null ? null : languages[i].trim();
			if (languages.length > 1 && (lang == null || lang.isEmpty())) {
				throw new IllegalArgumentException("loginlang must not contain empty language values");
			}
			if (lang != null && !lang.isEmpty()) {
				ConfigManager.setloginlang(lang);
			}
			initAllLocalizedPages(lang);
			if (languages.length > 1) {
				logger.info(
						"===== Running suite for language: " + lang + " (" + (i + 1) + "/" + languages.length + ") =====");
			}

			runSuiteOnce();

			// Reset test data so the next language (if any) starts from a clean state
			DBManager.cleanUpPartnerUiV2Data();
		}

		System.exit(0);
	}

	private static void initAllLocalizedPages(String lang) throws Exception {
		Reflections reflections = new Reflections("io.mosip.testrig.pmpuiv2.pages");
		Set<Class<? extends BasePage>> pageClasses = reflections.getSubTypesOf(BasePage.class);
		for (Class<? extends BasePage> pageClass : pageClasses) {
			try {
				pageClass.getMethod("init", String.class).invoke(null, lang);
			} catch (NoSuchMethodException e) {
			}
		}
	}

	private static void runSuiteOnce() throws Exception {
		File homeDir = null;
		TestNG runner = new TestNG();
		if (!ConfigManager.gettestcases().equals("")) {

			XmlSuite suite = new XmlSuite();
			suite.setName("MySuite");
			// Sequential order applies only to the classes listed for the selected scenario.
			suite.setPreserveOrder(true);
			suite.addListener("io.mosip.testrig.pmpuiv2.utility.EmailableReport");

			// Define all available XmlClasses
			XmlClass partnerAdminCreation = new XmlClass("io.mosip.testrig.pmpuiv2.testcase.PartnerAdminCreation");
			XmlClass authPartnerCreation = new XmlClass("io.mosip.testrig.pmpuiv2.testcase.AuthPartnerCreation");
			XmlClass devicePartnerCreation = new XmlClass("io.mosip.testrig.pmpuiv2.testcase.DevicePartnerCreation");
			XmlClass ftmPartnerCreation = new XmlClass("io.mosip.testrig.pmpuiv2.testcase.FtmPartnerCreation");
			XmlClass policyAdminAndPartnerCreation = new XmlClass(
					"io.mosip.testrig.pmpuiv2.testcase.PolicyAdminAndPartnerCreation");
			XmlClass deactivatePartnerCreation = new XmlClass(
					"io.mosip.testrig.pmpuiv2.testcase.DeactivatePartnerCreation");
			XmlClass ftmDeviceTest = new XmlClass("io.mosip.testrig.pmpuiv2.testcase.FtmDeviceTest");
			XmlClass sbiCreationTest = new XmlClass("io.mosip.testrig.pmpuiv2.testcase.SbiCreationTest");
			XmlClass policyCreationForAuthPartner = new XmlClass(
					"io.mosip.testrig.pmpuiv2.testcase.PolicyCreationForAuthPartner");
			XmlClass oidcClientAuthPartnerTest = new XmlClass(
					"io.mosip.testrig.pmpuiv2.testcase.OidcClientAuthPartnerTest");
			XmlClass oidcClientMultilingualFieldsTest = new XmlClass(
					"io.mosip.testrig.pmpuiv2.testcase.OidcClientMultilingualFieldsTest");
			XmlClass oidcClientPartnerViewEnhancementsTest = new XmlClass(
					"io.mosip.testrig.pmpuiv2.testcase.OidcClientPartnerViewEnhancementsTest");
			XmlClass oidcClientAdminViewEnhancementsTest = new XmlClass(
					"io.mosip.testrig.pmpuiv2.testcase.OidcClientAdminViewEnhancementsTest");
			XmlClass oidcClientEditEnhancementsTest = new XmlClass(
					"io.mosip.testrig.pmpuiv2.testcase.OidcClientEditEnhancementsTest");
			XmlClass deviceCreationTest = new XmlClass("io.mosip.testrig.pmpuiv2.testcase.DeviceCreationTest");
			XmlClass policyGroupTest = new XmlClass("io.mosip.testrig.pmpuiv2.testcase.PolicyGroupTest");
			XmlClass policyGroupInfiniteScrollTest = new XmlClass(
					"io.mosip.testrig.pmpuiv2.testcase.PolicyGroupInfiniteScrollTest");
			XmlClass certificateTrustStoreTest = new XmlClass(
					"io.mosip.testrig.pmpuiv2.testcase.CertificateTrustStoreTest");
			XmlClass apiKeyAuthPartnerTest = new XmlClass("io.mosip.testrig.pmpuiv2.testcase.ApiKeyAuthPartnerTest");
			XmlClass apiKeyExpirationDateTest = new XmlClass(
					"io.mosip.testrig.pmpuiv2.testcase.ApiKeyExpirationDateTest");
			XmlClass datasharePolicyTest = new XmlClass("io.mosip.testrig.pmpuiv2.testcase.DatasharePolicyTest");
			XmlClass sbiDeviceProviderTest = new XmlClass("io.mosip.testrig.pmpuiv2.testcase.SbiDeviceProviderTest");
			XmlClass authPartnerWithoutCertificateTest = new XmlClass(
					"io.mosip.testrig.pmpuiv2.testcase.AuthPartnerWithoutCertificateTest");
			XmlClass partnerDetailsTest = new XmlClass("io.mosip.testrig.pmpuiv2.testcase.PartnerDetailsTest");
			XmlClass partnerFilterTest = new XmlClass("io.mosip.testrig.pmpuiv2.testcase.PartnerFilterTest");
			XmlClass partnerEmailFilterTest = new XmlClass("io.mosip.testrig.pmpuiv2.testcase.PartnerEmailFilterTest");
			XmlClass statusLabelActiveTest = new XmlClass("io.mosip.testrig.pmpuiv2.testcase.StatusLabelActiveTest");
			XmlClass draftConfirmationScreenTest = new XmlClass(
					"io.mosip.testrig.pmpuiv2.testcase.DraftConfirmationScreenTest");
			XmlClass partnerDeactivateOptionTest = new XmlClass(
					"io.mosip.testrig.pmpuiv2.testcase.PartnerDeactivateOptionTest");
			XmlClass partnerDeactivatedPortalTest = new XmlClass(
					"io.mosip.testrig.pmpuiv2.testcase.PartnerDeactivatedPortalTest");
			XmlClass deactivatePartner2Creation = new XmlClass(
					"io.mosip.testrig.pmpuiv2.testcase.DeactivatePartner2Creation");
			XmlClass partnerDeactivateNavigationTest = new XmlClass(
					"io.mosip.testrig.pmpuiv2.testcase.PartnerDeactivateNavigationTest");
			XmlClass deactivateDevicePartnerCreation = new XmlClass(
					"io.mosip.testrig.pmpuiv2.testcase.DeactivateDevicePartnerCreation");
			XmlClass deactivatedDeviceProviderTest = new XmlClass(
					"io.mosip.testrig.pmpuiv2.testcase.DeactivatedDeviceProviderTest");
			XmlClass deactivateFtmPartnerCreation = new XmlClass(
					"io.mosip.testrig.pmpuiv2.testcase.DeactivateFtmPartnerCreation");
			XmlClass deactivatedFtmProviderTest = new XmlClass(
					"io.mosip.testrig.pmpuiv2.testcase.DeactivatedFtmProviderTest");
			XmlClass authPolicyTest = new XmlClass("io.mosip.testrig.pmpuiv2.testcase.AuthPolicyTest");
			XmlClass individualViewApproveRejectTest = new XmlClass(
					"io.mosip.testrig.pmpuiv2.testcase.IndividualViewApproveRejectTest");
			XmlClass partnerPolicyMappingTest = new XmlClass(
					"io.mosip.testrig.pmpuiv2.testcase.PartnerPolicyMappingTest");
			XmlClass mispPartnerTest = new XmlClass("io.mosip.testrig.pmpuiv2.testcase.MispPartnerTest");
			XmlClass mispPolicyTest = new XmlClass("io.mosip.testrig.pmpuiv2.testcase.MispPolicyTest");
			XmlClass abisPartnerTest = new XmlClass("io.mosip.testrig.pmpuiv2.testcase.AbisPartnerTest");
			XmlClass abisPartnerPolicyLinkingTest = new XmlClass(
					"io.mosip.testrig.pmpuiv2.testcase.AbisPartnerPolicyLinkingTest");
			XmlClass onlineVerificationPartnerTest = new XmlClass(
					"io.mosip.testrig.pmpuiv2.testcase.OnlineVerificationPartnerTest");
			XmlClass onlineVerificationPartnerViewTest = new XmlClass(
					"io.mosip.testrig.pmpuiv2.testcase.OnlineVerificationPartnerViewTest");
			XmlClass onlineVerificationPartnerDeactivateTest = new XmlClass(
					"io.mosip.testrig.pmpuiv2.testcase.OnlineVerificationPartnerDeactivateTest");
			XmlClass mispServicesTest = new XmlClass("io.mosip.testrig.pmpuiv2.testcase.MispServicesTest");
			XmlClass manualAdjudicationPartnerTest = new XmlClass(
					"io.mosip.testrig.pmpuiv2.testcase.ManualAdjudicationPartnerTest");
			XmlClass manualAdjudicationPolicyTest = new XmlClass(
					"io.mosip.testrig.pmpuiv2.testcase.ManualAdjudicationPolicyTest");
			XmlClass biometricConfigurationTest = new XmlClass(
					"io.mosip.testrig.pmpuiv2.testcase.BiometricConfigurationTest");
			XmlClass biometricConfigurationListingTest = new XmlClass(
					"io.mosip.testrig.pmpuiv2.testcase.BiometricConfigurationListingTest");
			XmlClass biometricConfigurationViewTest = new XmlClass(
					"io.mosip.testrig.pmpuiv2.testcase.BiometricConfigurationViewTest");
			XmlClass biometricConfigurationDeleteTest = new XmlClass(
					"io.mosip.testrig.pmpuiv2.testcase.BiometricConfigurationDeleteTest");
			XmlClass mapBiometricExtractorProviderTest = new XmlClass(
					"io.mosip.testrig.pmpuiv2.testcase.MapBiometricExtractorProviderTest");

			List<XmlClass> classes = new ArrayList<>();
			String[] scenarioNames = ConfigManager.gettestcases().split(",");

			for (String test : scenarioNames) {
				switch (test.trim()) {

				// STEP 1
				case "PartnerAdminCreation":
					addClassIfAbsent(classes, partnerAdminCreation);
					break;
				case "AuthPartnerCreation":
					addClassIfAbsent(classes, partnerAdminCreation, authPartnerCreation);
					break;
				case "DevicePartnerCreation":
					addClassIfAbsent(classes, partnerAdminCreation, devicePartnerCreation);
					break;
				case "FtmPartnerCreation":
					addClassIfAbsent(classes, partnerAdminCreation, ftmPartnerCreation);
					break;
				case "PolicyAdminAndPartnerCreation":
					addClassIfAbsent(classes, partnerAdminCreation, policyAdminAndPartnerCreation);
					break;
				case "DeactivatePartnerCreation":
					addClassIfAbsent(classes, partnerAdminCreation, deactivatePartnerCreation);
					break;

				// STEP 2
				case "FtmDeviceTest":
					addClassIfAbsent(classes, partnerAdminCreation, ftmPartnerCreation, ftmDeviceTest);
					break;
				case "SbiCreationTest":
					addClassIfAbsent(classes, partnerAdminCreation, devicePartnerCreation, sbiCreationTest);
					break;
				case "PolicyCreationForAuthPartner":
					addClassIfAbsent(classes, partnerAdminCreation, authPartnerCreation, policyCreationForAuthPartner);
					break;

				// STEP 3
				case "OidcClientAuthPartnerTest":
					addClassIfAbsent(classes, partnerAdminCreation, authPartnerCreation, policyCreationForAuthPartner,
							oidcClientAuthPartnerTest);
					break;
				case "OidcClientMultilingualFieldsTest":
					addClassIfAbsent(classes, partnerAdminCreation, authPartnerCreation, policyCreationForAuthPartner,
							oidcClientMultilingualFieldsTest);
					break;
				case "OidcClientPartnerViewEnhancementsTest":
					addClassIfAbsent(classes, partnerAdminCreation, authPartnerCreation, policyCreationForAuthPartner,
							oidcClientPartnerViewEnhancementsTest);
					break;
				case "OidcClientAdminViewEnhancementsTest":
					addClassIfAbsent(classes, partnerAdminCreation, authPartnerCreation, policyCreationForAuthPartner,
							oidcClientAdminViewEnhancementsTest);
					break;
				case "OidcClientEditEnhancementsTest":
					addClassIfAbsent(classes, partnerAdminCreation, authPartnerCreation, policyCreationForAuthPartner,
							oidcClientEditEnhancementsTest);
					break;
				case "DeviceCreationTest":
					addClassIfAbsent(classes, partnerAdminCreation, devicePartnerCreation, sbiCreationTest,
							deviceCreationTest);
					break;
				case "DraftConfirmationScreenTest":
					addClassIfAbsent(classes, partnerAdminCreation, policyAdminAndPartnerCreation, policyGroupTest,
							draftConfirmationScreenTest);
					break;
				case "PolicyGroupTest":
					addClassIfAbsent(classes, partnerAdminCreation, policyAdminAndPartnerCreation, policyGroupTest);
					break;
				case "PolicyGroupInfiniteScrollTest":
					addClassIfAbsent(classes, partnerAdminCreation, policyGroupInfiniteScrollTest);
					break;

				// STEP 4
				case "CertificateTrustStoreTest":
					addClassIfAbsent(classes, partnerAdminCreation, certificateTrustStoreTest);
					break;
				case "ApiKeyAuthPartnerTest":
					addClassIfAbsent(classes, partnerAdminCreation, authPartnerCreation, policyCreationForAuthPartner,
							apiKeyAuthPartnerTest);
					break;
				case "ApiKeyExpirationDateTest":
					addClassIfAbsent(classes, partnerAdminCreation, authPartnerCreation, policyCreationForAuthPartner,
							apiKeyAuthPartnerTest, apiKeyExpirationDateTest);
					break;
				case "DatasharePolicyTest":
					addClassIfAbsent(classes, partnerAdminCreation, policyAdminAndPartnerCreation, policyGroupTest,
							datasharePolicyTest);
					break;
				case "SbiDeviceProviderTest":
					addClassIfAbsent(classes, partnerAdminCreation, devicePartnerCreation, sbiCreationTest,
							deviceCreationTest, sbiDeviceProviderTest);
					break;

				// STEP 5
				case "AuthPartnerWithoutCertificateTest":
					addClassIfAbsent(classes, partnerAdminCreation, authPartnerCreation,
							authPartnerWithoutCertificateTest);
					break;
				case "PartnerDetailsTest":
					addClassIfAbsent(classes, partnerAdminCreation, deactivatePartnerCreation, partnerDetailsTest);
					break;
				case "PartnerFilterTest":
					addClassIfAbsent(classes, partnerAdminCreation, deactivatePartnerCreation, partnerDetailsTest,
							partnerFilterTest);
					break;
				case "PartnerEmailFilterTest":
					addClassIfAbsent(classes, partnerAdminCreation, deactivatePartnerCreation, partnerDetailsTest,
							partnerEmailFilterTest);
					break;
				case "StatusLabelActiveTest":
					addClassIfAbsent(classes, partnerAdminCreation, authPartnerCreation, deactivatePartnerCreation,
							partnerDetailsTest, statusLabelActiveTest);
					break;
				case "PartnerDeactivateOptionTest":
					addClassIfAbsent(classes, partnerAdminCreation, deactivatePartnerCreation, partnerDetailsTest,
							partnerDeactivateOptionTest);
					break;
				case "DeactivatePartner2Creation":
					addClassIfAbsent(classes, partnerAdminCreation, deactivatePartnerCreation,
							deactivatePartner2Creation);
					break;
				case "PartnerDeactivateNavigationTest":
					addClassIfAbsent(classes, partnerAdminCreation, deactivatePartnerCreation,
							deactivatePartner2Creation, partnerDeactivateNavigationTest);
					break;
				case "DeactivateDevicePartnerCreation":
					addClassIfAbsent(classes, partnerAdminCreation, deactivateDevicePartnerCreation);
					break;
				case "DeactivatedDeviceProviderTest":
					addClassIfAbsent(classes, partnerAdminCreation, deactivateDevicePartnerCreation,
							deactivatedDeviceProviderTest);
					break;
				case "DeactivateFtmPartnerCreation":
					addClassIfAbsent(classes, partnerAdminCreation, deactivateFtmPartnerCreation);
					break;
				case "DeactivatedFtmProviderTest":
					addClassIfAbsent(classes, partnerAdminCreation, deactivateFtmPartnerCreation,
							deactivatedFtmProviderTest);
					break;
				// policyCreationForAuthPartner is needed for the policy-request scenario to reach Submit.
				case "PartnerDeactivatedPortalTest":
					addClassIfAbsent(classes, partnerAdminCreation, authPartnerCreation, policyCreationForAuthPartner,
							deactivatePartnerCreation, partnerDetailsTest, partnerDeactivateOptionTest,
							partnerDeactivatedPortalTest);
					break;
				case "AuthPolicyTest":
					addClassIfAbsent(classes, partnerAdminCreation, policyAdminAndPartnerCreation, policyGroupTest,
							authPolicyTest);
					break;
				case "PartnerPolicyMappingTest":
					addClassIfAbsent(classes, partnerAdminCreation, authPartnerCreation, policyCreationForAuthPartner,
							partnerPolicyMappingTest);
					break;
				case "IndividualViewApproveRejectTest":
					// The FTM and SBI individual views are checked too, so their fixtures are needed.
					addClassIfAbsent(classes, partnerAdminCreation, authPartnerCreation, policyCreationForAuthPartner,
							partnerPolicyMappingTest, devicePartnerCreation, sbiCreationTest, ftmPartnerCreation,
							ftmDeviceTest, individualViewApproveRejectTest);
					break;
				case "MispPartnerTest":
					addClassIfAbsent(classes, partnerAdminCreation, mispPartnerTest);
					break;
				case "MispPolicyTest":
					addClassIfAbsent(classes, partnerAdminCreation, mispPartnerTest, mispPolicyTest);
					break;
				case "AbisPartnerTest":
					addClassIfAbsent(classes, partnerAdminCreation, abisPartnerTest);
					break;
				case "AbisPartnerPolicyLinkingTest":
					addClassIfAbsent(classes, partnerAdminCreation, abisPartnerPolicyLinkingTest);
					break;
				case "OnlineVerificationPartnerTest":
					addClassIfAbsent(classes, partnerAdminCreation, onlineVerificationPartnerTest);
					break;
				case "OnlineVerificationPartnerViewTest":
					addClassIfAbsent(classes, partnerAdminCreation, onlineVerificationPartnerViewTest);
					break;
				case "OnlineVerificationPartnerDeactivateTest":
					addClassIfAbsent(classes, partnerAdminCreation, onlineVerificationPartnerDeactivateTest);
					break;
				case "ManualAdjudicationPartnerTest":
					addClassIfAbsent(classes, partnerAdminCreation, manualAdjudicationPartnerTest);
					break;
				case "ManualAdjudicationPolicyTest":
					addClassIfAbsent(classes, partnerAdminCreation, manualAdjudicationPartnerTest,
							manualAdjudicationPolicyTest);
					break;
				case "MispServicesTest":
					addClassIfAbsent(classes, partnerAdminCreation, mispPartnerTest, mispPolicyTest, mispServicesTest);
					break;
				case "BiometricConfigurationTest":
					addClassIfAbsent(classes, partnerAdminCreation, biometricConfigurationTest);
					break;
				case "BiometricConfigurationListingTest":
					addClassIfAbsent(classes, partnerAdminCreation, biometricConfigurationTest,
							biometricConfigurationListingTest);
					break;
				case "BiometricConfigurationViewTest":
					addClassIfAbsent(classes, partnerAdminCreation, biometricConfigurationTest,
							biometricConfigurationViewTest);
					break;
				case "BiometricConfigurationDeleteTest":
					addClassIfAbsent(classes, partnerAdminCreation, biometricConfigurationDeleteTest);
					break;
				case "MapBiometricExtractorProviderTest":
					addClassIfAbsent(classes, partnerAdminCreation, mapBiometricExtractorProviderTest);
					break;

				// Unknown test name
				default:
					logger.warn("Unknown test name: " + test);
				}
			}

			XmlTest test = new XmlTest(suite);
			test.setName("MyTest");
			test.setPreserveOrder(true);
			test.setXmlClasses(classes);

			List<XmlSuite> suites = new ArrayList<>();
			suites.add(suite);

			runner.setXmlSuites(suites);

		} else {
			List<String> suitefiles = new ArrayList<>();
			homeDir = new File(getResourcePath() + "/testngFile");

			File[] files = homeDir.listFiles();
			if (files != null) {
				for (File file : files) {
					if (file.getName() != null) {
						suitefiles.add(file.getAbsolutePath());
					}
				}
			} else {
				logger.warn("No test suite files found in: " + homeDir.getAbsolutePath());
			}

			runner.setTestSuites(suitefiles);
		}

		System.getProperties().setProperty("testng.output.dir", "testng-report");
		runner.setOutputDirectory("testng-report");
		String currentLang = ConfigManager.getloginlang();
		String langSuffix = (currentLang == null || currentLang.isEmpty()) ? "" : "-" + currentLang;
		System.getProperties().setProperty("emailable.report2.name",
				"PMPUI-" + BaseTestCaseFunc.environment + "-run-" + BaseClass.Date() + langSuffix + "-report.html");

		runner.run();

		// DB cleanup
		DBManager.cleanUpPartnerUiV2Data();
		System.exit(0);
	}

	private static void addClassIfAbsent(List<XmlClass> classes, XmlClass... xmlClasses) {
		for (XmlClass xmlClass : xmlClasses) {
			if (!classes.contains(xmlClass)) {
				classes.add(xmlClass);
			}
		}
	}

	public static String getGlobalResourcePath() {
		if (checkRunType().equalsIgnoreCase("JAR")) {
			return new File(jarUrl).getParentFile().getAbsolutePath().toString();
		} else if (checkRunType().equalsIgnoreCase("IDE")) {
			String path = new File(TestRunner.class.getClassLoader().getResource("").getPath()).getAbsolutePath()
					.toString();
			if (path.contains("test-classes"))
				path = path.replace("test-classes", "classes");
			return path;
		}
		return "Global Resource File Path Not Found";
	}

	public static String getResourcePath() {
		if (checkRunType().equalsIgnoreCase("JAR")) {
			return new File(jarUrl).getParentFile().getAbsolutePath().toString() + "/resources";
		} else if (checkRunType().equalsIgnoreCase("IDE")) {
			String path = System.getProperty("user.dir") + System.getProperty("path.config");

			if (path.contains("test-classes"))
				path = path.replace("test-classes", "classes");
			return path;
		}
		return "Global Resource File Path Not Found";
	}

	public static String checkRunType() {
		if (TestRunner.class.getResource("TestRunner.class").getPath().toString().contains(".jar"))
			return "JAR";
		else
			return "IDE";
	}

	public static String GetKernalFilename() {
		String path = System.getProperty("env.user");
		String kernalpath = null;
		if (System.getProperty("env.user") == null || System.getProperty("env.user").equals("")) {
			kernalpath = "Kernel.properties";

		} else {
			kernalpath = "Kernel_" + path + ".properties";
		}
		return kernalpath;
	}

}
