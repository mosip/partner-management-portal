package io.mosip.testrig.pmpuiv2.testcase;

import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

import org.testng.annotations.Test;

import io.mosip.testrig.pmpuiv2.fw.util.PmpTestUtil;
import io.mosip.testrig.pmpuiv2.kernel.util.ConfigManager;
import io.mosip.testrig.pmpuiv2.pages.DashboardPage;
import io.mosip.testrig.pmpuiv2.pages.LoginPage;
import io.mosip.testrig.pmpuiv2.pages.OidcClientPage;
import io.mosip.testrig.pmpuiv2.utility.BaseClass;
import io.mosip.testrig.pmpuiv2.utility.GlobalConstants;

/**
 * Partner Edit OIDC Client enhancements (MOSIP-43565).
 * Covers edit form layout/read-only fields, multilingual name, redirect URI,
 * purpose type change, consent expiry, toggles, invalid URI validation, and
 * blank optional additional-info submit.
 */
@Test(dependsOnGroups = { "PolicyCreationForAuthPartner" }, groups = { "OidcClientEditEnhancementsTest" })
public class OidcClientEditEnhancementsTest extends BaseClass {

	private static final String PURPOSE_TITLE_PREFIX = "Edit Purpose Title ";
	private static final String PURPOSE_SUBTITLE_PREFIX = "Edit Purpose Subtitle ";
	private static final String UPDATED_PURPOSE_TITLE_PREFIX = "Verify Purpose Title ";
	private static final String UPDATED_PURPOSE_SUBTITLE_PREFIX = "Verify Purpose Subtitle ";

	private DashboardPage dashboardPage;
	private LoginPage loginPage;

	private static String enhancedOidcClientName;
	private static String blankOptionalOidcClientName;
	private static String purposeTitleText;
	private static String purposeSubtitleText;
	private static String updatedClientName;
	private static String frenchMultilingualName;
	private static String updatedRedirectUri;

	@Test(priority = 1, description = "Create OIDC Clients with purpose details and blank optionals for edit coverage")
	public void createOidcClientsForEdit() {
		enhancedOidcClientName = GlobalConstants.DEFAULT_POLICY + "editenh" + BaseClass.data;
		blankOptionalOidcClientName = GlobalConstants.DEFAULT_POLICY + "editblank" + BaseClass.data;
		purposeTitleText = PURPOSE_TITLE_PREFIX + BaseClass.data;
		purposeSubtitleText = PURPOSE_SUBTITLE_PREFIX + BaseClass.data;
		updatedClientName = enhancedOidcClientName + "Updated";
		frenchMultilingualName = enhancedOidcClientName + " FR";
		updatedRedirectUri = ConfigManager.getRedirectUri() + "edit";

		OidcClientPage oidcClientPage = openCreateOidcClientForm();
		fillMandatoryFields(oidcClientPage, enhancedOidcClientName);
		oidcClientPage.clickOnAdditionalInformationSectionHeader();
		oidcClientPage.clickOnPurposeTypeDropdown();
		oidcClientPage.clickOnLoginPurposeOption();
		oidcClientPage.clickOnAddPurposeTitleLanguageButton();
		oidcClientPage.enterPurposeTitleText(purposeTitleText);
		oidcClientPage.clickOnAddPurposeSubtitleLanguageButton();
		oidcClientPage.enterPurposeSubtitleText(purposeSubtitleText);
		submitAndConfirmOnList(oidcClientPage, enhancedOidcClientName);

		oidcClientPage = openCreateOidcClientForm();
		fillMandatoryFields(oidcClientPage, blankOptionalOidcClientName);
		submitAndConfirmOnList(oidcClientPage, blankOptionalOidcClientName);
	}

	@Test(priority = 2, description = "Edit form matches create layout: Primary expanded, Additional collapsed, non-editable fields read-only", dependsOnMethods = "createOidcClientsForEdit")
	public void editFormLayoutAndReadOnlyFields() {
		OidcClientPage oidcClientPage = openEditOidcClientForm(enhancedOidcClientName);

		assertTrue(oidcClientPage.isPrimaryInformationSectionDisplayed(),
				GlobalConstants.isPrimaryInformationSectionDisplayed);
		assertTrue(oidcClientPage.isAdditionalInformationSectionDisplayed(),
				GlobalConstants.isAdditionalInformationSectionDisplayed);
		assertTrue(oidcClientPage.isAdditionalInformationSectionCollapsedQuick(),
				GlobalConstants.isEditOidcAdditionalInfoCollapsedByDefault);
		assertTrue(oidcClientPage.isPrimaryInformationSectionAboveAdditionalInformation(),
				GlobalConstants.isEditOidcSectionOrderCorrect);

		assertTrue(oidcClientPage.isEditOidcPartnerIdDisabled(), GlobalConstants.isEditOidcPartnerIdReadOnly);
		assertTrue(oidcClientPage.isEditOidcPolicyGroupDisabled(), GlobalConstants.isEditOidcPolicyGroupReadOnly);
		assertTrue(oidcClientPage.isEditOidcPolicyNameDisabled(), GlobalConstants.isEditOidcPolicyNameReadOnly);
		assertTrue(oidcClientPage.isEditOidcPublicKeyReadOnly(), GlobalConstants.isEditOidcPublicKeyReadOnly);
		assertTrue(oidcClientPage.isEditOidcUndoChangesButtonDisplayed(),
				GlobalConstants.isEditOidcUndoChangesDisplayed);
	}

