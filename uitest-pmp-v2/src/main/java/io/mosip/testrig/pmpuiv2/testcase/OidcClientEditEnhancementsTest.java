package io.mosip.testrig.pmpuiv2.testcase;

import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

import org.testng.annotations.Test;

import io.mosip.testrig.pmpuiv2.fw.util.PmpTestUtil;
import io.mosip.testrig.pmpuiv2.kernel.util.ConfigManager;
import io.mosip.testrig.pmpuiv2.pages.OidcClientPage;
import io.mosip.testrig.pmpuiv2.utility.BaseClass;
import io.mosip.testrig.pmpuiv2.utility.GlobalConstants;

@Test(dependsOnGroups = { "PolicyCreationForAuthPartner" }, groups = { "OidcClientEditEnhancementsTest" })
public class OidcClientEditEnhancementsTest extends BaseClass {

	private static final String PURPOSE_TITLE_PREFIX = "Edit Purpose Title ";
	private static final String PURPOSE_SUBTITLE_PREFIX = "Edit Purpose Subtitle ";
	private static final String UPDATED_PURPOSE_TITLE_PREFIX = "Verify Purpose Title ";
	private static final String UPDATED_PURPOSE_SUBTITLE_PREFIX = "Verify Purpose Subtitle ";

	private static String enhancedOidcClientName;
	private static String multilingualOidcClientName;
	private static String blankOptionalOidcClientName;
	private static String purposeTitleText;
	private static String purposeSubtitleText;
	private static String updatedMultilingualClientName;
	private static String frenchMultilingualName;
	private static String updatedRedirectUri;
	private static String updatedPurposeTitle;
	private static String updatedPurposeSubtitle;

	@Test(priority = 1, description = "Create OIDC Clients with purpose details and blank optionals for edit coverage")
	public void createOidcClientsForEdit() {
		OidcClientPage.init(ConfigManager.getloginlang());

		enhancedOidcClientName = GlobalConstants.DEFAULT_POLICY + "editEnhancement" + BaseClass.data;
		multilingualOidcClientName = GlobalConstants.DEFAULT_POLICY + "editMultiLang" + BaseClass.data;
		blankOptionalOidcClientName = GlobalConstants.DEFAULT_POLICY + "editBlank" + BaseClass.data;
		purposeTitleText = PURPOSE_TITLE_PREFIX + BaseClass.data;
		purposeSubtitleText = PURPOSE_SUBTITLE_PREFIX + BaseClass.data;
		updatedMultilingualClientName = multilingualOidcClientName + "Updated";
		frenchMultilingualName = multilingualOidcClientName + " FR";
		updatedRedirectUri = ConfigManager.getRedirectUri() + "edit";
		updatedPurposeTitle = UPDATED_PURPOSE_TITLE_PREFIX + BaseClass.data;
		updatedPurposeSubtitle = UPDATED_PURPOSE_SUBTITLE_PREFIX + BaseClass.data;

		OidcClientPage oidcClientPage = OidcClientPage.openCreateOidcClientForm(driver);
		fillMandatoryFields(oidcClientPage, enhancedOidcClientName);
		oidcClientPage.clickOnAdditionalInformationSectionHeader();
		oidcClientPage.clickOnPurposeTypeDropdown();
		assertTrue(oidcClientPage.isLoginPurposeOptionDisplayed(), GlobalConstants.isEditOidcPurposeTypeChangedToVerify);
		oidcClientPage.clickOnLoginPurposeOption();
		assertTrue(oidcClientPage.getPurposeTypeDropdownPlaceholder().equalsIgnoreCase(OidcClientPage.OIDC_PURPOSE_TYPE_LOGIN),
				GlobalConstants.isEditOidcPurposeTypeChangedToVerify);
		oidcClientPage.clickOnAddPurposeTitleLanguageButton();
		oidcClientPage.enterPurposeTitleText(purposeTitleText);
		oidcClientPage.clickOnAddPurposeSubtitleLanguageButton();
		oidcClientPage.enterPurposeSubtitleText(purposeSubtitleText);
		submitAndConfirmOnList(oidcClientPage, enhancedOidcClientName);

		oidcClientPage = OidcClientPage.openCreateOidcClientForm(driver);
		fillMandatoryFields(oidcClientPage, multilingualOidcClientName);
		submitAndConfirmOnList(oidcClientPage, multilingualOidcClientName);

		oidcClientPage = OidcClientPage.openCreateOidcClientForm(driver);
		fillMandatoryFields(oidcClientPage, blankOptionalOidcClientName);
		submitAndConfirmOnList(oidcClientPage, blankOptionalOidcClientName);
	}

