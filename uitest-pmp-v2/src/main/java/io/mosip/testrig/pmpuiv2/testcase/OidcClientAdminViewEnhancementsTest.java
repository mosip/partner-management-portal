package io.mosip.testrig.pmpuiv2.testcase;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

import org.testng.annotations.Test;

import io.mosip.testrig.pmpuiv2.fw.util.PmpTestUtil;
import io.mosip.testrig.pmpuiv2.kernel.util.ConfigManager;
import io.mosip.testrig.pmpuiv2.pages.BasePage;
import io.mosip.testrig.pmpuiv2.pages.DashboardPage;
import io.mosip.testrig.pmpuiv2.pages.LoginPage;
import io.mosip.testrig.pmpuiv2.pages.OidcClientPage;
import io.mosip.testrig.pmpuiv2.utility.BaseClass;
import io.mosip.testrig.pmpuiv2.utility.GlobalConstants;

/**
 * Partner Admin View OIDC Client enhancements (MOSIP-43776).
 * Covers read-only view of mandatory + additional information, multilingual
 * client names, purpose tables, blank optional fields, edge cases, and back navigation.
 */
@Test(dependsOnGroups = { "PolicyCreationForAuthPartner" }, groups = { "OidcClientAdminViewEnhancementsTest" })
public class OidcClientAdminViewEnhancementsTest extends BaseClass {

	private static final String PURPOSE_TITLE_PREFIX = "Admin View Purpose Title ";
	private static final String PURPOSE_SUBTITLE_PREFIX = "Admin View Purpose Subtitle ";
	// Keep under eSignet clientNameLangMap length limit (invalid_client_name_length)
	private static final String LONG_NAME_SUFFIX = "LongVal";

	private DashboardPage dashboardPage;
	private LoginPage loginPage;
	private BasePage basePage;
	private static String enhancedOidcClientName;
	private static String blankOptionalOidcClientName;
	private static String longMultilingualOidcClientName;
	private static String englishMultilingualName;
	private static String frenchMultilingualName;
	private static String longEnglishMultilingualName;
	private static String longFrenchMultilingualName;
	private static String purposeTitleText;
	private static String purposeSubtitleText;

	@Test(priority = 1, description = "Create OIDC Clients with multilingual, blank optional, and long multilingual values for admin view")
	public void createOidcClientsForAdminView() {
		enhancedOidcClientName = GlobalConstants.DEFAULT_POLICY + "adminview" + BaseClass.data;
		blankOptionalOidcClientName = GlobalConstants.DEFAULT_POLICY + "adminblank" + BaseClass.data;
		longMultilingualOidcClientName = GlobalConstants.DEFAULT_POLICY + "adminlong" + BaseClass.data;
		englishMultilingualName = enhancedOidcClientName + " EN";
		frenchMultilingualName = enhancedOidcClientName + " FR";
		longEnglishMultilingualName = longMultilingualOidcClientName + " EN " + LONG_NAME_SUFFIX;
		longFrenchMultilingualName = longMultilingualOidcClientName + " FR " + LONG_NAME_SUFFIX;
		purposeTitleText = PURPOSE_TITLE_PREFIX + BaseClass.data;
		purposeSubtitleText = PURPOSE_SUBTITLE_PREFIX + BaseClass.data;

		OidcClientPage oidcClientPage = openCreateOidcClientForm();
		fillMandatoryFields(oidcClientPage, enhancedOidcClientName);
		addMultilingualClientNames(oidcClientPage, englishMultilingualName, frenchMultilingualName);
		oidcClientPage.clickOnAdditionalInformationSectionHeader();
		oidcClientPage.clickOnPurposeTypeDropdown();
		oidcClientPage.clickOnLoginPurposeOption();
		oidcClientPage.clickOnAddPurposeTitleLanguageButton();
		oidcClientPage.enterPurposeTitleText(purposeTitleText);
		oidcClientPage.clickOnAddPurposeSubtitleLanguageButton();
		oidcClientPage.enterPurposeSubtitleText(purposeSubtitleText);
		submitAndConfirmOnPartnerList(oidcClientPage, enhancedOidcClientName);

		oidcClientPage = openCreateOidcClientForm();
		fillMandatoryFields(oidcClientPage, blankOptionalOidcClientName);
		submitAndConfirmOnPartnerList(oidcClientPage, blankOptionalOidcClientName);

		oidcClientPage = openCreateOidcClientForm();
		fillMandatoryFields(oidcClientPage, longMultilingualOidcClientName);
		addMultilingualClientNames(oidcClientPage, longEnglishMultilingualName, longFrenchMultilingualName);
		submitAndConfirmOnPartnerList(oidcClientPage, longMultilingualOidcClientName);
	}