	@Test(priority = 3, description = "Scenario 1: Partner adds a multilingual Client Name translation and saves", dependsOnMethods = "editFormLayoutAndReadOnlyFields")
	public void editOidcClientNameMultilingual() {
		OidcClientPage oidcClientPage = openEditOidcClientForm(enhancedOidcClientName);

		oidcClientPage.enterEditOidcClientName(updatedClientName);
		assertTrue(oidcClientPage.isAddClientNameLanguageButtonDisplayed(),
				GlobalConstants.isAddNewLanguageButtonVisibleAndClickable);
		oidcClientPage.clickOnAddClientNameLanguageButton();
		oidcClientPage.enterClientNameForLanguageRow1(updatedClientName);
		oidcClientPage.clickOnAddClientNameLanguageButton();
		oidcClientPage.clickOnClientNameLanguageDropdownRow2();
		oidcClientPage.selectFrenchForClientNameLanguageRow2();
		oidcClientPage.enterClientNameForLanguageRow2(frenchMultilingualName);

		assertTrue(oidcClientPage.isOidcEditSubmitButtonEnabled(), GlobalConstants.isEditOidcSubmitEnabledAfterChanges);
		oidcClientPage.clickOnOidcEditSubmitButton();
		assertTrue(oidcClientPage.isModifiedSuccessfullTextMessageDisplayed(),
				GlobalConstants.isOidcModifiedSuccessfullyDisplayed);
		oidcClientPage.clickConfirmationGoBackButton();

		filterListByClientName(oidcClientPage, updatedClientName);
		assertTrue(oidcClientPage.getFirstOidcClientRowName().contains(updatedClientName),
				GlobalConstants.isEditOidcClientNameSaved);
		assertTrue(oidcClientPage.getFirstOidcClientRowStatus().equalsIgnoreCase(GlobalConstants.PARTNER_STATUS_ACTIVE),
				GlobalConstants.isEditOidcClientRemainsActive);
		enhancedOidcClientName = updatedClientName;
	}

	@Test(priority = 4, description = "Scenario 2: Partner updates Redirect URI and sees success with Active status", dependsOnMethods = "editOidcClientNameMultilingual")
	public void editOidcRedirectUri() {
		OidcClientPage oidcClientPage = openEditOidcClientForm(enhancedOidcClientName);

		oidcClientPage.enterEditOidcRedirectUri(updatedRedirectUri);
		assertTrue(oidcClientPage.isOidcEditSubmitButtonEnabled(), GlobalConstants.isEditOidcSubmitEnabledAfterChanges);
		oidcClientPage.clickOnOidcEditSubmitButton();
		assertTrue(oidcClientPage.isModifiedSuccessfullTextMessageDisplayed(),
				GlobalConstants.isOidcModifiedSuccessfullyDisplayed);
		oidcClientPage.clickConfirmationGoBackButton();

		filterListByClientName(oidcClientPage, enhancedOidcClientName);
		assertTrue(oidcClientPage.getFirstOidcClientRowName().contains(enhancedOidcClientName),
				GlobalConstants.isEditOidcRedirectUriSaved);
		assertTrue(oidcClientPage.getFirstOidcClientRowStatus().equalsIgnoreCase(GlobalConstants.PARTNER_STATUS_ACTIVE),
				GlobalConstants.isEditOidcClientRemainsActive);
	}

