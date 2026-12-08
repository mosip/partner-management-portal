package io.mosip.testrig.pmpuiv2.testcase;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import org.testng.annotations.Test;

import io.mosip.testrig.pmpuiv2.pages.BiometricConfigurationPage;
import io.mosip.testrig.pmpuiv2.pages.DashboardPage;
import io.mosip.testrig.pmpuiv2.utility.BaseClass;
import io.mosip.testrig.pmpuiv2.utility.GlobalConstants;

@Test(groups = { "BiometricConfigurationListingTest" })
public class BiometricConfigurationListingTest extends BaseClass {

	private DashboardPage dashboardPage;
	private BiometricConfigurationPage biometricConfigurationPage;

	private static String existingConfigName;

	public BiometricConfigurationListingTest() {
		this.userid = GlobalConstants.PARTNER_ADMIN;
		this.password = GlobalConstants.PARTNER_PASSWORD;
	}

	@Test(priority = 1, description = "Verifying Biometric Configuration Listing Table")
	public void VerifyingBiometricConfigurationListingTable() {
		dashboardPage = new DashboardPage(driver);
		biometricConfigurationPage = new BiometricConfigurationPage(driver);

		biometricConfigurationPage.openListFromDashboard(dashboardPage);
		createListingFixture();

		assertTrue(biometricConfigurationPage.isListingTableDisplayed(),
				GlobalConstants.isBiometricConfigurationListingTableDisplayed);
		assertTrue(biometricConfigurationPage.areListingTableColumnsDisplayed(),
				GlobalConstants.isBiometricConfigurationListingColumnsDisplayed);
		assertTrue(biometricConfigurationPage.isCreateButtonTopDisplayed(),
				"Create Configuration button should be at top-right when configurations exist");
		assertTrue(biometricConfigurationPage.isFilterButtonDisplayed(),
				GlobalConstants.isBiometricConfigurationFilterButtonDisplayed);

		biometricConfigurationPage.clickOnSortAsc("configName");
		assertTrue(biometricConfigurationPage.waitForConfigurationNamesSorted(true),
				"Configuration list should finish re-rendering in ascending name order");
		List<String> sortedNames = biometricConfigurationPage.getVisibleConfigurationNames();
		List<String> expectedOrder = new ArrayList<>(sortedNames);
		expectedOrder.sort(Comparator.naturalOrder());
		assertEquals(sortedNames, expectedOrder,
				"Configuration names should be ascending after sorting by name");
		biometricConfigurationPage.clickOnSortDesc("createdDateTime");
		assertTrue(biometricConfigurationPage.isListingTableDisplayed(),
				"Listing table should remain available after sort interaction");

		biometricConfigurationPage.filterByConfigurationName(existingConfigName);
		assertEquals(biometricConfigurationPage.getFirstRowConfigurationName(), existingConfigName,
				"Listing should show the configuration created by this suite");
	}

	@Test(priority = 2, description = "Filtering Biometric Configuration List",
			dependsOnMethods = "VerifyingBiometricConfigurationListingTable")
	public void FilteringBiometricConfigurationList() {
		dashboardPage = new DashboardPage(driver);
		biometricConfigurationPage = new BiometricConfigurationPage(driver);

		biometricConfigurationPage.openListFromDashboard(dashboardPage);

		assertTrue(biometricConfigurationPage.isFilterButtonDisplayed(),
				GlobalConstants.isBiometricConfigurationFilterButtonDisplayed);
		biometricConfigurationPage.clickOnFilterButton();
		assertTrue(biometricConfigurationPage.isFilterConfigNameDisplayed(),
				GlobalConstants.isBiometricConfigurationFilterPanelDisplayed);
		assertTrue(biometricConfigurationPage.isFilterProviderNameDisplayed(),
				GlobalConstants.isBiometricConfigurationFilterPanelDisplayed);
		assertTrue(biometricConfigurationPage.isFilterProviderVersionDisplayed(),
				GlobalConstants.isBiometricConfigurationFilterPanelDisplayed);
		assertTrue(biometricConfigurationPage.isFilterModalityDisplayed(),
				GlobalConstants.isBiometricConfigurationFilterPanelDisplayed);
		assertTrue(biometricConfigurationPage.isApplyFilterButtonDisplayed(),
				GlobalConstants.isBiometricConfigurationFilterPanelDisplayed);

		biometricConfigurationPage.enterConfigurationNameInFilter(existingConfigName);
		biometricConfigurationPage.clickOnApplyFilterButton();
		assertTrue(biometricConfigurationPage.isConfigurationNamePresentInList(existingConfigName),
				"Filter by configuration name should return matching config");

		assertTrue(biometricConfigurationPage.isFilterResetButtonDisplayed(),
				"Filter reset should be available after apply");
		biometricConfigurationPage.clickOnFilterResetButton();
		assertTrue(biometricConfigurationPage.isListingTableDisplayed(),
				"Listing table should be restored after filter reset");
	}