	@Test(priority = 2, description = "Partner Admin opens View OIDC Client and sees Primary Information above Additional Information", dependsOnMethods = "createOidcClientsForAdminView")
	public void adminOpensViewOidcClientPage() {
		OidcClientPage oidcClientPage = openAdminOidcClientView(enhancedOidcClientName);

		assertTrue(oidcClientPage.isViewOidcClientDetailsPageTitleDisplayed(),
				GlobalConstants.isAdminOidcViewPageOpened);
		assertTrue(oidcClientPage.isPrimaryInformationSectionDisplayed(),
				GlobalConstants.isPrimaryInformationSectionDisplayed);
		assertTrue(oidcClientPage.isAdditionalInformationSectionDisplayed(),
				GlobalConstants.isAdditionalInformationSectionDisplayed);
		assertTrue(oidcClientPage.isPrimaryInformationSectionAboveAdditionalInformation(),
				GlobalConstants.isAdminOidcSectionOrderCorrect);
		assertTrue(oidcClientPage.getAdminOidcClientPrimaryNameText().contains(enhancedOidcClientName),
				GlobalConstants.isAdminOidcPrimaryNamePopulated);
	}

	@Test(priority = 3, description = "Partner Admin view shows all mandatory fields including Organisation and matching values", dependsOnMethods = "adminOpensViewOidcClientPage")
	public void adminViewMandatoryInformationDisplay() {
		OidcClientPage oidcClientPage = openAdminOidcClientView(enhancedOidcClientName);

		assertTrue(oidcClientPage.isOidcClientDetailsPartnerIdLabelDisplayed(),
				GlobalConstants.isAdminOidcMandatoryFieldsDisplayed);
		assertTrue(oidcClientPage.isOidcClientDetailsPartnerIdContextDisplayed(),
				GlobalConstants.isAdminOidcMandatoryFieldsDisplayed);
		assertTrue(oidcClientPage.isOidcClientDetailsPartnerTypeLabelDisplayed(),
				GlobalConstants.isAdminOidcMandatoryFieldsDisplayed);
		assertTrue(oidcClientPage.isOidcClientDetailsPartnerTypeContextDisplayed(),
				GlobalConstants.isAdminOidcMandatoryFieldsDisplayed);
		assertTrue(oidcClientPage.isOidcClientDetailsOrgNameLabelDisplayed(),
				GlobalConstants.isAdminOidcOrganisationDisplayed);
		assertTrue(oidcClientPage.isOidcClientDetailsOrgNameContextDisplayed(),
				GlobalConstants.isAdminOidcOrganisationDisplayed);
		assertTrue(oidcClientPage.isOidcClientDetailsPolicyGroupLabelDisplayed(),
				GlobalConstants.isAdminOidcMandatoryFieldsDisplayed);
		assertTrue(oidcClientPage.isOidcClientDetailsPolicyGroupNameContextDisplayed(),
				GlobalConstants.isAdminOidcMandatoryFieldsDisplayed);
		assertTrue(oidcClientPage.isOidcClientDetailsPolicyNameLabelDisplayed(),
				GlobalConstants.isAdminOidcMandatoryFieldsDisplayed);
		assertTrue(oidcClientPage.isOidcClientDetailsPolicyNameContextDisplayed(),
				GlobalConstants.isAdminOidcMandatoryFieldsDisplayed);
		assertTrue(oidcClientPage.isOidcClientDetailsPublicKeyLabelDisplayed(),
				GlobalConstants.isAdminOidcMandatoryFieldsDisplayed);
		assertTrue(oidcClientPage.isOidcClientDetailsPublicKeyContextDisplayed(),
				GlobalConstants.isAdminOidcMandatoryFieldsDisplayed);
		assertTrue(oidcClientPage.isOidcClientDetailsLogoUriLabelDisplayed(),
				GlobalConstants.isAdminOidcMandatoryFieldsDisplayed);
		assertTrue(oidcClientPage.isOidcClientDetailsLogoUriContextDisplayed(),
				GlobalConstants.isAdminOidcMandatoryFieldsDisplayed);
		assertTrue(oidcClientPage.isOidcClientDetailsRedirectUrisLabelDisplayed(),
				GlobalConstants.isAdminOidcMandatoryFieldsDisplayed);
		assertTrue(oidcClientPage.isOidcClientDetailsRedirectUrisContextDisplayed(),
				GlobalConstants.isAdminOidcMandatoryFieldsDisplayed);
		assertTrue(oidcClientPage.isOidcClientDetailsGrantTypesLabelDisplayed(),
				GlobalConstants.isAdminOidcMandatoryFieldsDisplayed);
		assertTrue(oidcClientPage.isOidcClientDetailsGrantTypesContextDisplayed(),
				GlobalConstants.isAdminOidcMandatoryFieldsDisplayed);
		assertTrue(oidcClientPage.isClientNameMultilangLabelDisplayed(),
				GlobalConstants.isAdminOidcMandatoryFieldsDisplayed);

		assertEquals(oidcClientPage.getOidcClientDetailsPartnerIdText(), GlobalConstants.AUTH_PARTNER_ID,
				GlobalConstants.isAdminOidcMandatoryFieldValuesMatchCreation);
		assertTrue(oidcClientPage.getOidcClientDetailsOrgNameText().contains(GlobalConstants.ORGANISATION_NAME),
				GlobalConstants.isAdminOidcMandatoryFieldValuesMatchCreation);
		assertTrue(oidcClientPage.getOidcClientDetailsPolicyNameText().contains(GlobalConstants.DEFAULT_POLICY),
				GlobalConstants.isAdminOidcMandatoryFieldValuesMatchCreation);
		assertTrue(oidcClientPage.isMandatoryFieldRenderedAsPlainText("oidc_client_details_partner_id_context"),
				GlobalConstants.isAdminOidcMandatoryFieldsPlainText);
		assertTrue(oidcClientPage.isMandatoryFieldRenderedAsPlainText("oidc_client_details_org_name_context"),
				GlobalConstants.isAdminOidcMandatoryFieldsPlainText);
		assertTrue(oidcClientPage.isMandatoryFieldRenderedAsPlainText("oidc_client_details_policy_name_context"),
				GlobalConstants.isAdminOidcMandatoryFieldsPlainText);
	}