	@Test(priority = 5, description = "Scenario 3: Partner changes Purpose Type Login to Verify and enters new purpose values", dependsOnMethods = "editOidcRedirectUri")
	public void editOidcPurposeTypeChange() {
		OidcClientPage oidcClientPage = openEditOidcClientForm(enhancedOidcClientName);
		oidcClientPage.clickOnAdditionalInformationSectionHeader();

		assertTrue(oidcClientPage.isPurposeTypeDropdownDisplayed(), GlobalConstants.isPurposeTypeDropdownDisplayed);
		oidcClientPage.clickOnPurposeTypeDropdown();
		oidcClientPage.clickOnVerifyPurposeOption();
		assertTrue(oidcClientPage.getPurposeTypeDropdownPlaceholder().equalsIgnoreCase("Verify"),
				GlobalConstants.isEditOidcPurposeTypeChangedToVerify);

		assertTrue(oidcClientPage.isPurposeTitleLabelDisplayed(),
				GlobalConstants.isPurposeTitleSubtitleDisplayedWhenPurposeTypeSelected);
		assertTrue(oidcClientPage.isPurposeSubtitleLabelDisplayed(),
				GlobalConstants.isPurposeTitleSubtitleDisplayedWhenPurposeTypeSelected);

		String updatedTitle = UPDATED_PURPOSE_TITLE_PREFIX + BaseClass.data;
		String updatedSubtitle = UPDATED_PURPOSE_SUBTITLE_PREFIX + BaseClass.data;
		if (!oidcClientPage.isPurposeTitleLanguageDropdownDisplayedQuick()) {
			oidcClientPage.clickOnAddPurposeTitleLanguageButton();
		}
		oidcClientPage.enterPurposeTitleText(updatedTitle);
		if (!oidcClientPage.isPurposeSubtitleLanguageDropdownDisplayedQuick()) {
			oidcClientPage.clickOnAddPurposeSubtitleLanguageButton();
		}
		oidcClientPage.enterPurposeSubtitleText(updatedSubtitle);

		assertTrue(oidcClientPage.isOidcEditSubmitButtonEnabled(), GlobalConstants.isEditOidcSubmitEnabledAfterChanges);
		oidcClientPage.clickOnOidcEditSubmitButton();
		assertTrue(oidcClientPage.isModifiedSuccessfullTextMessageDisplayed(),
				GlobalConstants.isOidcModifiedSuccessfullyDisplayed);
		oidcClientPage.clickConfirmationGoBackButton();
		filterListByClientName(oidcClientPage, enhancedOidcClientName);
		assertTrue(oidcClientPage.getFirstOidcClientRowName().contains(enhancedOidcClientName),
				GlobalConstants.isEditOidcPurposeTypeSaved);
	}

	@Test(priority = 6, description = "Scenario 4 and 5: Partner updates Consent Expiry and Forgot Password / Sign Up Banner toggles", dependsOnMethods = "editOidcPurposeTypeChange")
	public void editOidcConsentExpiryAndToggles() {
		OidcClientPage oidcClientPage = openEditOidcClientForm(enhancedOidcClientName);
		oidcClientPage.clickOnAdditionalInformationSectionHeader();

		oidcClientPage.enterConsentExpiryDuration("20");
		assertTrue(oidcClientPage.getConsentExpiryValue().equals("20"),
				GlobalConstants.isEditOidcConsentExpiryUpdated);

		oidcClientPage.enterConsentExpiryDuration("-3");
		assertTrue(oidcClientPage.getConsentExpiryValue().equals("3"),
				GlobalConstants.isConsentExpiryStripsNonDigitCharacters);

		oidcClientPage.enterConsentExpiryDuration("25");
		boolean forgotWasOn = oidcClientPage.isForgotPasswordBannerToggleOn();
		boolean signUpWasOn = oidcClientPage.isSignUpBannerToggleOn();
		oidcClientPage.clickOnForgotPasswordBannerToggle();
		oidcClientPage.clickOnSignUpBannerToggle();
		assertTrue(oidcClientPage.isForgotPasswordBannerToggleOn() != forgotWasOn,
				GlobalConstants.isEditOidcForgotPasswordToggleChanged);
		assertTrue(oidcClientPage.isSignUpBannerToggleOn() != signUpWasOn,
				GlobalConstants.isEditOidcSignUpBannerToggleChanged);

		assertTrue(oidcClientPage.isOidcEditSubmitButtonEnabled(), GlobalConstants.isEditOidcSubmitEnabledAfterChanges);
		oidcClientPage.clickOnOidcEditSubmitButton();
		assertTrue(oidcClientPage.isModifiedSuccessfullTextMessageDisplayed(),
				GlobalConstants.isOidcModifiedSuccessfullyDisplayed);
		oidcClientPage.clickConfirmationGoBackButton();
		filterListByClientName(oidcClientPage, enhancedOidcClientName);
		assertTrue(oidcClientPage.getFirstOidcClientRowName().contains(enhancedOidcClientName),
				GlobalConstants.isEditOidcConsentAndTogglesSaved);
	}