	@Test(priority = 3, description = "Viewing Biometric Configuration Details",
			dependsOnMethods = "VerifyingBiometricConfigurationListingTable")
	public void ViewingBiometricConfigurationDetails() {
		dashboardPage = new DashboardPage(driver);
		biometricConfigurationPage = new BiometricConfigurationPage(driver);

		biometricConfigurationPage.openListFromDashboard(dashboardPage);

		biometricConfigurationPage.clickOnFilterButton();
		biometricConfigurationPage.enterConfigurationNameInFilter(existingConfigName);
		biometricConfigurationPage.clickOnApplyFilterButton();
		assertTrue(biometricConfigurationPage.isConfigurationNamePresentInList(existingConfigName),
				"Configuration must be present before view");

		biometricConfigurationPage.clickOnFirstRowActionMenu();
		assertTrue(biometricConfigurationPage.isViewActionDisplayed(),
				GlobalConstants.isBiometricConfigurationViewActionDisplayed);
		assertTrue(biometricConfigurationPage.isDeleteActionDisplayed(),
				GlobalConstants.isBiometricConfigurationDeleteActionDisplayed);
		biometricConfigurationPage.clickOnViewAction();

		assertTrue(biometricConfigurationPage.isViewConfigurationDetailsPageDisplayed(),
				GlobalConstants.isBiometricConfigurationViewPageDisplayed);
		assertTrue(biometricConfigurationPage.isViewProviderNameDisplayed(),
				"View page should show provider name");
		assertTrue(biometricConfigurationPage.isViewProviderVersionDisplayed(),
				"View page should show provider version");
		assertTrue(biometricConfigurationPage.isViewModalityDisplayed(),
				"View page should show modality");
		biometricConfigurationPage.clickOnViewBackButton();
		assertTrue(biometricConfigurationPage.isBiometricConfigurationListPageDisplayed(),
				GlobalConstants.isBiometricConfigurationListPageDisplayed);
	}

	private void createListingFixture() {
		existingConfigName = "biolist" + data;
		biometricConfigurationPage.clickOnCreateBiometricConfigurationButton();
		biometricConfigurationPage.enterConfigurationName(existingConfigName);
		biometricConfigurationPage.enterProviderName(GlobalConstants.BIOMETRIC_CONFIGURATION_PROVIDER_NAME);
		biometricConfigurationPage.enterProviderVersion(GlobalConstants.BIOMETRIC_CONFIGURATION_PROVIDER_VERSION);
		biometricConfigurationPage.selectBiometricModality(GlobalConstants.BIOMETRIC_CONFIGURATION_MODALITY_FACE);
		biometricConfigurationPage.selectCredentialDataFormatRawData();
		biometricConfigurationPage.selectFirstAttributeNameIfNeeded();
		assertTrue(biometricConfigurationPage.isSubmitButtonEnabled(),
				"Listing fixture should be valid before submission");
		biometricConfigurationPage.clickOnSubmitButton();
		assertTrue(biometricConfigurationPage.isBiometricConfigurationCreatedSuccessfully(),
				GlobalConstants.isBiometricConfigurationCreatedSuccessfully);
		biometricConfigurationPage.clickOnSuccessGoBackButton();
		assertTrue(biometricConfigurationPage.isConfigurationNamePresentInList(existingConfigName),
				"Listing test fixture should appear in the configuration list");
	}
}