	@Test(priority = 4, description = "Partner Admin view shows Additional Information and both multilingual language entries", dependsOnMethods = "adminViewMandatoryInformationDisplay")
	public void adminViewAdditionalInformationAndTables() {
		OidcClientPage oidcClientPage = openAdminOidcClientView(enhancedOidcClientName);
		oidcClientPage.clickOnAdditionalInformationSectionHeader();

		assertTrue(oidcClientPage.isForgotPasswordBannerViewLabelDisplayed(),
				GlobalConstants.isAdminOidcAdditionalFieldsDisplayed);
		assertTrue(oidcClientPage.isSignUpBannerViewLabelDisplayed(),
				GlobalConstants.isAdminOidcAdditionalFieldsDisplayed);
		assertTrue(oidcClientPage.isConsentExpiryViewLabelDisplayed(),
				GlobalConstants.isAdminOidcAdditionalFieldsDisplayed);
		assertTrue(oidcClientPage.isUserInfoResponseTypeViewLabelDisplayed(),
				GlobalConstants.isAdminOidcAdditionalFieldsDisplayed);
		assertTrue(oidcClientPage.isPurposeTypeViewLabelDisplayed(),
				GlobalConstants.isAdminOidcAdditionalFieldsDisplayed);
		assertTrue(oidcClientPage.isPurposeTitleViewLabelDisplayed(),
				GlobalConstants.isAdminOidcAdditionalFieldsDisplayed);
		assertTrue(oidcClientPage.isPurposeSubtitleViewLabelDisplayed(),
				GlobalConstants.isAdminOidcAdditionalFieldsDisplayed);

		assertTrue(oidcClientPage.isClientNameMultilangTableDisplayed(),
				GlobalConstants.isAdminOidcMultilingualNamesDisplayed);
		assertTrue(oidcClientPage.isClientNameMultilangTableShowingLanguageAndValue(
				GlobalConstants.ENGLISH_LANGUAGE_LABEL, englishMultilingualName),
				GlobalConstants.isAdminOidcMultilingualLanguageLabelsDisplayed);
		assertTrue(oidcClientPage.isClientNameMultilangTableShowingLanguageAndValue(
				GlobalConstants.FRENCH_LANGUAGE_LABEL, frenchMultilingualName),
				GlobalConstants.isAdminOidcMultilingualLanguageLabelsDisplayed);
		assertTrue(oidcClientPage.isPurposeTitleTableDisplayed(), GlobalConstants.isAdminOidcPurposeTablesDisplayed);
		assertTrue(oidcClientPage.isPurposeTitleTableContaining(purposeTitleText),
				GlobalConstants.isAdminOidcViewDataConsistent);
		assertTrue(oidcClientPage.isPurposeSubtitleTableDisplayed(),
				GlobalConstants.isAdminOidcPurposeTablesDisplayed);
		assertTrue(oidcClientPage.isPurposeSubtitleTableContaining(purposeSubtitleText),
				GlobalConstants.isAdminOidcViewDataConsistent);
	}

