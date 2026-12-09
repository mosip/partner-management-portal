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
 * Partner View OIDC Client enhancements (MOSIP-43699).
 * Covers read-only view of mandatory and additional information, multilingual
 * client names, purpose tables, blank optional fields, and back navigation.
 */
@Test(dependsOnGroups = { "PolicyCreationForAuthPartner" }, groups = { "OidcClientPartnerViewEnhancementsTest" })
public class OidcClientPartnerViewEnhancementsTest extends BaseClass {

	private static final String PURPOSE_TITLE_PREFIX = "Partner View Purpose Title ";
	private static final String PURPOSE_SUBTITLE_PREFIX = "Partner View Purpose Subtitle ";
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

	@Test(priority = 1, description = "Create OIDC Clients with multilingual, blank optional, and long multilingual values for partner view")
	public void createOidcClientsForPartnerView() {
		enhancedOidcClientName = GlobalConstants.DEFAULT_POLICY + "partnerview" + BaseClass.data;
		blankOptionalOidcClientName = GlobalConstants.DEFAULT_POLICY + "partnerblank" + BaseClass.data;
		longMultilingualOidcClientName = GlobalConstants.DEFAULT_POLICY + "partnerlong" + BaseClass.data;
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

	@Test(priority = 2, description = "Auth Partner opens View OIDC Client and sees Primary Information above Additional Information", dependsOnMethods = "createOidcClientsForPartnerView")
	public void partnerOpensViewOidcClientPage() {
		OidcClientPage oidcClientPage = openPartnerOidcClientView(enhancedOidcClientName);

		assertTrue(oidcClientPage.isViewOidcClientDetailsPageTitleDisplayed(),
				GlobalConstants.isPartnerOidcViewPageOpened);
		assertTrue(oidcClientPage.isPrimaryInformationSectionDisplayed(),
				GlobalConstants.isPrimaryInformationSectionDisplayed);
		assertTrue(oidcClientPage.isAdditionalInformationSectionDisplayed(),
				GlobalConstants.isAdditionalInformationSectionDisplayed);
		assertTrue(oidcClientPage.isPrimaryInformationSectionAboveAdditionalInformation(),
				GlobalConstants.isPartnerOidcSectionOrderCorrect);
		assertTrue(oidcClientPage.getPartnerOidcClientPrimaryNameText().contains(enhancedOidcClientName),
				GlobalConstants.isPartnerOidcPrimaryNamePopulated);
	}

	@Test(priority = 3, description = "Auth Partner view shows all mandatory fields and matching values", dependsOnMethods = "partnerOpensViewOidcClientPage")
	public void partnerViewMandatoryInformationDisplay() {
		OidcClientPage oidcClientPage = openPartnerOidcClientView(enhancedOidcClientName);

		assertTrue(oidcClientPage.isOidcClientDetailsPartnerIdLabelDisplayed(),
				GlobalConstants.isPartnerOidcMandatoryFieldsDisplayed);
		assertTrue(oidcClientPage.isOidcClientDetailsPartnerIdContextDisplayed(),
				GlobalConstants.isPartnerOidcMandatoryFieldsDisplayed);
		assertTrue(oidcClientPage.isOidcClientDetailsPartnerTypeLabelDisplayed(),
				GlobalConstants.isPartnerOidcMandatoryFieldsDisplayed);
		assertTrue(oidcClientPage.isOidcClientDetailsPartnerTypeContextDisplayed(),
				GlobalConstants.isPartnerOidcMandatoryFieldsDisplayed);
		assertTrue(oidcClientPage.isOidcClientDetailsPolicyGroupLabelDisplayed(),
				GlobalConstants.isPartnerOidcMandatoryFieldsDisplayed);
		assertTrue(oidcClientPage.isOidcClientDetailsPolicyGroupNameContextDisplayed(),
				GlobalConstants.isPartnerOidcMandatoryFieldsDisplayed);
		assertTrue(oidcClientPage.isOidcClientDetailsPolicyNameLabelDisplayed(),
				GlobalConstants.isPartnerOidcMandatoryFieldsDisplayed);
		assertTrue(oidcClientPage.isOidcClientDetailsPolicyNameContextDisplayed(),
				GlobalConstants.isPartnerOidcMandatoryFieldsDisplayed);
		assertTrue(oidcClientPage.isOidcClientDetailsPublicKeyLabelDisplayed(),
				GlobalConstants.isPartnerOidcMandatoryFieldsDisplayed);
		assertTrue(oidcClientPage.isOidcClientDetailsPublicKeyContextDisplayed(),
				GlobalConstants.isPartnerOidcMandatoryFieldsDisplayed);
		assertTrue(oidcClientPage.isOidcClientDetailsLogoUriLabelDisplayed(),
				GlobalConstants.isPartnerOidcMandatoryFieldsDisplayed);
		assertTrue(oidcClientPage.isOidcClientDetailsLogoUriContextDisplayed(),
				GlobalConstants.isPartnerOidcMandatoryFieldsDisplayed);
		assertTrue(oidcClientPage.isOidcClientDetailsRedirectUrisLabelDisplayed(),
				GlobalConstants.isPartnerOidcMandatoryFieldsDisplayed);
		assertTrue(oidcClientPage.isOidcClientDetailsRedirectUrisContextDisplayed(),
				GlobalConstants.isPartnerOidcMandatoryFieldsDisplayed);
		assertTrue(oidcClientPage.isOidcClientDetailsGrantTypesLabelDisplayed(),
				GlobalConstants.isPartnerOidcMandatoryFieldsDisplayed);
		assertTrue(oidcClientPage.isOidcClientDetailsGrantTypesContextDisplayed(),
				GlobalConstants.isPartnerOidcMandatoryFieldsDisplayed);
		assertTrue(oidcClientPage.isClientNameMultilangLabelDisplayed(),
				GlobalConstants.isPartnerOidcMandatoryFieldsDisplayed);

		assertEquals(oidcClientPage.getOidcClientDetailsPartnerIdText(), GlobalConstants.AUTH_PARTNER_ID,
				GlobalConstants.isPartnerOidcMandatoryFieldValuesMatchCreation);
		assertTrue(oidcClientPage.getOidcClientDetailsPolicyNameText().contains(GlobalConstants.DEFAULT_POLICY),
				GlobalConstants.isPartnerOidcMandatoryFieldValuesMatchCreation);
		assertTrue(oidcClientPage.isMandatoryFieldRenderedAsPlainText("oidc_client_details_partner_id_context"),
				GlobalConstants.isPartnerOidcMandatoryFieldsPlainText);
		assertTrue(oidcClientPage.isMandatoryFieldRenderedAsPlainText("oidc_client_details_policy_name_context"),
				GlobalConstants.isPartnerOidcMandatoryFieldsPlainText);
	}

	@Test(priority = 4, description = "Auth Partner view shows Additional Information and both multilingual language entries", dependsOnMethods = "partnerViewMandatoryInformationDisplay")
	public void partnerViewAdditionalInformationAndTables() {
		OidcClientPage oidcClientPage = openPartnerOidcClientView(enhancedOidcClientName);
		oidcClientPage.clickOnAdditionalInformationSectionHeader();

		assertTrue(oidcClientPage.isForgotPasswordBannerViewLabelDisplayed(),
				GlobalConstants.isPartnerOidcAdditionalFieldsDisplayed);
		assertTrue(oidcClientPage.isSignUpBannerViewLabelDisplayed(),
				GlobalConstants.isPartnerOidcAdditionalFieldsDisplayed);
		assertTrue(oidcClientPage.isConsentExpiryViewLabelDisplayed(),
				GlobalConstants.isPartnerOidcAdditionalFieldsDisplayed);
		assertTrue(oidcClientPage.isUserInfoResponseTypeViewLabelDisplayed(),
				GlobalConstants.isPartnerOidcAdditionalFieldsDisplayed);
		assertTrue(oidcClientPage.isPurposeTypeViewLabelDisplayed(),
				GlobalConstants.isPartnerOidcAdditionalFieldsDisplayed);
		assertTrue(oidcClientPage.isPurposeTitleViewLabelDisplayed(),
				GlobalConstants.isPartnerOidcAdditionalFieldsDisplayed);
		assertTrue(oidcClientPage.isPurposeSubtitleViewLabelDisplayed(),
				GlobalConstants.isPartnerOidcAdditionalFieldsDisplayed);

		assertTrue(oidcClientPage.isClientNameMultilangTableDisplayed(),
				GlobalConstants.isPartnerOidcMultilingualNamesDisplayed);
		assertTrue(oidcClientPage.isClientNameMultilangTableShowingLanguageAndValue(
				GlobalConstants.ENGLISH_LANGUAGE_LABEL, englishMultilingualName),
				GlobalConstants.isPartnerOidcMultilingualLanguageLabelsDisplayed);
		assertTrue(oidcClientPage.isClientNameMultilangTableShowingLanguageAndValue(
				GlobalConstants.FRENCH_LANGUAGE_LABEL, frenchMultilingualName),
				GlobalConstants.isPartnerOidcMultilingualLanguageLabelsDisplayed);
		assertTrue(oidcClientPage.getClientNameMultilangTableText().contains(englishMultilingualName),
				GlobalConstants.isPartnerOidcViewDataConsistent);
		assertTrue(oidcClientPage.getClientNameMultilangTableText().contains(frenchMultilingualName),
				GlobalConstants.isPartnerOidcViewDataConsistent);
		assertTrue(oidcClientPage.isPurposeTitleTableDisplayed(), GlobalConstants.isPartnerOidcPurposeTablesDisplayed);
		assertTrue(oidcClientPage.isPurposeTitleTableContaining(purposeTitleText),
				GlobalConstants.isPartnerOidcViewDataConsistent);
		assertTrue(oidcClientPage.isPurposeSubtitleTableDisplayed(),
				GlobalConstants.isPartnerOidcPurposeTablesDisplayed);
		assertTrue(oidcClientPage.isPurposeSubtitleTableContaining(purposeSubtitleText),
				GlobalConstants.isPartnerOidcViewDataConsistent);
	}

	@Test(priority = 5, description = "Auth Partner view is read-only with only Back navigation", dependsOnMethods = "partnerViewAdditionalInformationAndTables")
	public void partnerViewIsReadOnlyAndBackNavigates() {
		OidcClientPage oidcClientPage = openPartnerOidcClientView(enhancedOidcClientName);

		assertTrue(oidcClientPage.isViewOidcPageReadOnly(), GlobalConstants.isPartnerOidcViewReadOnly);
		assertFalse(oidcClientPage.isViewOidcEditActionDisplayedQuick(), GlobalConstants.isPartnerOidcViewReadOnly);
		assertFalse(oidcClientPage.isViewOidcCreateFormControlsDisplayedQuick(),
				GlobalConstants.isPartnerOidcViewReadOnly);
		assertTrue(oidcClientPage.isOidcClientDetailsBackButtonDisplayed(),
				GlobalConstants.isOidcClientDetailsBackButtonDisplayed);

		oidcClientPage.clickOidcClientDetailsBackButton();
		assertTrue(oidcClientPage.isOidcClientTabDisplayed(), GlobalConstants.isPartnerOidcViewBackNavigatesToList);
		assertTrue(oidcClientPage.isSubTitleOfTabularViewDisplayed(),
				GlobalConstants.isPartnerOidcViewBackNavigatesToList);
	}

	@Test(priority = 6, description = "Auth Partner view shows blank optional and missing purpose fields gracefully", dependsOnMethods = "partnerViewIsReadOnlyAndBackNavigates")
	public void partnerViewBlankOptionalFields() {
		OidcClientPage oidcClientPage = openPartnerOidcClientView(blankOptionalOidcClientName);

		assertTrue(oidcClientPage.getPartnerOidcClientPrimaryNameText().contains(blankOptionalOidcClientName),
				GlobalConstants.isPartnerOidcPrimaryNamePopulated);
		assertFalse(oidcClientPage.isClientNameMultilangTableDisplayedQuick(),
				GlobalConstants.isPartnerOidcBlankOptionalFieldsGraceful);
		assertTrue(
				oidcClientPage
						.isBlankOptionalValueDisplayedFor(GlobalConstants.OIDC_CLIENT_NAME_MULTILANG_VIEW_LABEL),
				GlobalConstants.isPartnerOidcBlankOptionalFieldsGraceful);

		oidcClientPage.clickOnAdditionalInformationSectionHeader();
		assertFalse(oidcClientPage.isPurposeTitleTableDisplayedQuick(),
				GlobalConstants.isPartnerOidcMissingPurposeDisplayedAsBlank);
		assertFalse(oidcClientPage.isPurposeSubtitleTableDisplayedQuick(),
				GlobalConstants.isPartnerOidcMissingPurposeDisplayedAsBlank);
		assertTrue(oidcClientPage.isBlankOptionalValueDisplayedFor(GlobalConstants.PURPOSE_TITLE_VIEW_LABEL),
				GlobalConstants.isPartnerOidcMissingPurposeDisplayedAsBlank);
		assertTrue(oidcClientPage.isBlankOptionalValueDisplayedFor(GlobalConstants.PURPOSE_SUBTITLE_VIEW_LABEL),
				GlobalConstants.isPartnerOidcMissingPurposeDisplayedAsBlank);
		assertFalse(oidcClientPage.isPartnerOidcViewErrorMessageDisplayedQuick(),
				GlobalConstants.isPartnerOidcBlankOptionalFieldsGraceful);

		oidcClientPage.clickOidcClientDetailsBackButton();
		assertTrue(oidcClientPage.isOidcClientTabDisplayed(), GlobalConstants.isPartnerOidcViewBackNavigatesToList);
		assertTrue(oidcClientPage.isSubTitleOfTabularViewDisplayed(),
				GlobalConstants.isPartnerOidcViewBackNavigatesToList);
	}

	@Test(priority = 7, description = "Auth Partner view keeps details after browser refresh", dependsOnMethods = "partnerViewBlankOptionalFields")
	public void partnerViewSurvivesBrowserRefresh() {
		basePage = new BasePage(driver);
		OidcClientPage oidcClientPage = openPartnerOidcClientView(enhancedOidcClientName);

		assertTrue(oidcClientPage.getPartnerOidcClientPrimaryNameText().contains(enhancedOidcClientName),
				GlobalConstants.isPartnerOidcPrimaryNamePopulated);
		basePage.refreshThePage();
		assertTrue(oidcClientPage.isViewOidcClientDetailsPageTitleDisplayed(),
				GlobalConstants.isPartnerOidcViewSurvivesRefresh);
		assertTrue(oidcClientPage.getPartnerOidcClientPrimaryNameText().contains(enhancedOidcClientName),
				GlobalConstants.isPartnerOidcViewSurvivesRefresh);
		assertTrue(oidcClientPage.isViewOidcPageReadOnly(), GlobalConstants.isPartnerOidcViewReadOnly);
	}

	@Test(priority = 8, description = "Auth Partner view displays long multilingual client names without errors", dependsOnMethods = "partnerViewSurvivesBrowserRefresh")
	public void partnerViewLongMultilingualValues() {
		OidcClientPage oidcClientPage = openPartnerOidcClientView(longMultilingualOidcClientName);

		assertTrue(oidcClientPage.getPartnerOidcClientPrimaryNameText().contains(longMultilingualOidcClientName),
				GlobalConstants.isPartnerOidcPrimaryNamePopulated);
		assertTrue(oidcClientPage.isClientNameMultilangTableDisplayed(),
				GlobalConstants.isPartnerOidcLongMultilingualValuesDisplayed);
		assertTrue(oidcClientPage.isClientNameMultilangTableShowingLanguageAndValue(
				GlobalConstants.ENGLISH_LANGUAGE_LABEL, longEnglishMultilingualName),
				GlobalConstants.isPartnerOidcLongMultilingualValuesDisplayed);
		assertTrue(oidcClientPage.isClientNameMultilangTableShowingLanguageAndValue(
				GlobalConstants.FRENCH_LANGUAGE_LABEL, longFrenchMultilingualName),
				GlobalConstants.isPartnerOidcLongMultilingualValuesDisplayed);
		assertFalse(oidcClientPage.isPartnerOidcViewErrorMessageDisplayedQuick(),
				GlobalConstants.isPartnerOidcLongMultilingualValuesDisplayed);
		assertTrue(oidcClientPage.isViewOidcPageReadOnly(), GlobalConstants.isPartnerOidcViewReadOnly);
	}

	@Test(priority = 9, description = "Auth Partner sees unexpected-error handling when OIDC view details are unavailable", dependsOnMethods = "partnerViewLongMultilingualValues")
	public void partnerViewUnexpectedDetailsHandled() {
		OidcClientPage oidcClientPage = openPartnerOidcClientView(enhancedOidcClientName);
		((org.openqa.selenium.JavascriptExecutor) driver)
				.executeScript("window.sessionStorage.removeItem('selectedClientData');");
		basePage = new BasePage(driver);
		basePage.refreshThePage();

		assertTrue(oidcClientPage.isPartnerOidcUnexpectedErrorDisplayed(),
				GlobalConstants.isPartnerOidcUnexpectedDetailsHandled);
		assertTrue(oidcClientPage.isPartnerOidcUnexpectedErrorGoBackButtonDisplayed(),
				GlobalConstants.isPartnerOidcUnexpectedDetailsHandled);
		oidcClientPage.clickOnPartnerOidcUnexpectedErrorGoBackButton();
		assertTrue(oidcClientPage.isOidcClientTabDisplayed(), GlobalConstants.isPartnerOidcViewBackNavigatesToList);
	}

	@Test(priority = 10, description = "Non-auth partner cannot access Authentication Services or View OIDC Client", dependsOnMethods = "partnerViewUnexpectedDetailsHandled")
	public void nonAuthPartnerCannotAccessOidcView() {
		loginAsDevicePartner();
		assertFalse(dashboardPage.isAuthenticationServicesDisplayedQuick(),
				GlobalConstants.isPartnerOidcUnauthorizedAccessBlocked);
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

	private OidcClientPage openPartnerOidcClientView(String oidcClientName) {
		loginAsAuthPartner();
		OidcClientPage oidcClientPage = dashboardPage.clickOnAuthenticationServicesTitle();
		assertTrue(oidcClientPage.isOidcClientTabDisplayed(), GlobalConstants.isOidcClientTabDisplayed);

		filterPartnerListByClientName(oidcClientPage, oidcClientName);

		assertTrue(oidcClientPage.isOidcDetailsElipsisButtonDisplayed(),
				GlobalConstants.isOidcDetailsElipsisButtonDisplayed);
		oidcClientPage.clickOidcDetailsElipsisButton();
		assertTrue(oidcClientPage.isOidcDetailsViewButtonDisplayed(),
				GlobalConstants.isOidcDetailsViewButtonDisplayed);
		oidcClientPage.clickOnOidcDetailsViewButton();
		assertTrue(oidcClientPage.isViewOidcClientDetailsPageTitleDisplayed(),
				GlobalConstants.isPartnerOidcViewPageOpened);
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

	private void loginAsDevicePartner() {
		dashboardPage = new DashboardPage(driver);
		dashboardPage.clickOnProfileDropdown();
		loginPage = dashboardPage.clickOnLogoutButton();
		loginPage.enterUserName(GlobalConstants.DEVICE_PARTNER_ID);
		loginPage.enterPassword(GlobalConstants.PARTNER_PASSWORD);
		loginPage.clickOnLoginButton();
	}

}