	@Test(priority = 2, description = "Edit form matches create layout: Primary expanded, Additional collapsed, non-editable fields read-only", dependsOnMethods = "createOidcClientsForEdit")
	public void editFormLayoutAndReadOnlyFields() {
		OidcClientPage oidcClientPage = OidcClientPage.openEditOidcClientForm(driver, enhancedOidcClientName);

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

	@Test(priority = 3, description = "Scenario 1: Partner adds a multilingual Client Name translation and saves", dependsOnMethods = "createOidcClientsForEdit")
	public void editOidcClientNameMultilingual() {
		OidcClientPage oidcClientPage = OidcClientPage.openEditOidcClientForm(driver, multilingualOidcClientName);

		oidcClientPage.enterEditOidcClientName(updatedMultilingualClientName);
		assertTrue(oidcClientPage.isAddClientNameLanguageButtonDisplayed(),
				GlobalConstants.isAddNewLanguageButtonVisibleAndClickable);
		oidcClientPage.clickOnAddClientNameLanguageButton();
		oidcClientPage.enterClientNameForLanguageRow1(updatedMultilingualClientName);
		oidcClientPage.clickOnAddClientNameLanguageButton();
		oidcClientPage.clickOnClientNameLanguageDropdownRow2();
		oidcClientPage.selectFrenchForClientNameLanguageRow2();
		oidcClientPage.enterClientNameForLanguageRow2(frenchMultilingualName);

		assertTrue(oidcClientPage.isOidcEditSubmitButtonEnabled(), GlobalConstants.isEditOidcSubmitEnabledAfterChanges);
		oidcClientPage.clickOnOidcEditSubmitButton();
		assertTrue(oidcClientPage.isModifiedSuccessfullTextMessageDisplayed(),
				GlobalConstants.isOidcModifiedSuccessfullyDisplayed);
		oidcClientPage.clickConfirmationGoBackButton();

		oidcClientPage.filterListByClientName(updatedMultilingualClientName);
		assertTrue(oidcClientPage.isFirstOidcClientRowNameExact(updatedMultilingualClientName),
				GlobalConstants.isEditOidcClientNameSaved);
		assertTrue(oidcClientPage.getFirstOidcClientRowStatus().equalsIgnoreCase(GlobalConstants.PARTNER_STATUS_ACTIVE),
				GlobalConstants.isEditOidcClientRemainsActive);

		oidcClientPage = OidcClientPage.openEditOidcClientForm(driver, updatedMultilingualClientName);
		assertTrue(oidcClientPage.getEditOidcClientNameValue().equals(updatedMultilingualClientName),
				GlobalConstants.isEditOidcClientNameSaved);
		multilingualOidcClientName = updatedMultilingualClientName;
	}

	@Test(priority = 4, description = "Scenario 2: Partner updates Redirect URI and sees success with Active status", dependsOnMethods = "createOidcClientsForEdit")
	public void editOidcRedirectUri() {
		OidcClientPage oidcClientPage = OidcClientPage.openEditOidcClientForm(driver, enhancedOidcClientName);

		oidcClientPage.enterEditOidcRedirectUri(updatedRedirectUri);
		assertTrue(oidcClientPage.isOidcEditSubmitButtonEnabled(), GlobalConstants.isEditOidcSubmitEnabledAfterChanges);
		oidcClientPage.clickOnOidcEditSubmitButton();
		assertTrue(oidcClientPage.isModifiedSuccessfullTextMessageDisplayed(),
				GlobalConstants.isOidcModifiedSuccessfullyDisplayed);
		oidcClientPage.clickConfirmationGoBackButton();

		oidcClientPage.filterListByClientName(enhancedOidcClientName);
		assertTrue(oidcClientPage.isFirstOidcClientRowNameExact(enhancedOidcClientName),
				GlobalConstants.isEditOidcRedirectUriSaved);
		assertTrue(oidcClientPage.getFirstOidcClientRowStatus().equalsIgnoreCase(GlobalConstants.PARTNER_STATUS_ACTIVE),
				GlobalConstants.isEditOidcClientRemainsActive);

		oidcClientPage = OidcClientPage.openEditOidcClientForm(driver, enhancedOidcClientName);
		assertTrue(oidcClientPage.getEditOidcRedirectUriValue().equals(updatedRedirectUri),
				GlobalConstants.isEditOidcRedirectUriSaved);
	}

	@Test(priority = 5, description = "Scenario 3: Partner changes Purpose Type Login to Verify and enters new purpose values", dependsOnMethods = "createOidcClientsForEdit")
	public void editOidcPurposeTypeChange() {
		OidcClientPage oidcClientPage = OidcClientPage.openEditOidcClientForm(driver, enhancedOidcClientName);
		oidcClientPage.clickOnAdditionalInformationSectionHeader();

		assertTrue(oidcClientPage.isPurposeTypeDropdownDisplayed(), GlobalConstants.isPurposeTypeDropdownDisplayed);
		assertTrue(oidcClientPage.getPurposeTypeDropdownPlaceholder().equalsIgnoreCase(OidcClientPage.OIDC_PURPOSE_TYPE_LOGIN),
				GlobalConstants.isEditOidcPurposeTypeChangedToVerify);
		oidcClientPage.clickOnPurposeTypeDropdown();
		oidcClientPage.clickOnVerifyPurposeOption();
		assertTrue(oidcClientPage.getPurposeTypeDropdownPlaceholder().equalsIgnoreCase(OidcClientPage.OIDC_PURPOSE_TYPE_VERIFY),
				GlobalConstants.isEditOidcPurposeTypeChangedToVerify);

		assertTrue(oidcClientPage.isPurposeTitleLabelDisplayed(),
				GlobalConstants.isPurposeTitleSubtitleDisplayedWhenPurposeTypeSelected);
		assertTrue(oidcClientPage.isPurposeSubtitleLabelDisplayed(),
				GlobalConstants.isPurposeTitleSubtitleDisplayedWhenPurposeTypeSelected);

		if (!oidcClientPage.isPurposeTitleLanguageDropdownDisplayedQuick()) {
			oidcClientPage.clickOnAddPurposeTitleLanguageButton();
		}
		oidcClientPage.enterPurposeTitleText(updatedPurposeTitle);
		if (!oidcClientPage.isPurposeSubtitleLanguageDropdownDisplayedQuick()) {
			oidcClientPage.clickOnAddPurposeSubtitleLanguageButton();
		}
		oidcClientPage.enterPurposeSubtitleText(updatedPurposeSubtitle);

		assertTrue(oidcClientPage.isOidcEditSubmitButtonEnabled(), GlobalConstants.isEditOidcSubmitEnabledAfterChanges);
		oidcClientPage.clickOnOidcEditSubmitButton();
		assertTrue(oidcClientPage.isModifiedSuccessfullTextMessageDisplayed(),
				GlobalConstants.isOidcModifiedSuccessfullyDisplayed);
		oidcClientPage.clickConfirmationGoBackButton();
		oidcClientPage.filterListByClientName(enhancedOidcClientName);
		assertTrue(oidcClientPage.isFirstOidcClientRowNameExact(enhancedOidcClientName),
				GlobalConstants.isEditOidcPurposeTypeSaved);

		oidcClientPage = OidcClientPage.openEditOidcClientForm(driver, enhancedOidcClientName);
		oidcClientPage.clickOnAdditionalInformationSectionHeader();
		assertTrue(oidcClientPage.getPurposeTypeDropdownPlaceholder().equalsIgnoreCase(OidcClientPage.OIDC_PURPOSE_TYPE_VERIFY),
				GlobalConstants.isEditOidcPurposeTypeSaved);
		assertTrue(oidcClientPage.getPurposeTitleTextValue().equals(updatedPurposeTitle),
				GlobalConstants.isEditOidcPurposeTypeSaved);
		assertTrue(oidcClientPage.getPurposeSubtitleTextValue().equals(updatedPurposeSubtitle),
				GlobalConstants.isEditOidcPurposeTypeSaved);
	}

	@Test(priority = 6, description = "Scenario 4 and 5: Partner updates Consent Expiry and Forgot Password / Sign Up Banner toggles", dependsOnMethods = "createOidcClientsForEdit")
	public void editOidcConsentExpiryAndToggles() {
		OidcClientPage oidcClientPage = OidcClientPage.openEditOidcClientForm(driver, enhancedOidcClientName);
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
		boolean forgotAfterToggle = oidcClientPage.isForgotPasswordBannerToggleOn();
		boolean signUpAfterToggle = oidcClientPage.isSignUpBannerToggleOn();
		assertTrue(forgotAfterToggle != forgotWasOn, GlobalConstants.isEditOidcForgotPasswordToggleChanged);
		assertTrue(signUpAfterToggle != signUpWasOn, GlobalConstants.isEditOidcSignUpBannerToggleChanged);

		assertTrue(oidcClientPage.isOidcEditSubmitButtonEnabled(), GlobalConstants.isEditOidcSubmitEnabledAfterChanges);
		oidcClientPage.clickOnOidcEditSubmitButton();
		assertTrue(oidcClientPage.isModifiedSuccessfullTextMessageDisplayed(),
				GlobalConstants.isOidcModifiedSuccessfullyDisplayed);
		oidcClientPage.clickConfirmationGoBackButton();
		oidcClientPage.filterListByClientName(enhancedOidcClientName);
		assertTrue(oidcClientPage.isFirstOidcClientRowNameExact(enhancedOidcClientName),
				GlobalConstants.isEditOidcConsentAndTogglesSaved);

		oidcClientPage = OidcClientPage.openEditOidcClientForm(driver, enhancedOidcClientName);
		oidcClientPage.clickOnAdditionalInformationSectionHeader();
		assertTrue(oidcClientPage.getConsentExpiryValue().equals("25"),
				GlobalConstants.isEditOidcConsentAndTogglesSaved);
		assertTrue(oidcClientPage.isForgotPasswordBannerToggleOn() == forgotAfterToggle,
				GlobalConstants.isEditOidcConsentAndTogglesSaved);
		assertTrue(oidcClientPage.isSignUpBannerToggleOn() == signUpAfterToggle,
				GlobalConstants.isEditOidcConsentAndTogglesSaved);
	}

	@Test(priority = 7, description = "Scenario 6 and 7: Non-editable fields stay read-only; invalid Logo/Redirect URI show inline errors", dependsOnMethods = "createOidcClientsForEdit")
	public void editOidcReadOnlyAndInvalidUriValidation() {
		OidcClientPage oidcClientPage = OidcClientPage.openEditOidcClientForm(driver, enhancedOidcClientName);

		assertTrue(oidcClientPage.isEditOidcPartnerIdDisabled(), GlobalConstants.isEditOidcPartnerIdReadOnly);
		assertTrue(oidcClientPage.isEditOidcPublicKeyReadOnly(), GlobalConstants.isEditOidcPublicKeyReadOnly);

		oidcClientPage.enterEditOidcLogoUri(GlobalConstants.INVALID_DATA);
		assertTrue(oidcClientPage.isEditOidcInvalidLogoUrlErrorDisplayed(),
				GlobalConstants.isEditOidcInvalidLogoUriErrorDisplayed);

		oidcClientPage.enterEditOidcLogoUri(ConfigManager.getLogouri());
		oidcClientPage.enterEditOidcRedirectUri(GlobalConstants.INVALID_DATA);
		assertTrue(oidcClientPage.isEditOidcInvalidRedirectUrlErrorDisplayed(),
				GlobalConstants.isEditOidcInvalidRedirectUriErrorDisplayed);
		assertTrue(oidcClientPage.isOidcEditSubmitButtonDisabled(),
				GlobalConstants.isEditOidcSubmitDisabledOnInvalidUri);
	}

	@Test(priority = 8, description = "Scenario 8: Partner leaves optional Additional Information blank and submits successfully", dependsOnMethods = "createOidcClientsForEdit")
	public void editOidcBlankOptionalFields() {
		OidcClientPage oidcClientPage = OidcClientPage.openEditOidcClientForm(driver, blankOptionalOidcClientName);

		String blankUpdatedName = blankOptionalOidcClientName + "Upd";
		oidcClientPage.enterEditOidcClientName(blankUpdatedName);
		oidcClientPage.clickOnAdditionalInformationSectionHeader();
		assertTrue(oidcClientPage.isPurposeTypeDropdownDisplayed(), GlobalConstants.isPurposeTypeDropdownDisplayed);

		assertTrue(oidcClientPage.isOidcEditSubmitButtonEnabled(), GlobalConstants.isEditOidcSubmitEnabledAfterChanges);
		oidcClientPage.clickOnOidcEditSubmitButton();
		assertTrue(oidcClientPage.isModifiedSuccessfullTextMessageDisplayed(),
				GlobalConstants.isOidcModifiedSuccessfullyDisplayed);
		oidcClientPage.clickConfirmationGoBackButton();

		oidcClientPage.filterListByClientName(blankUpdatedName);
		assertTrue(oidcClientPage.isFirstOidcClientRowNameExact(blankUpdatedName),
				GlobalConstants.isEditOidcBlankOptionalSaved);
		assertTrue(oidcClientPage.getFirstOidcClientRowStatus().equalsIgnoreCase(GlobalConstants.PARTNER_STATUS_ACTIVE),
				GlobalConstants.isEditOidcClientRemainsActive);
		blankOptionalOidcClientName = blankUpdatedName;
	}

	@Test(priority = 9, description = "Deactivate OIDC clients created by this class", alwaysRun = true)
	public void cleanupCreatedOidcClients() {
		deactivateIfPresent(enhancedOidcClientName);
		deactivateIfPresent(multilingualOidcClientName);
		deactivateIfPresent(blankOptionalOidcClientName);
	}

	private void deactivateIfPresent(String oidcClientName) {
		if (oidcClientName == null || oidcClientName.isBlank()) {
			return;
		}
		try {
			OidcClientPage oidcClientPage = OidcClientPage.loginAsAuthPartner(driver)
					.clickOnAuthenticationServicesTitle();
			oidcClientPage.filterListByClientName(oidcClientName);
			if (oidcClientName.equalsIgnoreCase(oidcClientPage.getFirstOidcClientRowName())) {
				oidcClientPage.deactivateFilteredOidcClient();
			}
		} catch (RuntimeException ignored) {
			// Best-effort cleanup so leftover clients do not accumulate across reruns.
		}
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
		oidcClientPage.filterListByClientName(oidcClientName);
		assertTrue(oidcClientPage.isFirstOidcClientRowNameExact(oidcClientName),
				GlobalConstants.isNewOidcClientNameAtTopOfList);
	}

}