	@Test(priority = 5, description = "Partner Admin view is read-only with only Back navigation", dependsOnMethods = "adminViewAdditionalInformationAndTables")
	public void adminViewIsReadOnlyAndBackNavigates() {
		OidcClientPage oidcClientPage = openAdminOidcClientView(enhancedOidcClientName);

		assertTrue(oidcClientPage.isViewOidcPageReadOnly(), GlobalConstants.isAdminOidcViewReadOnly);
		assertFalse(oidcClientPage.isViewOidcEditActionDisplayedQuick(), GlobalConstants.isAdminOidcViewReadOnly);
		assertTrue(oidcClientPage.isOidcClientDetailsBackButtonDisplayed(),
				GlobalConstants.isOidcClientDetailsBackButtonDisplayed);

		oidcClientPage.clickOidcClientDetailsBackButton();
		assertTrue(oidcClientPage.isOidcClientTabDisplayed(), GlobalConstants.isAdminOidcViewBackNavigatesToList);
		assertTrue(oidcClientPage.isSubTitleOfTabularViewDisplayed(),
				GlobalConstants.isAdminOidcViewBackNavigatesToList);
	}

	@Test(priority = 6, description = "Partner Admin view shows blank optional and missing purpose fields gracefully", dependsOnMethods = "adminViewIsReadOnlyAndBackNavigates")
	public void adminViewBlankOptionalFields() {
		OidcClientPage oidcClientPage = openAdminOidcClientView(blankOptionalOidcClientName);

		assertTrue(oidcClientPage.getAdminOidcClientPrimaryNameText().contains(blankOptionalOidcClientName),
				GlobalConstants.isAdminOidcPrimaryNamePopulated);
		assertFalse(oidcClientPage.isClientNameMultilangTableDisplayedQuick(),
				GlobalConstants.isAdminOidcBlankOptionalFieldsGraceful);
		assertTrue(
				oidcClientPage
						.isBlankOptionalValueDisplayedFor(GlobalConstants.OIDC_CLIENT_NAME_MULTILANG_VIEW_LABEL),
				GlobalConstants.isAdminOidcBlankOptionalFieldsGraceful);

		oidcClientPage.clickOnAdditionalInformationSectionHeader();
		assertFalse(oidcClientPage.isPurposeTitleTableDisplayedQuick(),
				GlobalConstants.isAdminOidcMissingPurposeDisplayedAsBlank);
		assertFalse(oidcClientPage.isPurposeSubtitleTableDisplayedQuick(),
				GlobalConstants.isAdminOidcMissingPurposeDisplayedAsBlank);
		assertTrue(oidcClientPage.isBlankOptionalValueDisplayedFor(GlobalConstants.PURPOSE_TITLE_VIEW_LABEL),
				GlobalConstants.isAdminOidcMissingPurposeDisplayedAsBlank);
		assertTrue(oidcClientPage.isBlankOptionalValueDisplayedFor(GlobalConstants.PURPOSE_SUBTITLE_VIEW_LABEL),
				GlobalConstants.isAdminOidcMissingPurposeDisplayedAsBlank);
		assertFalse(oidcClientPage.isAdminOidcViewErrorMessageDisplayedQuick(),
				GlobalConstants.isAdminOidcBlankOptionalFieldsGraceful);

		oidcClientPage.clickOidcClientDetailsBackButton();
		assertTrue(oidcClientPage.isOidcClientTabDisplayed(), GlobalConstants.isAdminOidcViewBackNavigatesToList);
		assertTrue(oidcClientPage.isSubTitleOfTabularViewDisplayed(),
				GlobalConstants.isAdminOidcViewBackNavigatesToList);
	}