	@Test(priority = 7, description = "Scenario 6 and 7: Non-editable fields stay read-only; invalid Logo/Redirect URI show inline errors", dependsOnMethods = "editOidcConsentExpiryAndToggles")
	public void editOidcReadOnlyAndInvalidUriValidation() {
		OidcClientPage oidcClientPage = openEditOidcClientForm(enhancedOidcClientName);

		assertTrue(oidcClientPage.isEditOidcPartnerIdDisabled(), GlobalConstants.isEditOidcPartnerIdReadOnly);
		assertTrue(oidcClientPage.isEditOidcPublicKeyReadOnly(), GlobalConstants.isEditOidcPublicKeyReadOnly);

		oidcClientPage.enterEditOidcLogoUri(GlobalConstants.INVALID_DATA);
		assertTrue(oidcClientPage.isEditOidcInvalidLogoUrlErrorDisplayed(),
				GlobalConstants.isEditOidcInvalidLogoUriErrorDisplayed);

		oidcClientPage.enterEditOidcLogoUri(ConfigManager.getLogouri());
		oidcClientPage.enterEditOidcRedirectUri(GlobalConstants.INVALID_DATA);
		assertTrue(oidcClientPage.isEditOidcInvalidRedirectUrlErrorDisplayed(),
				GlobalConstants.isEditOidcInvalidRedirectUriErrorDisplayed);
		assertFalse(oidcClientPage.isOidcEditSubmitButtonEnabled(),
				GlobalConstants.isEditOidcSubmitDisabledOnInvalidUri);
	}

	@Test(priority = 8, description = "Scenario 8: Partner leaves optional Additional Information blank and submits successfully", dependsOnMethods = "editOidcReadOnlyAndInvalidUriValidation")
	public void editOidcBlankOptionalFields() {
		OidcClientPage oidcClientPage = openEditOidcClientForm(blankOptionalOidcClientName);

		String blankUpdatedName = blankOptionalOidcClientName + "Upd";
		oidcClientPage.enterEditOidcClientName(blankUpdatedName);
		oidcClientPage.clickOnAdditionalInformationSectionHeader();
		assertTrue(oidcClientPage.isPurposeTypeDropdownDisplayed(), GlobalConstants.isPurposeTypeDropdownDisplayed);

		assertTrue(oidcClientPage.isOidcEditSubmitButtonEnabled(), GlobalConstants.isEditOidcSubmitEnabledAfterChanges);
		oidcClientPage.clickOnOidcEditSubmitButton();
		assertTrue(oidcClientPage.isModifiedSuccessfullTextMessageDisplayed(),
				GlobalConstants.isOidcModifiedSuccessfullyDisplayed);
		oidcClientPage.clickConfirmationGoBackButton();

		filterListByClientName(oidcClientPage, blankUpdatedName);
		assertTrue(oidcClientPage.getFirstOidcClientRowName().contains(blankUpdatedName),
				GlobalConstants.isEditOidcBlankOptionalSaved);
		assertTrue(oidcClientPage.getFirstOidcClientRowStatus().equalsIgnoreCase(GlobalConstants.PARTNER_STATUS_ACTIVE),
				GlobalConstants.isEditOidcClientRemainsActive);
	}

	private void fillMandatoryFields(OidcClientPage oidcClientPage, String oidcClientName) {
		oidcClientPage.selectPartnerIdDropdown();
		oidcClientPage.selectPolicyNameDropdown(GlobalConstants.DEFAULT_POLICY);
		oidcClientPage.enterNameOidcTextBox(oidcClientName);
		oidcClientPage.enterPublicKeyTextBox(PmpTestUtil.generateJWKPublicKey());
		oidcClientPage.enterLogoUrTextBox(ConfigManager.getLogouri());
		oidcClientPage.enterRedirectUriTextBox(ConfigManager.getRedirectUri());
	}

	private void submitAndConfirmOnList(OidcClientPage oidcClientPage, String oidcClientName) {
		assertTrue(oidcClientPage.isSubmitButtonEnabled(), GlobalConstants.isSubmitButtonEnabledAfterFillingForm);
		oidcClientPage.clickOnSubmitButton();
		assertTrue(oidcClientPage.isOidcSubmittedSuccessfullyDisplayed(),
				GlobalConstants.isOidcSubmittedSuccessfullyDisplayed);
		oidcClientPage.clickConfirmationGoBackButton();
		filterListByClientName(oidcClientPage, oidcClientName);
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

	private OidcClientPage openEditOidcClientForm(String oidcClientName) {
		loginAsAuthPartner();
		OidcClientPage oidcClientPage = dashboardPage.clickOnAuthenticationServicesTitle();
		assertTrue(oidcClientPage.isOidcClientTabDisplayed(), GlobalConstants.isOidcClientTabDisplayed);
		filterListByClientName(oidcClientPage, oidcClientName);
		oidcClientPage.clickOidcDetailsElipsisButton();
		assertTrue(oidcClientPage.isOidcEditButtonDisplayed(), GlobalConstants.isOidcEditButtonDisplayed);
		oidcClientPage.clickOnOidcEditButton();
		return oidcClientPage;
	}

	private void filterListByClientName(OidcClientPage oidcClientPage, String oidcClientName) {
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

}