	@Test(priority = 7, description = "Partner Admin cannot open View for an invalid or unavailable OIDC client", dependsOnMethods = "adminViewBlankOptionalFields")
	public void adminViewInvalidAndUnavailableOidcClient() {
		loginAsPartnerAdmin();
		assertTrue(dashboardPage.isAdminAuthenticationServicesDisplayed(),
				GlobalConstants.isAuthenticationServicesDisplayed);
		OidcClientPage oidcClientPage = dashboardPage.clickOnAdminAuthenticationServices();
		assertTrue(oidcClientPage.isOidcClientTabDisplayed(), GlobalConstants.isOidcClientTabDisplayed);

		oidcClientPage.clickOnFilterButton();
		oidcClientPage.enterPartnerIdInFilter(GlobalConstants.AUTH_PARTNER_ID);
		oidcClientPage.enterValidOidcClientNameInFilter(GlobalConstants.RANDOM_DATA);
		oidcClientPage.clickOnApplyFilterButton();
		assertTrue(oidcClientPage.isNoResultFoundDisplayed(), GlobalConstants.isAdminOidcInvalidClientUnavailable);

		if (oidcClientPage.isfilterResetButtonEnabledQuick()) {
			oidcClientPage.clickOnFilterResetButton();
		}
		oidcClientPage.clickOnFilterButton();
		oidcClientPage.enterPartnerIdInFilter(GlobalConstants.DEVICE_PARTNER_ID);
		oidcClientPage.clickOnApplyFilterButton();
		assertTrue(oidcClientPage.isNoResultFoundDisplayed(),
				GlobalConstants.isAdminOidcDevicePartnerHasNoOidcClients);
	}

	@Test(priority = 8, description = "Partner Admin view keeps details after browser refresh", dependsOnMethods = "adminViewInvalidAndUnavailableOidcClient")
	public void adminViewSurvivesBrowserRefresh() {
		basePage = new BasePage(driver);
		OidcClientPage oidcClientPage = openAdminOidcClientView(enhancedOidcClientName);

		assertTrue(oidcClientPage.getAdminOidcClientPrimaryNameText().contains(enhancedOidcClientName),
				GlobalConstants.isAdminOidcPrimaryNamePopulated);
		basePage.refreshThePage();
		assertTrue(oidcClientPage.isViewOidcClientDetailsPageTitleDisplayed(),
				GlobalConstants.isAdminOidcViewSurvivesRefresh);
		assertTrue(oidcClientPage.getAdminOidcClientPrimaryNameText().contains(enhancedOidcClientName),
				GlobalConstants.isAdminOidcViewSurvivesRefresh);
		assertTrue(oidcClientPage.isViewOidcPageReadOnly(), GlobalConstants.isAdminOidcViewReadOnly);
	}

	@Test(priority = 9, description = "Partner Admin view displays long multilingual client names without errors", dependsOnMethods = "adminViewSurvivesBrowserRefresh")
	public void adminViewLongMultilingualValues() {
		OidcClientPage oidcClientPage = openAdminOidcClientView(longMultilingualOidcClientName);

		assertTrue(oidcClientPage.getAdminOidcClientPrimaryNameText().contains(longMultilingualOidcClientName),
				GlobalConstants.isAdminOidcPrimaryNamePopulated);
		assertTrue(oidcClientPage.isClientNameMultilangTableDisplayed(),
				GlobalConstants.isAdminOidcLongMultilingualValuesDisplayed);
		assertTrue(oidcClientPage.isClientNameMultilangTableShowingLanguageAndValue(
				GlobalConstants.ENGLISH_LANGUAGE_LABEL, longEnglishMultilingualName),
				GlobalConstants.isAdminOidcLongMultilingualValuesDisplayed);
		assertTrue(oidcClientPage.isClientNameMultilangTableShowingLanguageAndValue(
				GlobalConstants.FRENCH_LANGUAGE_LABEL, longFrenchMultilingualName),
				GlobalConstants.isAdminOidcLongMultilingualValuesDisplayed);
		assertFalse(oidcClientPage.isAdminOidcViewErrorMessageDisplayedQuick(),
				GlobalConstants.isAdminOidcLongMultilingualValuesDisplayed);
		assertTrue(oidcClientPage.isViewOidcPageReadOnly(), GlobalConstants.isAdminOidcViewReadOnly);
	}

	@Test(priority = 10, description = "Partner Admin sees unexpected-error handling when OIDC view details are unavailable", dependsOnMethods = "adminViewLongMultilingualValues")
	public void adminViewUnexpectedDetailsHandled() {
		OidcClientPage oidcClientPage = openAdminOidcClientView(enhancedOidcClientName);
		((org.openqa.selenium.JavascriptExecutor) driver)
				.executeScript("window.sessionStorage.removeItem('selectedOidcClientAttributes');");
		basePage = new BasePage(driver);
		basePage.refreshThePage();

		assertTrue(oidcClientPage.isAdminOidcUnexpectedErrorDisplayed(),
				GlobalConstants.isAdminOidcUnexpectedDetailsHandled);
		oidcClientPage.clickOnAdminOidcUnexpectedErrorGoBackButton();
		assertTrue(oidcClientPage.isOidcClientTabDisplayed(), GlobalConstants.isAdminOidcViewBackNavigatesToList);
	}

	private void fillMandatoryFields(OidcClientPage oidcClientPage, String oidcClientName) {
		oidcClientPage.selectPartnerIdDropdown();
		oidcClientPage.selectPolicyNameDropdown(GlobalConstants.DEFAULT_POLICY);
		oidcClientPage.enterNameOidcTextBox(oidcClientName);
		oidcClientPage.enterPublicKeyTextBox(PmpTestUtil.generateJWKPublicKey());
		oidcClientPage.enterLogoUrTextBox(ConfigManager.getLogouri());
		oidcClientPage.enterRedirectUriTextBox(ConfigManager.getRedirectUri());
	}

	private void addMultilingualClientNames(OidcClientPage oidcClientPage, String englishName, String frenchName) {
		oidcClientPage.clickOnAddClientNameLanguageButton();
		oidcClientPage.enterClientNameForLanguageRow1(englishName);
		oidcClientPage.clickOnAddClientNameLanguageButton();
		oidcClientPage.clickOnClientNameLanguageDropdownRow2();
		oidcClientPage.selectFrenchForClientNameLanguageRow2();
		oidcClientPage.enterClientNameForLanguageRow2(frenchName);
	}

	private void submitAndConfirmOnPartnerList(OidcClientPage oidcClientPage, String oidcClientName) {
		assertTrue(oidcClientPage.isSubmitButtonEnabled(), GlobalConstants.isSubmitButtonEnabledAfterFillingForm);
		oidcClientPage.clickOnSubmitButton();
		assertTrue(oidcClientPage.isOidcSubmittedSuccessfullyDisplayed(),
				GlobalConstants.isOidcSubmittedSuccessfullyDisplayed);
		oidcClientPage.clickConfirmationGoBackButton();
		filterPartnerListByClientName(oidcClientPage, oidcClientName);
		assertTrue(oidcClientPage.getFirstOidcClientRowName().contains(oidcClientName),
				GlobalConstants.isNewOidcClientNameAtTopOfList);
	}

	private OidcClientPage openCreateOidcClientForm() {
		loginAsAuthPartner();
		OidcClientPage oidcClientPage = dashboardPage.clickOnAuthenticationServicesTitle();
		assertTrue(oidcClientPage.isOidcClientTabDisplayed(), GlobalConstants.isOidcClientTabDisplayed);
		oidcClientPage.clickOnCreateOidcClientButton();
		return oidcClientPage;
	}

	private OidcClientPage openAdminOidcClientView(String oidcClientName) {
		loginAsPartnerAdmin();
		assertTrue(dashboardPage.isAdminAuthenticationServicesDisplayed(),
				GlobalConstants.isAuthenticationServicesDisplayed);
		OidcClientPage oidcClientPage = dashboardPage.clickOnAdminAuthenticationServices();
		assertTrue(oidcClientPage.isOidcClientTabDisplayed(), GlobalConstants.isOidcClientTabDisplayed);

		oidcClientPage.clickOnFilterButton();
		oidcClientPage.enterPartnerIdInFilter(GlobalConstants.AUTH_PARTNER_ID);
		oidcClientPage.enterValidOidcClientNameInFilter(oidcClientName);
		oidcClientPage.clickOnApplyFilterButton();
		assertTrue(oidcClientPage.waitForFirstAdminOidcClientRowName(oidcClientName),
				GlobalConstants.isOidcClientListFilteredByClientName);

		oidcClientPage.clickOnActionButton();
		assertTrue(oidcClientPage.isViewButtonEnabled(), GlobalConstants.isViewButtonEnabled);
		oidcClientPage.clickOnViewButton();
		assertTrue(oidcClientPage.isViewOidcClientDetailsPageTitleDisplayed(),
				GlobalConstants.isAdminOidcViewPageOpened);
		return oidcClientPage;
	}

	private void filterPartnerListByClientName(OidcClientPage oidcClientPage, String oidcClientName) {
		oidcClientPage.getFirstOidcClientRowName();
		oidcClientPage.clickOnFilterButton();
		oidcClientPage.selectOidcClientNameInFilter(oidcClientName);
		assertTrue(oidcClientPage.waitForFirstOidcClientRowName(oidcClientName),
				GlobalConstants.isOidcClientListFilteredByClientName);
	}

	private void loginAsAuthPartner() {
		dashboardPage = new DashboardPage(driver);
		dashboardPage.clickOnProfileDropdown();
		loginPage = dashboardPage.clickOnLogoutButton();
		loginPage.enterUserName(GlobalConstants.AUTH_PARTNER_ID);
		loginPage.enterPassword(GlobalConstants.PARTNER_PASSWORD);
		loginPage.clickOnLoginButton();
	}

	private void loginAsPartnerAdmin() {
		dashboardPage = new DashboardPage(driver);
		dashboardPage.clickOnProfileDropdown();
		loginPage = dashboardPage.clickOnLogoutButton();
		loginPage.enterUserName(userid);
		loginPage.enterPassword(password);
		loginPage.clickOnLoginButton();
	}

}
