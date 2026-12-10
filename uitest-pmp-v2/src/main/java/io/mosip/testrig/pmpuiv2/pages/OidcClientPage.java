package io.mosip.testrig.pmpuiv2.pages;

import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;

import java.io.IOException;
import java.time.Duration;

import org.apache.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.mosip.testrig.pmpuiv2.fw.util.PmpTestUtil;
import io.mosip.testrig.pmpuiv2.kernel.util.ConfigManager;
import io.mosip.testrig.pmpuiv2.utility.GlobalConstants;
import io.mosip.testrig.pmpuiv2.utility.LogUtil;

public class OidcClientPage extends BasePage {

	public static String OIDC_PURPOSE_TYPE_LOGIN;
	public static String OIDC_PURPOSE_TYPE_LINK;
	public static String OIDC_PURPOSE_TYPE_VERIFY;

	public static void init(String loginLanguage) {
		copyLocaleFields(OidcClientPage.class, loginLanguage);
	}

	@FindBy(id = "create_oid_client")
	private WebElement createOidcClient;

	@FindBy(id = "partnerId")
	private WebElement partnerIDHeaderText;

	@FindBy(id = "policyGroupName")
	private WebElement PolicyGroupHeaderText;

	@FindBy(id = "policyName")
	private WebElement PolicyNameHeaderText;

	@FindBy(id = "clientNameEng")
	private WebElement OIDCClientNameHeaderText;

	@FindBy(id = "createdDateTime")
	private WebElement CreatedDateHeaderText;

	@FindBy(id = "status")
	private WebElement StatusHeaderText;

	@FindBy(id = "oidcClientId")
	private WebElement OIDCClientIDHeaderText;

	@FindBy(id = "action")
	private WebElement ActionHeaderText;

	@FindBy(id = "authentication_apikey_tab")
	private WebElement ApiKeyTab;

	@FindBy(id = "generate_api_key")
	private WebElement enerateAPIKey;

	@FindBy(id = "generate_partner_id")
	private WebElement partnerIdDropdown;

	@FindBy(id = "generate_policy_name")
	private WebElement policyNameDropdown;

	@FindBy(id = "create_oidc_client_name")
	private WebElement EnterNameOidcTextBox;

	@FindBy(id = "create_oidc_public_key")
	private WebElement EnterPublickeyTextBox;

	@FindBy(id = "oidc_edit_enter_redirect_url2")
	private WebElement EnterPublickeyTextBoxSecond;

	@FindBy(id = "create_oidc_logo_url")
	private WebElement enterLogoUriTextBox;

	@FindBy(id = "create_oidc_redirect_url1")
	private WebElement enterRedirectUriTextBox;

	@FindBy(id = "create_oidc_submit_btn")
	private WebElement submitButton;

	@FindBy(id = "oidc_edit_submit_btn")
	private WebElement oidcEditSubmitButton;

	@FindBy(xpath = "(//span[contains(text(), 'Enter a valid URI')])[1]")
	private WebElement enterValidUriForLogoUriText;

	@FindBy(xpath = "(//span[contains(text(), 'Enter a valid URI')])[2]")
	private WebElement enterValidUriForRedirectUriText;

	@FindBy(xpath = "//span[text()='Authorization Code']")
	private WebElement authorizationCode;

	@FindBy(xpath = "//*[contains(text(), 'User Id does not exists')]")
	private WebElement userIdDoesNotExistsPopup;

	@FindBy(xpath = "//p[text()='No Data Available.']")
	private WebElement noDataAvailableText;

	@FindBy(id = "create_oidc_partner_id_dropdown_btn")
	private WebElement selectPartneridForOidc;

	@FindBy(id = "create_oidc_partner_id_option1")
	private WebElement createOidcPartnerIdOption1;

	@FindBy(id = "create_oidc_policy_name_dropdown_btn")
	private WebElement selectPolicyNameForOidc;

	@FindBy(id = "create_oidc_policy_name_search_input")
	private WebElement createOidcPolicyNameSearchInput;

	@FindBy(id = "create_oidc_policy_name_option1")
	private WebElement createOidcPolicyNameOption1;

	@FindBy(xpath = "//h1[text()='Details Submitted Successfully!']")
	private WebElement detailsSubmittedSuccessfully;

	@FindBy(id = "create_oidc_client_confirmation_description")
	private WebElement createOidcConfirmationDescription;

	@FindBy(xpath = "//div[text()='Active']")
	private WebElement activatedText;

	@FindBy(id = "confirmation_go_back_btn")
	private WebElement confirmationGoBackButton;

	@FindBy(id = "oidc_show_copy_popup_btn1")
	private WebElement oidcShowCopyPopupButton;

	@FindBy(id = "oidc_details1")
	private WebElement oidcDetailsElipsisButton;

	@FindBy(id = "oidc_details_view_btn")
	private WebElement oidcDetailsViewButton;

	@FindBy(id = "oidc_client_details_back_btn")
	private WebElement oidcClientDetailsBackButton;

	@FindBy(id = "oidc_edit_btn")
	private WebElement oidcEditButton;

	@FindBy(id = "oidc_deactive_btn")
	private WebElement oidcDeactiveButton;

	@FindBy(id = "copy_id_btn")
	private WebElement copyIdButton;

	@FindBy(id = "copy_id_close_btn")
	private WebElement copyIdCloseButton;

	@FindBy(id = "oidc_edit_add_new_redirect_url")
	private WebElement oidcEditAddNewRedirectUrl;

	@FindBy(xpath = "//h1[contains(text(), 'Modified details submitted successfully!')]")
	private WebElement ModifiedSuccessfullTextMessage;

	@FindBy(id = "filter_btn")
	private WebElement filterButton;

	@FindBy(id = "partnerId_desc_icon")
	private WebElement partnerIdDescIcon;

	@FindBy(id = "partnerId_asc_icon")
	private WebElement partnerId_asc_icon;

	@FindBy(id = "clientNameEng_desc_icon")
	private WebElement oidcClientName_desc_icon;

	@FindBy(id = "clientNameEng_asc_icon")
	private WebElement oidcClientName_asc_icon;

	@FindBy(id = "policyGroupName_desc_icon")
	private WebElement policyGroupName_desc_icon;

	@FindBy(id = "policyGroupName_asc_icon")
	private WebElement policyGroupName_asc_icon;

	@FindBy(id = "policyName_desc_icon")
	private WebElement policyName_desc_icon;

	@FindBy(id = "policyName_asc_icon")
	private WebElement policyName_asc_icon;

	@FindBy(id = "createdDateTime_desc_icon")
	private WebElement createdDateTime_desc_icon;

	@FindBy(id = "createdDateTime_asc_icon")
	private WebElement createdDateTime_asc_icon;

	@FindBy(id = "status_desc_icon")
	private WebElement status_desc_icon;

	@FindBy(id = "status_asc_icon")
	private WebElement status_asc_icon;

	@FindBy(id = "oidc_select_partner_id_filter_dropdown_btn")
	private WebElement oidcSelectPartnerIdFilter;

	@FindBy(id = "oidc_select_partner_id_filter_option1")
	private WebElement oidcSelectPartnerIdFilterOption1;

	@FindBy(id = "oidc_select_policy_group_filter_dropdown_btn")
	private WebElement oidcSelectPolicyGroupFilter;

	@FindBy(id = "oidc_select_policy_group_filter_option1")
	private WebElement oidcSelectPolicyGroupFilterOption1;

	@FindBy(id = "oidc_select_policy_name_filter_dropdown_btn")
	private WebElement oidcSelectPolicyNameFilter;

	@FindBy(id = "oidc_select_policy_name_filter_option1")
	private WebElement oidcSelectPolicyNameFilterOption1;

	@FindBy(id = "oidc_select_client_name_filter_dropdown_btn")
	private WebElement oidcSelectClientNameFilter;

	@FindBy(id = "oidc_select_client_name_filter_option1")
	private WebElement oidcSelectClientNameFilterOption1;

	@FindBy(id = "oidc_select_status_filter_dropdown_btn")
	private WebElement oidcSelectStatusFilter;

	@FindBy(id = "oidc_select_status_filter_option1")
	private WebElement oidcActivatedStatusFilter;

	@FindBy(id = "filter_reset_btn")
	private WebElement filterResetButton;

	@FindBy(id = "add_new_redirect_url")
	private WebElement addNewRedirectUrl;

	@FindBy(id = "create_oidc_redirect_url2")
	private WebElement createOidcRedirectUrl2;

	@FindBy(id = "create_oidc_redirect_url3")
	private WebElement createOidcRedirectUrl3;

	@FindBy(id = "create_oidc_redirect_url4")
	private WebElement createOidcRedirectUrl4;

	@FindBy(id = "create_oidc_redirect_url5")
	private WebElement createOidcRedirectUrl5;

	@FindBy(id = "create_oidc_clear_form")
	private WebElement createOidcClearForm;

	@FindBy(id = "create_oidc_cancel_btn")
	private WebElement createOidcCancelButton;

	@FindBy(id = "sub_title_home_btn")
	private WebElement homeButton;

	@FindBy(xpath = "//button[@id='create_oidc_btn']")
	private WebElement createOidcClientButton;

	@FindBy(xpath = "//p[contains(text(), 'Your changes will be lost, are you sure you want to proceed?')]")
	private WebElement browserConfirmationPopup;

	@FindBy(id = "block_messsage_proceed")
	private WebElement browserConfirmationPopupProceedBtn;

	@FindBy(id = "block_message_cancel")
	private WebElement browserConfirmationPopupCancelBtn;

	@FindBy(id = "title_back_icon")
	private WebElement backicon;

	@FindBy(id = "add_new_redirect_url")
	private WebElement redirectUriAddNew;

	@FindBy(id = "delete_redirect_url2")
	private WebElement RedirectUri2Delete;

	@FindBy(id = "create_oidc_redirect_url2")
	private WebElement RedirectUri2;

	@FindBy(id = "create_oidc_clear_form")
	private WebElement clearForm;

	@FindBy(xpath = "//*[@placeholder='Enter Logo URI']")
	private WebElement enterLogoUriTextBoxEmpty;

	@FindBy(xpath = "//span[normalize-space(text())='Enter valid public key in JWK format']")
	private WebElement publicKeyFormatErrorDisplayed;

	@FindBy(xpath = "(//span[@class='text-sm text-crimson-red font-semibold' and text()='Enter a valid URI'])[1]")
	private WebElement invalidLogoUriErrorDisplayed;

	@FindBy(xpath = "(//span[@class='text-sm text-crimson-red font-semibold' and text()='Enter a valid URI'])[1]")
	private WebElement invalidRedirectUriErrorDisplayed;

	@FindBy(id = "authentication_oidc_tab")
	private WebElement oidcClientTab;

	@FindBy(id = "oidc_edit_enter_client_name_input")
	private WebElement editOidcClientName;

	@FindBy(id = "oidc_edit_enter_logo_url_input")
	private WebElement editOidcLogoUriInput;

	@FindBy(id = "oidc_edit_enter_redirect_url1")
	private WebElement editOidcRedirectUriInput;

	@FindBy(id = "edit_oidc_partner_id")
	private WebElement editOidcPartnerIdField;

	@FindBy(id = "edit_oidc_public_key")
	private WebElement editOidcPublicKeyField;

	@FindBy(id = "edit_oidc_policy_group")
	private WebElement editOidcPolicyGroupField;

	@FindBy(id = "edit_oidc_policy_name")
	private WebElement editOidcPolicyNameField;

	@FindBy(id = "oidc_edit_undo_changes_btn")
	private WebElement editOidcUndoChangesButton;

	@FindBy(id = "edit_oidc_invalid_logo_url")
	private WebElement editOidcInvalidLogoUrlError;

	@FindBy(id = "edit_oidc_invalid_redirect_url")
	private WebElement editOidcInvalidRedirectUrlError;

	@FindBy(id = "oidc_deactive_btn")
	private WebElement oidcDeactivateButton;

	@FindBy(id = "deactivate_submit_btn")
	private WebElement deactivateSubmitButton;

	@FindBy(id = "deactivate_cancel_btn")
	private WebElement deactivateCancelButton;

	@FindBy(xpath = "//P[text()='Do you want to Deactivate OIDC Client']")
	private WebElement deactivateOidcPopup;

	@FindBy(xpath = "//P[text()='On clicking Confirm, you will not be able to use the OIDC Client ID for authentication anymore.']")
	private WebElement deactivateOidcInfoMessage;

	@FindBy(xpath = "//div[text()='Deactivated']")
	private WebElement deactivatedStatus;

	@FindBy(xpath = "//img[contains(@src,'disable_eye_icon')]")
	private WebElement deactivatedEyeIcon;

	@FindBy(id = "oidc_details1")
	private WebElement deactivatedOidcActionButton;

	@FindBy(id = "oidc_client_list_item1")
	private WebElement oidcClientItem1;

	@FindBy(xpath = "//h1[text()='View OIDC Client Details']")
	private WebElement oidcClientTitle;

	@FindBy(xpath = "//div[text()='Deactivated']")
	private WebElement OidcDetailsPageStatusDeactivated;

	@FindBy(id = "oidc_client_details_partner_id_label")
	private WebElement oidcClientDetailsPartnerIdLabel;

	@FindBy(id = "oidc_client_details_partner_id_context")
	private WebElement oidcClientDetailsPartnerIdContext;

	@FindBy(id = "oidc_client_details_policy_group_label")
	private WebElement oidcClientDetailsPolicyGroupLabel;

	@FindBy(id = "oidc_client_details_policy_group_name_context")
	private WebElement oidcClientDetailsPolicyGroupNameContext;

	@FindBy(id = "oidc_client_details_policy_name_label")
	private WebElement oidcClientDetailsPolicyNameLabel;

	@FindBy(id = "oidc_client_details_policy_name_context")
	private WebElement oidcClientDetailsPolicyNameContext;

	@FindBy(id = "oidc_client_details_policy_group_description_label")
	private WebElement oidcClientDetailsPolicyGoupDescriptionLabel;

	@FindBy(id = "oidc_client_details_policy_group_description_context")
	private WebElement oidcClientDetailsPolicyGroupDescriptionContext;

	@FindBy(id = "oidc_client_details_policy_name_description_label")
	private WebElement oidcClientDetailsPolicyNameDescriptionLabel;

	@FindBy(id = "oidc_client_details_policy_description_context")
	private WebElement oidcClientDetailsPolicyDescriptionContext;

	@FindBy(id = "oidc_client_details_partner_type_label")
	private WebElement oidcClientDetailsPartnerTypeLabel;

	@FindBy(id = "oidc_client_details_auth_partner_context")
	private WebElement oidcClientDetailsPartnerTypeContext;

	@FindBy(id = "oidc_client_details_public_key_label")
	private WebElement oidcClientDetailsPublicKeyLabel;

	@FindBy(id = "oidc_client_details_public_key_context")
	private WebElement oidcClientDetailsPublicKeyContext;

	@FindBy(id = "oidc_client_details_logo_uri_label")
	private WebElement oidcClientDetailsLogoUriLabel;

	@FindBy(id = "oidc_client_details_logo_uri_context")
	private WebElement oidcClientDetailsLogoUriContext;

	@FindBy(id = "oidc_client_details_redirect_uris")
	private WebElement oidcClientDetailsRedirectUrisLabel;

	@FindBy(id = "oidc_client_redirect_uris")
	private WebElement oidcClientDetailsRedirectUrisContext;

	@FindBy(id = "oidc_client_details_grant_types")
	private WebElement oidcClientDetailsGrantTypesLabel;

	@FindBy(id = "oidc_client_grant_types")
	private WebElement oidcClientDetailsGrantTypesContext;

	@FindBy(xpath = "//div[text()='Active']")
	private WebElement activatedStatus;

	@FindBy(xpath = "//p[text()='OIDC Client Name']")
	private WebElement oidcClientNameLabel;

	@FindBy(xpath = "//span[text()='abcdcd']")
	private WebElement oidcClientNameContext;

	@FindBy(id = "oidc_client_details_copy_id")
	private WebElement oidcClientDetailsCopyId;

	@FindBy(xpath = "//p[contains(text(), 'List of OIDC Clients')]")
	private WebElement subTitleOfTabularView;

	@FindBy(xpath = "//div[text()='Partner ID']")
	private WebElement partnerIdColumnHeader;

	@FindBy(xpath = "//div[text()='Organisation']")
	private WebElement organisationColumnHeader;

	@FindBy(xpath = "//div[text()='Policy Group']")
	private WebElement policyGroupColumnHeader;

	@FindBy(xpath = "//div[text()='Policy Name']")
	private WebElement policyNameColumnHeader;

	@FindBy(xpath = "//div[text()='OIDC Client Name']")
	private WebElement oidcClientNameColumnHeader;

	@FindBy(xpath = "//div[text()='Creation Date']")
	private WebElement creationDateColumnHeader;

	@FindBy(xpath = "//div[text()='Status']")
	private WebElement statusColumnHeader;

	@FindBy(xpath = "//div[text()='OIDC Client ID']")
	private WebElement oidcClientIdColumnHeader;

	@FindBy(xpath = "//div[text()='Action']")
	private WebElement actionColumnHeader;

	@FindBy(xpath = "//p[text()='Partner ID']")
	private WebElement partnerIdFilterHeader;

	@FindBy(xpath = "//p[text()='Organisation']")
	private WebElement organisationFilterHeader;

	@FindBy(xpath = "//p[text()='Policy Group']")
	private WebElement policyGroupFilterHeader;

	@FindBy(xpath = "//p[text()='Policy Name']")
	private WebElement policyNameFilterHeader;

	@FindBy(xpath = "//p[text()='OIDC Client Name']")
	private WebElement oidcClientNameFilterHeader;

	@FindBy(xpath = "//p[text()='Status']")
	private WebElement statusFilterHeader;

	@FindBy(xpath = "//input[@placeholder='Search Partner ID']")
	private WebElement partnerIdPlaceHolder;

	@FindBy(xpath = "//input[@placeholder='Search Organisation']")
	private WebElement organisationPlaceHolder;

	@FindBy(xpath = "//input[@placeholder='Search Policy Group']")
	private WebElement policyGroupPlaceHolder;

	@FindBy(xpath = "//input[@placeholder='Search Policy Name']")
	private WebElement policyNamePlaceHolder;

	@FindBy(xpath = "//input[@placeholder='Search OIDC Client Name']")
	private WebElement oidcClientNamePlaceHolder;

	@FindBy(xpath = "//span[text()='Select Status']")
	private WebElement statusPlaceHolder;

	@FindBy(id = "partner_id_filter")
	private WebElement partnerIdFilter;

	@FindBy(id = "org_name_filter")
	private WebElement organisationNameFilter;

	@FindBy(id = "policy_group_filter")
	private WebElement policyGroupFilter;

	@FindBy(id = "policy_name_filter")
	private WebElement policyNameFilter;

	@FindBy(id = "oidc_client_name_filter")
	private WebElement oidcClientNameFilter;

	@FindBy(id = "status_filter_dropdown_btn")
	private WebElement statusFilter;

	@FindBy(id = "apply_filter__btn")
	private WebElement applyFilterButton;

	@FindBy(xpath = "//p[text()='No Results Found']")
	private WebElement noResultFound;

	@FindBy(id = "status_filter_option1")
	private WebElement activatedStatusInFilter;

	@FindBy(id = "status_filter_option2")
	private WebElement deactivatedStatusInFilter;

	@FindBy(xpath = "//button[text()='x']")
	private WebElement filterCloseButton;

	@FindBy(id = "oidc_show_copy_popup_btn1")
	private WebElement oidcClientIdEyeIcon;

	@FindBy(id = "oidc_client_list_action_view1")
	private WebElement actionButton;

	@FindBy(xpath = "//h1[@class='font-bold text-base text-[#333333] break-words']")
	private WebElement policyNameInEyeIconPopup;

	@FindBy(xpath = "//p[@class='text-xs font-bold text-[#717171] text-left' and normalize-space(.)='# pmpui-auth']")
	private WebElement partnerIdInEyeIconPopup;

	@FindBy(xpath = "//h1[text()='OIDC Client ID']")
	private WebElement oidcClientIdLabelInEyeIconPopup;

	@FindBy(xpath = "//button[contains(text(), 'Copied!')]")
	private WebElement copiedInEyeIconPopup;

	@FindBy(id = "orgName_desc_icon")
	private WebElement orgName_desc_icon;

	@FindBy(id = "orgName_asc_icon")
	private WebElement orgName_asc_icon;

	@FindBy(id = "oidc_clients_list_view_btn")
	private WebElement viewButton;

	@FindBy(id = "oidc_clients_list_deactivate_btn")
	private WebElement deactivateButton;

	@FindBy(id = "pagination_card")
	private WebElement pgination;

	@FindBy(id = "sub_title_btn")
	private WebElement listOfOidcClients;

	@FindBy(xpath = "//p[text()='OIDC Client ID']")
	private WebElement oidcClientId;

	@FindBy(xpath = "//p[contains(text(),'Are you sure you want to Deactivate OIDC Client')]")
	private WebElement deactivateOidcClientPopup;

	@FindBy(xpath = "//p[contains(text(),'Are you sure you want to Deactivate OIDC Client')]")
	private WebElement deactivateOidcClientTitle;

	@FindBy(xpath = "//p[contains(text(),'On clicking ‘Confirm’, the OIDC Client ID will be deactivated')]")
	private WebElement confirmDeactivationMessage;

	@FindBy(xpath = "//p[@class='text-base font-bold text-gray-400 truncate']")
	private WebElement deactivatedOidcClientIdElement;

	@FindBy(id = "oidc_client_details_org_name_label")
	private WebElement oidcClientDetailsOrgNameLabel;

	@FindBy(id = "oidc_client_details_org_name_context")
	private WebElement oidcClientDetailsOrgNameContext;

	@FindBy(id = "view_oidc_clients_sub_title_id")
	private WebElement partnerOidcClientPrimaryName;

	@FindBy(id = "view_admin_oidc_clients_sub_title_id")
	private WebElement adminOidcClientPrimaryName;

	@FindBy(id = "oidc_client_details_client_name_multilang_label")
	private WebElement clientNameMultilangLabel;

	@FindBy(id = "oidc_client_client_name_multilang")
	private WebElement clientNameMultilangTable;

	// No product IDs on View Additional Information fields; XPath is used as last resort.
	@FindBy(xpath = "//p[normalize-space()='Forgot Password Banner Required']")
	private WebElement forgotPasswordBannerViewLabel;

	@FindBy(xpath = "//p[normalize-space()='SignUp Banner Required']")
	private WebElement signUpBannerViewLabel;

	@FindBy(xpath = "//p[normalize-space()='Consent Expiry Duration (in Minutes)']")
	private WebElement consentExpiryViewLabel;

	@FindBy(xpath = "//p[normalize-space()='User Info Response Type']")
	private WebElement userInfoResponseTypeViewLabel;

	@FindBy(xpath = "//p[normalize-space()='Purpose Type']")
	private WebElement purposeTypeViewLabel;

	@FindBy(xpath = "//p[normalize-space()='Purpose Title (Multi-language)']")
	private WebElement purposeTitleViewLabel;

	@FindBy(xpath = "//p[normalize-space()='Purpose Subtitle (Multi-language)']")
	private WebElement purposeSubtitleViewLabel;

	@FindBy(xpath = "//p[normalize-space()='Purpose Title (Multi-language)']/following-sibling::div[contains(@class,'border')][1]//table")
	private WebElement purposeTitleTable;

	@FindBy(xpath = "//p[normalize-space()='Purpose Subtitle (Multi-language)']/following-sibling::div[contains(@class,'border')][1]//table")
	private WebElement purposeSubtitleTable;

	@FindBy(xpath = "//p[@class='text-base font-bold text-[#1447B2] truncate']")
	private WebElement activatedOidcClientIdElement;

	@FindBy(xpath = "//div[contains(text(), 'Created On')]")
	private WebElement createdOnLabel;

	@FindBy(xpath = "//p[contains(text(), 'Copied!')]")
	private WebElement copied;

	@FindBy(xpath = "//h3[text()='Primary Information']")
	private WebElement primaryInformationSectionHeader;

	@FindBy(xpath = "//h3[text()='Additional Information']")
	private WebElement additionalInformationSectionHeader;

	@FindBy(id = "forgot_password_banner_toggle")
	private WebElement forgotPasswordBannerToggle;

	@FindBy(id = "signup_banner_toggle")
	private WebElement signUpBannerToggle;

	@FindBy(id = "forgot_password_banner_info")
	private WebElement forgotPasswordBannerInfoIcon;

	@FindBy(id = "forgot_password_banner_info_info_description")
	private WebElement forgotPasswordBannerInfoTooltip;

	@FindBy(id = "consent_expiry_input")
	private WebElement consentExpiryInput;

	@FindBy(id = "user_info_response_type_dropdown_btn")
	private WebElement userInfoResponseTypeDropdown;

	@FindBy(id = "purpose_type_dropdown_btn")
	private WebElement purposeTypeDropdown;

	@FindBy(id = "consent_expiry_info")
	private WebElement consentExpiryInfoIcon;

	@FindBy(id = "consent_expiry_info_info_description")
	private WebElement consentExpiryInfoTooltip;

	@FindBy(id = "user_info_response_type_info")
	private WebElement userInfoResponseTypeInfoIcon;

	@FindBy(id = "user_info_response_type_info_info_description")
	private WebElement userInfoResponseTypeInfoTooltip;

	@FindBy(id = "user_info_response_type_option1")
	private WebElement userInfoResponseTypeOptionJwe;

	@FindBy(id = "user_info_response_type_option2")
	private WebElement userInfoResponseTypeOptionJws;

	@FindBy(id = "purpose_type_option1")
	private WebElement purposeTypeOptionLogin;

	@FindBy(id = "purpose_type_option2")
	private WebElement purposeTypeOptionLink;

	@FindBy(id = "purpose_type_option3")
	private WebElement purposeTypeOptionVerify;

	@FindBy(id = "purpose_title_label")
	private WebElement purposeTitleLabel;

	@FindBy(id = "purpose_subtitle_label")
	private WebElement purposeSubtitleLabel;

	@FindBy(id = "add_purpose_title_language_btn")
	private WebElement addPurposeTitleLanguageButton;

	@FindBy(id = "add_purpose_subtitle_language_btn")
	private WebElement addPurposeSubtitleLanguageButton;

	@FindBy(xpath = "//button[starts-with(@id,'purpose_title_lang_purpose_title_') and contains(@id,'_dropdown_btn')]")
	private WebElement purposeTitleLanguageDropdown;

	@FindBy(xpath = "//button[starts-with(@id,'purpose_subtitle_lang_purpose_subtitle_') and contains(@id,'_dropdown_btn')]")
	private WebElement purposeSubtitleLanguageDropdown;

	@FindBy(xpath = "//button[starts-with(@id,'purpose_title_lang_purpose_title_') and text()='Default']")
	private WebElement purposeTitleLanguageDefaultOption;

	@FindBy(xpath = "//button[starts-with(@id,'purpose_title_lang_purpose_title_') and text()='English']")
	private WebElement purposeTitleLanguageEnglishOption;

	@FindBy(xpath = "//button[starts-with(@id,'purpose_title_lang_purpose_title_') and text()='Français']")
	private WebElement purposeTitleLanguageFrenchOption;

	@FindBy(xpath = "//button[starts-with(@id,'purpose_title_lang_purpose_title_') and text()='العربية']")
	private WebElement purposeTitleLanguageArabicOption;

	@FindBy(id = "add_purpose_title_language_link")
	private WebElement addPurposeTitleLanguageLink;

	@FindBy(css = "input[data-placeholder-id='oidc_client_purpose_title_default_placeholder']")
	private WebElement purposeTitleTextBox;

	@FindBy(css = "input[data-placeholder-id='oidc_client_purpose_subtitle_default_placeholder']")
	private WebElement purposeSubtitleTextBox;

	private static final By PURPOSE_TITLE_ROW_DROPDOWN_BTN_BY = By.xpath(
			"//button[starts-with(@id,'purpose_title_lang_purpose_title_') and contains(@id,'_dropdown_btn')]");

	@FindBy(id = "create_oidc_grant_type_dropdown_btn")
	private WebElement grantTypeDropdown;

	@FindBy(id = "add_client_name_lang_map_entry")
	private WebElement addClientNameLanguageButton;

	@FindBy(id = "add_client_name_lang_map_entry_top")
	private WebElement addClientNameLanguageButtonEditTop;

	@FindBy(id = "add_client_name_lang_map_entry_inline")
	private WebElement addClientNameLanguageButtonEditInline;

	@FindBy(id = "client_name_lang_map_lang_1_dropdown_btn")
	private WebElement clientNameLanguageDropdownRow1;

	@FindBy(id = "client_name_lang_map_lang_2_dropdown_btn")
	private WebElement clientNameLanguageDropdownRow2;

	@FindBy(id = "client_name_lang_map_text_1")
	private WebElement clientNameLanguageInputRow1;

	@FindBy(id = "client_name_lang_map_text_2")
	private WebElement clientNameLanguageInputRow2;

	@FindBy(xpath = "//button[starts-with(@id,'client_name_lang_map_lang_1_option') and text()='English']")
	private WebElement englishLanguageOption;

	@FindBy(xpath = "//button[starts-with(@id,'client_name_lang_map_lang_1_option') and text()='Français']")
	private WebElement frenchLanguageOption;

	@FindBy(xpath = "//button[starts-with(@id,'client_name_lang_map_lang_1_option') and text()='العربية']")
	private WebElement arabicLanguageOption;

	@FindBy(xpath = "//button[starts-with(@id,'client_name_lang_map_lang_2_option') and text()='English']")
	private WebElement englishLanguageOptionRow2;

	@FindBy(xpath = "//button[starts-with(@id,'client_name_lang_map_lang_2_option') and text()='Français']")
	private WebElement frenchLanguageOptionRow2;

	@FindBy(id = "create_oidc_partner_id_label")
	private WebElement partnerIdFieldLabel;

	@FindBy(id = "create_oidc_client_partner_type_label")
	private WebElement partnerTypeFieldLabel;

	@FindBy(id = "create_oidc_client_partner_type_context")
	private WebElement partnerTypeContext;

	@FindBy(id = "create_oidc_client_policy_group_label")
	private WebElement policyGroupFieldLabel;

	@FindBy(id = "create_oidc_client_policy_group_context")
	private WebElement policyGroupContext;

	@FindBy(id = "create_oidc_policy_name_label")
	private WebElement policyNameFieldLabel;

	@FindBy(id = "create_oidc_client_name_label")
	private WebElement oidcClientNameFieldLabel;

	@FindBy(id = "create_oidc_client_public_key_label")
	private WebElement publicKeyFieldLabel;

	@FindBy(id = "create_oidc_logo_url_label")
	private WebElement logoUriFieldLabel;

	@FindBy(id = "create_oidc_redirect_url_label")
	private WebElement redirectUriFieldLabel;

	@FindBy(id = "create_oidc_grant_type_label")
	private WebElement grantTypeFieldLabel;

	@FindBy(xpath = "//tr[@id='oidc_client_list_item1']/td[4]")
	private WebElement firstOidcClientRowName;

	@FindBy(xpath = "//tr[@id='oidc_client_list_item1']/td[5]")
	private WebElement firstAdminOidcClientRowName;

	@FindBy(xpath = "//tr[@id='oidc_client_list_item1']/td[6]")
	private WebElement firstOidcClientRowStatus;

	public OidcClientPage(WebDriver driver) {
		super(driver);
	}

	private static final Logger logger = Logger.getLogger(OidcClientPage.class);

	public boolean isCreateOidcClientDisplayed() {
		return isElementDisplayed(createOidcClient);
	}

	public void clickOnCreateOidcClientButton() {
		click(By.cssSelector("#create_oid_client, #create_oidc_btn"));
	}

	public void selectPartnerIdDropdown() {
		clickOnElement(selectPartneridForOidc);
		clickOnElement(createOidcPartnerIdOption1);
	}

	public boolean isPartnerIdDropdownDisplayed() {
		return isElementDisplayed(selectPartneridForOidc);
	}

	public boolean isPartnerIdDropdownDisplayedQuick() {
		return isElementDisplayedQuick(By.id("create_oidc_partner_id_dropdown_btn"), ABSENCE_CHECK_TIMEOUT);
	}

	public boolean isPolicyNameDropdownDisplayed() {
		return isElementDisplayed(selectPolicyNameForOidc);
	}

	public boolean selectPolicyNameDropdown(String value) {
		clickOnElement(selectPolicyNameForOidc);
		enter(createOidcPolicyNameSearchInput, value);
		try {
			WebElement policyNameOption = driver
					.findElement(By.xpath("//button[starts-with(@id,'create_oidc_policy_name_option') "
							+ "and .//span[normalize-space(text())='" + value + "']]"));
			clickOnElement(policyNameOption);
			return true;
		} catch (NoSuchElementException e) {
			logger.warn("Policy name not found: " + value);
			return false;
		}
	}

	public void enterDeactivePolicyNameInDropdown(String policyNameValue) {
		clickOnElement(selectPolicyNameForOidc);
		enter(createOidcPolicyNameSearchInput, policyNameValue);
	}

	public void enterNameOidcTextBox(String oidcTextBoxValue) {
		enter(EnterNameOidcTextBox, oidcTextBoxValue);
	}

	public void enterPublicKeyTextBox(String value) {
		enter(EnterPublickeyTextBox, value);
	}

	public void enterSecondRedirectUriTextBox(String value) {
		enter(EnterPublickeyTextBoxSecond, value);
	}

	public void enterLogoUrTextBox(String value) {
		enter(enterLogoUriTextBox, value);
	}

	public void enterRedirectUriTextBox(String value) {
		enter(enterRedirectUriTextBox, value);
	}

	public void clickOnSubmitButton() {
		clickOnElement(submitButton);
	}

	public boolean isEnterValidUriForLogoUriTextDisplayed() {
		return isElementDisplayed(enterValidUriForLogoUriText);
	}

	public boolean isEnterValidUriForRedirectUriTextDisplayed() {
		return isElementDisplayed(enterValidUriForRedirectUriText);
	}

	public boolean isAuthorizationCodeTextDisplayed() {
		return isElementDisplayed(authorizationCode);
	}

	public boolean isPartnerIDHeaderTextDisplayed() {
		return isElementDisplayed(partnerIDHeaderText);
	}

	public boolean isPolicyGroupHeaderTextDisplayed() {
		return isElementDisplayed(PolicyGroupHeaderText);
	}

	public boolean isPolicyNameHeaderTextDisplayed() {
		return isElementDisplayed(PolicyNameHeaderText);
	}

	public boolean isOIDCClientNameHeaderTextDisplayed() {
		return isElementDisplayed(OIDCClientNameHeaderText);
	}

	public boolean isCreatedDateHeaderTextDisplayed() {
		return isElementDisplayed(CreatedDateHeaderText);
	}

	public boolean isStatusHeaderTextDisplayed() {
		return isElementDisplayed(StatusHeaderText);
	}

	public boolean isOIDCClientIDHeaderTextDisplayed() {
		return isElementDisplayed(OIDCClientIDHeaderText);
	}

	public boolean isActionHeaderTextDisplayed() {
		return isElementDisplayed(ActionHeaderText);
	}

	public boolean isApiKeyTabDisplayed() {
		return isElementDisplayed(ApiKeyTab);
	}

	public void clickOnApiKeyTab() {
		clickOnElement(ApiKeyTab);
	}

	public void enterCreateOidcPolicyNameSearchInput(String value) {
		enter(createOidcPolicyNameSearchInput, value);
	}

	public boolean isOidcSubmittedSuccessfullyDisplayed() {
		boolean displayed = isElementDisplayed(detailsSubmittedSuccessfully);
		if (!displayed) {
			logSubmitErrorBanner();
		}
		return displayed;
	}

	private void logSubmitErrorBanner() {
		By errorBanner = By.id("create_oidc_client_error_msg");
		try {
			if (isElementDisplayedQuick(errorBanner, ABSENCE_CHECK_TIMEOUT)) {
				WebElement banner = driver.findElement(errorBanner);
				((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", banner);
				LogUtil.error("OIDC client submit was rejected: " + banner.getText());
			} else {
				scrollToStartPage();
				LogUtil.error("OIDC client submit showed no error banner; the API may have returned 401 (session expired)");
			}
		} catch (NoSuchElementException | StaleElementReferenceException e) {
			LogUtil.error("OIDC client submit error banner disappeared before it could be read");
		} finally {
			takeScreenshot();
		}
	}

	public String getConfirmationDescriptionText() {
		return getTextFromLocator(createOidcConfirmationDescription).trim();
	}

	public boolean isActivatedTextDisplayed() {
		return isElementDisplayed(activatedText);
	}

	public void clickConfirmationGoBackButton() {
		clickOnElement(confirmationGoBackButton);
	}

	public void clickOidcShowCopyPopupButton() {
		clickOnElement(oidcShowCopyPopupButton);
	}

	public boolean isOidcDetailsElipsisButtonDisplayed() {
		return isElementDisplayed(oidcDetailsElipsisButton);
	}

	public void clickOidcDetailsElipsisButton() {
		clickOnElement(oidcDetailsElipsisButton);
	}

	public boolean isOidcDetailsViewButtonDisplayed() {
		return isElementDisplayed(oidcDetailsViewButton);
	}

	public void clickOidcClientDetailsBackButton() {
		clickOnElement(oidcClientDetailsBackButton);
	}

	public boolean isOidcDeactiveButtonDisplayed() {
		return isElementDisplayed(oidcDeactiveButton);
	}

	public void clickOnCopyIdButton() {
		clickOnElement(copyIdButton);
	}

	public void clickOnCopyIdCloseButton() {
		clickOnElement(copyIdCloseButton);
	}

	public void clickOnOidcEditButton() {
		clickOnElement(oidcEditButton);
	}

	public void clickOnoidcEditAddNewRedirectUrl() {
		clickOnElement(oidcEditAddNewRedirectUrl);
	}

	public boolean isModifiedSuccessfullTextMessageDisplayed() {
		return isElementDisplayed(ModifiedSuccessfullTextMessage);
	}

	public boolean isPartnerIdDescIconDisplayed() {
		return isElementDisplayed(partnerIdDescIcon);
	}

	public boolean isPartnerIdAscIconDisplayed() {
		return isElementDisplayed(partnerId_asc_icon);
	}

	public boolean isOidcClientNameDescIconDisplayed() {
		return isElementDisplayed(oidcClientName_desc_icon);
	}

	public boolean isOidcClientNameAscIconDisplayed() {
		return isElementDisplayed(oidcClientName_asc_icon);
	}

	public boolean isPolicyGroupNameDescIconDisplayed() {
		return isElementDisplayed(policyGroupName_desc_icon);
	}

	public boolean isPolicyGroupNameAscIconDisplayed() {
		return isElementDisplayed(policyGroupName_asc_icon);
	}

	public boolean isPolicyNameDescIconDisplayed() {
		return isElementDisplayed(policyName_desc_icon);
	}

	public boolean isPolicyNameAscIconDisplayed() {
		return isElementDisplayed(policyName_asc_icon);
	}

	public boolean isCreatedDateTimeDescIconDisplayed() {
		return isElementDisplayed(createdDateTime_desc_icon);
	}

	public boolean isCreatedDateTimeAscIconDisplayed() {
		return isElementDisplayed(createdDateTime_asc_icon);
	}

	public boolean isStatusDescIconDisplayed() {
		return isElementDisplayed(status_desc_icon);
	}

	public boolean isStatusAscIconDisplayed() {
		return isElementDisplayed(status_asc_icon);
	}

	public boolean isFilterButtonEnabled() {
		return isElementEnabled(filterButton);
	}

	public boolean isFilterButtonEnabledQuick() {
		return isElementDisplayedQuick(By.id("filter_btn"), ABSENCE_CHECK_TIMEOUT) && filterButton.isEnabled();
	}

	public void clickOnFilterButton() {
		clickOnElement(filterButton);
	}

	public void clickOnOidcPartnerIdFilter() {
		clickOnElement(oidcSelectPartnerIdFilter);
		clickOnElement(oidcSelectPartnerIdFilterOption1);
	}

	public void clickOnOidcSelectPolicyGroupFilter() {
		clickOnElement(oidcSelectPolicyGroupFilter);
		clickOnElement(oidcSelectPolicyGroupFilterOption1);
	}

	public void clickOnOidcSelectPolicyNameFilter() {
		clickOnElement(oidcSelectPolicyNameFilter);
		clickOnElement(oidcSelectPolicyNameFilterOption1);
	}

	public void clickOnOidcSelectClientNameFilter() {
		clickOnElement(oidcSelectClientNameFilter);
		clickOnElement(oidcSelectClientNameFilterOption1);
	}

	public void selectActivatedStatusInFilter() {
		clickOnElement(oidcSelectStatusFilter);
		clickOnElement(oidcActivatedStatusFilter);
	}

	public boolean isfilterResetButtonDisplayed() {
		return isElementDisplayed(filterResetButton);
	}

	public boolean isfilterResetButtonEnabled() {
		return isElementEnabled(filterResetButton);
	}

	public boolean isfilterResetButtonEnabledQuick() {
		return isElementDisplayedQuick(By.id("filter_reset_btn"),
				ABSENCE_CHECK_TIMEOUT) && filterResetButton.isEnabled();
	}

	public void clickOnFilterResetButton() {
		clickOnElement(filterResetButton);
	}

	public void clickOnOidcEditSubmitButton() {
		clickOnElement(oidcEditSubmitButton);
	}

	public boolean isUserIdDoesNotExistsPopupDisplayed() {
		return isElementDisplayed(userIdDoesNotExistsPopup);
	}

	public boolean isNoDataAvailableTextDisplayed() {
		return isElementDisplayed(noDataAvailableText);
	}

	public void clickOnPartnerIdDropdown() {
		clickOnElement(selectPartneridForOidc);
	}

	public void clickOnAddNewRedirectUrlButton() {
		clickOnElement(addNewRedirectUrl);
	}

	public void entercreateOidcRedirectUrl2(String value) {
		enter(createOidcRedirectUrl2, value);
	}

	public void entercreateOidcRedirectUrl3(String value) {
		enter(createOidcRedirectUrl3, value);
	}

	public void entercreateOidcRedirectUrl4(String value) {
		enter(createOidcRedirectUrl4, value);
	}

	public void entercreateOidcRedirectUrl5(String value) {
		enter(createOidcRedirectUrl5, value);
	}

	public void clickOnCreateOidcClearForm() {
		clickOnElement(createOidcClearForm);
	}

	public boolean isCreateOidcRedirectUrl5Displayed() {
		return isElementDisplayed(createOidcRedirectUrl5);
	}

	public boolean isCreateOidcRedirectUrl5DisplayedQuick() {
		return isElementDisplayedQuick(By.id("create_oidc_redirect_url5"), ABSENCE_CHECK_TIMEOUT);
	}

	public boolean isCreateOidcCancelButtonDisplayed() {
		return isElementDisplayed(createOidcCancelButton);
	}

	public boolean isHomeButtonDisplayed() {
		return isElementDisplayed(homeButton);
	}

	public void navigateBackDefaultButton() {
		driver.navigate().back();
	}

	public void navigateRefreshDefaultButton() {
		driver.navigate().refresh();
	}

	public boolean isBrowserBackConfirmationPopupDisplayed() {
		return isElementDisplayed(browserConfirmationPopup);
	}

	public boolean isBrowserBackProceedButtonAvailable() {
		return isElementDisplayed(browserConfirmationPopupProceedBtn);
	}

	public void clickOnBrowserConfirmationPopupProceedBtn() {
		clickOnElement(browserConfirmationPopupProceedBtn);
	}

	public boolean isBrowserBackCancelButtonAvailable() {
		return isElementDisplayed(browserConfirmationPopupCancelBtn);
	}

	public void clickOnBrowserConfirmationPopupCancelBtn() {
		clickOnElement(browserConfirmationPopupCancelBtn);
	}

	public void clickOnTitleBackButton() {
		clickOnElement(backicon);
	}

	public boolean isEditSecondRedirectUriTextBoxDisplayed() {
		return isElementDisplayed(EnterPublickeyTextBoxSecond);
	}

	public boolean isSecondRedirectUriTextBoxDisplayed() {
		return isElementDisplayed(createOidcRedirectUrl2);
	}

	public void clickOnRedirectUriAddNew() {
		clickOnElement(redirectUriAddNew);
	}

	public void clickOnRedirectUri2Delete() {
		clickOnElement(RedirectUri2Delete);
	}

	public boolean isRedirectUri2TextBoxDisplayed() {
		return isElementDisplayed(RedirectUri2);
	}

	public boolean isRedirectUri2TextBoxDisplayedQuick() {
		return isElementDisplayedQuick(By.id("create_oidc_redirect_url2"), ABSENCE_CHECK_TIMEOUT);
	}

	public void clickOnClearFormButton() {
		clickOnElement(clearForm);
	}

	public boolean isLogoUriempty() {
		return isElementDisplayed(enterLogoUriTextBoxEmpty);
	}

	public boolean isOidcClientTabDisplayed() {
		return isElementDisplayed(oidcClientTab);
	}

	public boolean isPublicKeyFormatErrorDisplayed() {
		return isElementDisplayed(publicKeyFormatErrorDisplayed);
	}

	public boolean isInvalidLogoUriErrorDisplayed() {
		return isElementDisplayed(invalidLogoUriErrorDisplayed);
	}

	public boolean isInvalidRedirectUriErrorDisplayed() {
		return isElementDisplayed(invalidRedirectUriErrorDisplayed);
	}

	public boolean isThirdRedirectUriTextBoxDisplayed() {
		return isElementDisplayed(createOidcRedirectUrl3);
	}

	public boolean isFourthRedirectUriTextBoxDisplayed() {
		return isElementDisplayed(createOidcRedirectUrl4);
	}

	public boolean isFifthRedirectUriTextBoxDisplayed() {
		return isElementDisplayed(createOidcRedirectUrl5);
	}

	public void clickOnOidcDeactivateButton() {
		clickOnElement(oidcDeactivateButton);
	}

	public boolean isdeactivateOidcPopupDisplayed() {
		return isElementDisplayed(deactivateOidcPopup);
	}

	public boolean isDeactivateOidcInfoMessageDisplayed() {
		return isElementDisplayed(deactivateOidcInfoMessage);
	}

	public boolean isDeactivateCancelButtonAvailable() {
		return isElementDisplayed(deactivateCancelButton);
	}

	public boolean isDeactivateSubmitButtonAvailable() {
		return isElementDisplayed(deactivateSubmitButton);
	}

	public boolean isStatusDeavtivatedDisplayed() {
		return isElementDisplayed(deactivatedStatus);
	}

	public void clickOnDeactivateCancelButton() {
		clickOnElement(deactivateCancelButton);
	}

	public void clickOnDeactivateSubmitButtonButton() {
		clickOnElement(deactivateSubmitButton);
	}

	public boolean isDeactivatedEyeIconDisplayed() {
		return isElementDisplayed(deactivatedEyeIcon);
	}

	public void clickOnDeactivatedEyeIcon() {
		clickOnElement(deactivatedEyeIcon);
	}

	public boolean iscopyIdButtonDisplayed() {
		return isElementDisplayed(copyIdButton);
	}

	public boolean iscopyIdButtonDisplayedQuick() {
		return isElementDisplayedQuick(By.id("copy_id_btn"), ABSENCE_CHECK_TIMEOUT);
	}

	public void clickOnDeactivatedOidcActionButton() {
		clickOnElement(deactivatedOidcActionButton);
	}

	public void clickOnDeactivatedOidcRow() {
		clickOnElement(oidcClientItem1);
	}

	public boolean isOidcClientDetailsPageDisplayed() {
		return isElementDisplayed(oidcClientTitle);
	}

	public boolean isOidcClientDetailsPageDisplayedQuick() {
		return isElementDisplayedQuick(By.xpath("//h1[text()='View OIDC Client Details']"), ABSENCE_CHECK_TIMEOUT);
	}

	public void clickOnOidcDetailsViewButton() {
		clickOnElement(oidcDetailsViewButton);
	}

	public boolean isOidcDetailsPageStatusDeactivatedDisplayed() {
		return isElementDisplayed(OidcDetailsPageStatusDeactivated);
	}

	public boolean isOidcDeactivateButtonDisplayed() {
		return isElementDisplayed(oidcDeactivateButton);
	}

	public boolean isOidcEditButtonDisplayed() {
		return isElementDisplayed(oidcEditButton);
	}

	public boolean isOidcClientDetailsPartnerIdLabelDisplayed() {
		return isElementDisplayed(oidcClientDetailsPartnerIdLabel);
	}

	public boolean isOidcClientDetailsPartnerIdContextDisplayed() {
		return isElementDisplayed(oidcClientDetailsPartnerIdContext);
	}

	public boolean isOidcClientDetailsPolicyGroupLabelDisplayed() {
		return isElementDisplayed(oidcClientDetailsPolicyGroupLabel);
	}

	public boolean isOidcClientDetailsPolicyGroupNameContextDisplayed() {
		return isElementDisplayed(oidcClientDetailsPolicyGroupNameContext);
	}

	public boolean isOidcClientDetailsPolicyNameLabelDisplayed() {
		return isElementDisplayed(oidcClientDetailsPolicyNameLabel);
	}

	public boolean isOidcClientDetailsPolicyNameContextDisplayed() {
		return isElementDisplayed(oidcClientDetailsPolicyNameContext);
	}

	public boolean isOidcClientDetailsPolicyGoupDescriptionLabelDisplayed() {
		return isElementDisplayed(oidcClientDetailsPolicyGoupDescriptionLabel);
	}

	public boolean isOidcClientDetailsPolicyGroupDescriptionContextDisplayed() {
		return isElementDisplayed(oidcClientDetailsPolicyGroupDescriptionContext);
	}

	public boolean isOidcClientDetailsPolicyNameDescriptionLabelDisplayed() {
		return isElementDisplayed(oidcClientDetailsPolicyNameDescriptionLabel);
	}

	public boolean isOidcClientDetailsPolicyDescriptionContextDisplayed() {
		return isElementDisplayed(oidcClientDetailsPolicyDescriptionContext);
	}

	public boolean isOidcClientDetailsPartnerTypeLabelDisplayed() {
		return isElementDisplayed(oidcClientDetailsPartnerTypeLabel);
	}

	public boolean isOidcClientDetailsPartnerTypeContextDisplayed() {
		return isElementDisplayed(oidcClientDetailsPartnerTypeContext);
	}

	public boolean isOidcClientDetailsPublicKeyLabelDisplayed() {
		return isElementDisplayed(oidcClientDetailsPublicKeyLabel);
	}

	public boolean isOidcClientDetailsPublicKeyContextDisplayed() {
		return isElementDisplayed(oidcClientDetailsPublicKeyContext);
	}

	public boolean isOidcClientDetailsLogoUriLabelDisplayed() {
		return isElementDisplayed(oidcClientDetailsLogoUriLabel);
	}

	public boolean isOidcClientDetailsLogoUriContextDisplayed() {
		return isElementDisplayed(oidcClientDetailsLogoUriContext);
	}

	public boolean isOidcClientDetailsRedirectUrisLabelDisplayed() {
		return isElementDisplayed(oidcClientDetailsRedirectUrisLabel);
	}

	public boolean isOidcClientDetailsRedirectUrisContextDisplayed() {
		return isElementDisplayed(oidcClientDetailsRedirectUrisContext);
	}

	public boolean isOidcClientDetailsGrantTypesLabelDisplayed() {
		return isElementDisplayed(oidcClientDetailsGrantTypesLabel);
	}

	public boolean isOidcClientDetailsGrantTypesContextDisplayed() {
		return isElementDisplayed(oidcClientDetailsGrantTypesContext);
	}

	public boolean isOidcClientDetailsActivatedStatusDisplayed() {
		return isElementDisplayed(activatedStatus);
	}

	public boolean isCreatedDateDisplayed() {
		WebElement createdDate = driver
				.findElement(By.xpath("//div[text()='Created On " + PmpTestUtil.todayDateWithoutZeroPadder + "']"));
		return isElementDisplayed(createdDate);
	}

	public boolean isOidcClientDetailsCopyIdDisplayed() {
		return isElementDisplayed(oidcClientDetailsCopyId);
	}

	public void clickOnOidcClientDetailsCopyId() {
		clickOnElement(oidcClientDetailsCopyId);
	}

	public boolean isOidcClientDetailsBackButtonDisplayed() {
		return isElementDisplayed(oidcClientDetailsBackButton);
	}

	public boolean isOidcClientNameLabelDisplayed() {
		return isElementDisplayed(oidcClientNameLabel);
	}

	public boolean isOidcClientNameContextDisplayed() {
		return isElementDisplayed(oidcClientNameContext);
	}

	public boolean isSubTitleOfTabularViewDisplayed() {
		return isElementDisplayed(subTitleOfTabularView);
	}

	public boolean isPartnerIdHeaderDisplayed() {
		return isElementDisplayed(partnerIdColumnHeader);
	}

	public boolean isOrganisationHeaderDisplayed() {
		return isElementDisplayed(organisationColumnHeader);
	}

	public boolean isPolicyGroupHeaderDisplayed() {
		return isElementDisplayed(policyGroupColumnHeader);
	}

	public boolean isPolicyNameHeaderDisplayed() {
		return isElementDisplayed(policyNameColumnHeader);
	}

	public boolean isOidcClientNameHeaderwDisplayed() {
		return isElementDisplayed(oidcClientNameColumnHeader);
	}

	public boolean isCreationDateHeaderDisplayed() {
		return isElementDisplayed(creationDateColumnHeader);
	}

	public boolean isStatusHeaderDisplayed() {
		return isElementDisplayed(statusColumnHeader);
	}

	public boolean isOidcClientIdHeaderDisplayed() {
		return isElementDisplayed(oidcClientIdColumnHeader);
	}

	public boolean isActionHeaderDisplayed() {
		return isElementDisplayed(actionColumnHeader);
	}

	public boolean isPartnerIdFilterHeaderDisplayed() {
		return isElementDisplayed(partnerIdFilterHeader);
	}

	public boolean isOrganisationFilterHeaderDisplayed() {
		return isElementDisplayed(organisationFilterHeader);
	}

	public boolean isPolicyGroupFilterHeaderDisplayed() {
		return isElementDisplayed(policyGroupFilterHeader);
	}

	public boolean isPolicyNameFilterHeaderDisplayed() {
		return isElementDisplayed(policyNameFilterHeader);
	}

	public boolean isOidcClientNameFilterHeaderDisplayed() {
		return isElementDisplayed(oidcClientNameFilterHeader);
	}

	public boolean isStatusFilterHeaderDisplayed() {
		return isElementDisplayed(statusFilterHeader);
	}

	public boolean isPartnerIdPlaceHolderDisplayed() {
		return isElementDisplayed(partnerIdPlaceHolder);
	}

	public boolean isOrganisationPlaceHolderDisplayed() {
		return isElementDisplayed(organisationPlaceHolder);
	}

	public boolean isPolicyGroupPlaceHolderDisplayed() {
		return isElementDisplayed(policyGroupPlaceHolder);
	}

	public boolean isPolicyNamePlaceHolderDisplayed() {
		return isElementDisplayed(policyNamePlaceHolder);
	}

	public boolean isOidcClientNamePlaceHolderDisplayed() {
		return isElementDisplayed(oidcClientNamePlaceHolder);
	}

	public boolean isStatusPlaceHolderDisplayed() {
		return isElementDisplayed(statusPlaceHolder);
	}

	public void enterInvalidOidcClientNameInFilter(String value) {
		enter(oidcClientNameFilter, value);
	}

	public void enterValidOidcClientNameInFilter(String value) {
		enter(oidcClientNameFilter, value);
	}

	public void enterPartnerIdInFilter(String value) {
		enter(partnerIdFilter, value);
	}

	public void enterPolicyGroupInFilter(String value) {
		enter(policyGroupFilter, value);
	}

	public boolean isApplyFilterButtonEnabled() {
		return isElementEnabled(applyFilterButton);
	}

	public boolean isApplyFilterButtonEnabledQuick() {
		return isElementDisplayedQuick(By.id("apply_filter__btn"),
				ABSENCE_CHECK_TIMEOUT) && applyFilterButton.isEnabled();
	}

	public void clickOnApplyFilterButton() {
		clickOnElement(applyFilterButton);
	}

	public boolean isNoResultFoundDisplayed() {
		return isElementDisplayed(noResultFound);
	}

	public void clickOnStatusFilter() {
		clickOnElement(statusFilter);
	}

	public boolean isActivatedStatusInFilterDisplayed() {
		return isElementDisplayed(activatedStatusInFilter);
	}

	public boolean isDeactivatedStatusInFilterDisplayed() {
		return isElementDisplayed(deactivatedStatusInFilter);
	}

	public void clickOnDeactivatedStatusInFilter() {
		clickOnElement(deactivatedStatusInFilter);
	}

	public void clickOnActivatedStatusInFilter() {
		clickOnElement(activatedStatusInFilter);
	}

	public void clickOnFilterCloseButton() {
		clickOnElement(filterCloseButton);
	}

	public void clickOnActivatedOidcClient() {
		clickOnElement(oidcClientItem1);
	}

	public boolean isOidcClientIdEyeIconDisplayed() {
		return isElementDisplayed(oidcClientIdEyeIcon);
	}

	public void clickOnOidcClientIdEyeIcon() {
		clickOnElement(oidcClientIdEyeIcon);
	}

	public boolean isPolicyNameAsTitleDisplayed() {
		return isElementDisplayed(policyNameInEyeIconPopup);
	}

	public boolean isPartnerIdAsSubTitleDisplayed() {
		return isElementDisplayed(partnerIdInEyeIconPopup);
	}

	public boolean isOidcClientIdLabelInEyeIconPopupDisplayed() {
		return isElementDisplayed(oidcClientIdLabelInEyeIconPopup);
	}

	public boolean isCopyIdCloseButtonDisplayed() {
		return isElementDisplayed(copyIdCloseButton);
	}

	public boolean isOrgNameDescIconDisplayed() {
		return isElementDisplayed(orgName_desc_icon);
	}

	public boolean isOrgNameAscIconDisplayed() {
		return isElementDisplayed(orgName_asc_icon);
	}

	public void clickOnPartnerIdDescIcon() {
		clickOnElement(partnerIdDescIcon);
	}

	public void clickOnPartnerIdAscIcon() {
		clickOnElement(partnerId_asc_icon);
	}

	public void clickOnPolicyGroupNameDescIcon() {
		clickOnElement(policyGroupName_desc_icon);
	}

	public void clickOnPolicyGroupNameAscIcon() {
		clickOnElement(policyGroupName_asc_icon);
	}

	public void clickOnPolicyNameDescIcon() {
		clickOnElement(policyName_desc_icon);
	}

	public void clickOnPolicyNameAscIcon() {
		clickOnElement(policyName_asc_icon);
	}

	public void clickOnCreatedDateTimeDescIcon() {
		clickOnElement(createdDateTime_desc_icon);
	}

	public void clickOnCreatedDateTimeAscIcon() {
		clickOnElement(createdDateTime_asc_icon);
	}

	public void clickOnStatusDescIcon() {
		clickOnElement(status_desc_icon);
	}

	public void clickOnStatusAscIcon() {
		clickOnElement(status_asc_icon);
	}

	public void clickOnOrgNameDescIcon() {
		clickOnElement(orgName_desc_icon);
	}

	public void clickOnOrgNameAscIcon() {
		clickOnElement(orgName_asc_icon);
	}

	public void clickOnActionButton() {
		clickOnElement(actionButton);
	}

	public boolean isViewButtonEnabled() {
		return isElementEnabled(viewButton);
	}

	public boolean isDeactivateButtonEnabled() {
		return isElementEnabled(deactivateButton);
	}

	public boolean isPaginationDisplayed() {
		return isElementDisplayed(pgination);
	}

	public void clickOnViewButton() {
		clickOnElement(viewButton);
	}

	public boolean isViewOidcClientDetailsPageTitleDisplayed() {
		return isElementDisplayed(oidcClientTitle);
	}

	public boolean isListOfOidcClientsDisplayed() {
		return isElementDisplayed(listOfOidcClients);
	}

	public boolean isOidcClientIdLabelDisplayed() {
		return isElementDisplayed(oidcClientId);
	}

	public void clickOnDeactivateButton() {
		clickOnElement(deactivateButton);
	}

	public boolean isDeactivateOidcClientPopupDisplayed() {
		return isElementDisplayed(deactivateOidcClientPopup);
	}

	public boolean isDeactivateOidcClientPopupDisplayedQuick() {
		return isElementDisplayedQuick(By.xpath("//p[contains(text(),'Are you sure you want to Deactivate OIDC Client')]"),
				ABSENCE_CHECK_TIMEOUT);
	}

	public boolean isDeactivateOidcClientTitleDisplayed() {
		return isElementDisplayed(deactivateOidcClientTitle);
	}

	public boolean isDeactivateOidcClientSubtitleDisplayed() {
		return isElementDisplayed(confirmDeactivationMessage);
	}

	public void selectDeactivatedStatusInFilter() {
		clickOnElement(oidcSelectStatusFilter);
		clickOnElement(deactivatedStatusInFilter);
	}

	public boolean isDeactivatedOidcClientIdElementDisplayed() {
		return isElementDisplayed(deactivatedOidcClientIdElement);
	}

	public boolean isActivatedOidcClientIdElementDisplayed() {
		return isElementDisplayed(activatedOidcClientIdElement);
	}

	public boolean isOidcClientDetailsOrgNameLabelDisplayed() {
		return isElementDisplayed(oidcClientDetailsOrgNameLabel);
	}

	public boolean isOidcClientDetailsOrgNameContextDisplayed() {
		return isElementDisplayed(oidcClientDetailsOrgNameContext);
	}

	public boolean isCreatedOnLabelDisplayed() {
		return isElementDisplayed(createdOnLabel);
	}

	public boolean isCopiedTextDisplayed() {
		return isElementDisplayed(copied);
	}

	public boolean isCopiedTextDisplayedQuick() {
		return isElementDisplayedQuick(By.xpath("//p[contains(text(), 'Copied!')]"), ABSENCE_CHECK_TIMEOUT);
	}

	public void selectDeactivateStatusInFilter() {
		clickOnElement(statusFilter);
		clickOnElement(deactivatedStatusInFilter);
	}

	public boolean isPrimaryInformationSectionDisplayed() {
		return isElementDisplayed(primaryInformationSectionHeader);
	}

	public void clickOnPrimaryInformationSectionHeader() {
		clickOnElement(primaryInformationSectionHeader);
	}

	public boolean isAdditionalInformationSectionDisplayed() {
		return isElementDisplayed(additionalInformationSectionHeader);
	}

	public void clickOnAdditionalInformationSectionHeader() {
		clickOnElement(additionalInformationSectionHeader);
	}

	public void clickOnForgotPasswordBannerToggle() {
		clickOnElement(forgotPasswordBannerToggle);
	}

	public void clickOnSignUpBannerToggle() {
		clickOnElement(signUpBannerToggle);
	}

	public void enterConsentExpiryDuration(String value) {
		enter(consentExpiryInput, value);
	}

	public String getConsentExpiryValue() {
		return getTextFromAttribute(consentExpiryInput, "value");
	}

	public void clickOnConsentExpiryInfoIcon() {
		clickOnElement(consentExpiryInfoIcon);
	}

	public String getConsentExpiryInfoTooltipText() {
		return getTextFromLocator(consentExpiryInfoTooltip).trim();
	}

	public boolean isUserInfoResponseTypeDropdownDisplayed() {
		return isElementDisplayed(userInfoResponseTypeDropdown);
	}

	public boolean isUserInfoResponseTypeDropdownDisplayedQuick() {
		return isElementDisplayedQuick(By.id("user_info_response_type_dropdown_btn"), ABSENCE_CHECK_TIMEOUT);
	}

	public String getUserInfoResponseTypeDropdownPlaceholder() {
		return getTextFromLocator(userInfoResponseTypeDropdown).trim();
	}

	public void clickOnUserInfoResponseTypeDropdown() {
		clickOnElement(userInfoResponseTypeDropdown);
	}

	public boolean isJweOptionDisplayed() {
		return isElementDisplayed(userInfoResponseTypeOptionJwe);
	}

	public boolean isJwsOptionDisplayed() {
		return isElementDisplayed(userInfoResponseTypeOptionJws);
	}

	public void clickOnUserInfoResponseTypeInfoIcon() {
		clickOnElement(userInfoResponseTypeInfoIcon);
	}

	public String getUserInfoResponseTypeInfoTooltipText() {
		return getTextFromLocator(userInfoResponseTypeInfoTooltip).trim();
	}

	public boolean isPurposeTypeDropdownDisplayed() {
		return isElementDisplayed(purposeTypeDropdown);
	}

	public String getPurposeTypeDropdownPlaceholder() {
		return getTextFromLocator(purposeTypeDropdown).trim();
	}

	public void clickOnPurposeTypeDropdown() {
		clickOnElement(purposeTypeDropdown);
	}

	public boolean isLoginPurposeOptionDisplayed() {
		return isElementDisplayed(purposeTypeOptionLogin);
	}

	public boolean isLinkPurposeOptionDisplayed() {
		return isElementDisplayed(purposeTypeOptionLink);
	}

	public boolean isVerifyPurposeOptionDisplayed() {
		return isElementDisplayed(purposeTypeOptionVerify);
	}

	public void clickOnLoginPurposeOption() {
		clickOnElement(purposeTypeOptionLogin);
	}

	public void clickOnVerifyPurposeOption() {
		clickOnElement(purposeTypeOptionVerify);
	}

	public void clickOnLinkPurposeOption() {
		clickOnElement(purposeTypeOptionLink);
	}

	public boolean isPurposeTitleLabelDisplayed() {
		return isElementDisplayed(purposeTitleLabel);
	}

	public boolean isPurposeTitleLabelDisplayedQuick() {
		return isElementDisplayedQuick(By.id("purpose_title_label"), ABSENCE_CHECK_TIMEOUT);
	}

	public boolean isPurposeSubtitleLabelDisplayed() {
		return isElementDisplayed(purposeSubtitleLabel);
	}

	public boolean isPurposeSubtitleLabelDisplayedQuick() {
		return isElementDisplayedQuick(By.id("purpose_subtitle_label"), ABSENCE_CHECK_TIMEOUT);
	}

	public void clickOnAddPurposeTitleLanguageButton() {
		clickOnElement(addPurposeTitleLanguageButton);
	}

	public void clickOnAddPurposeSubtitleLanguageButton() {
		clickOnElement(addPurposeSubtitleLanguageButton);
	}

	public boolean isPurposeTitleLanguageDropdownDisplayed() {
		return isElementDisplayed(purposeTitleLanguageDropdown);
	}

	public boolean isPurposeTitleLanguageDropdownDisplayedQuick() {
		return isElementDisplayedQuick(By.xpath("//button[starts-with(@id,'purpose_title_lang_purpose_title_') and contains(@id,'_dropdown_btn')]"),
				ABSENCE_CHECK_TIMEOUT);
	}

	public boolean isPurposeSubtitleLanguageDropdownDisplayed() {
		return isElementDisplayed(purposeSubtitleLanguageDropdown);
	}

	public boolean isPurposeSubtitleLanguageDropdownDisplayedQuick() {
		return isElementDisplayedQuick(By.xpath("//button[starts-with(@id,'purpose_subtitle_lang_purpose_subtitle_') and contains(@id,'_dropdown_btn')]"),
				ABSENCE_CHECK_TIMEOUT);
	}

	public void clickOnPurposeTitleLanguageDropdown() {
		clickOnElement(purposeTitleLanguageDropdown);
	}

	public boolean isPurposeTitleLanguageDefaultOptionDisplayed() {
		return isElementDisplayed(purposeTitleLanguageDefaultOption);
	}

	public boolean isPurposeTitleLanguageDefaultOptionDisplayedQuick() {
		return isElementDisplayedQuick(By.xpath("//button[starts-with(@id,'purpose_title_lang_purpose_title_') and text()='Default']"),
				ABSENCE_CHECK_TIMEOUT);
	}

	public boolean isPurposeTitleLanguageEnglishOptionDisplayed() {
		return isElementDisplayed(purposeTitleLanguageEnglishOption);
	}

	public boolean isPurposeTitleLanguageFrenchOptionDisplayed() {
		return isElementDisplayed(purposeTitleLanguageFrenchOption);
	}

	public boolean isPurposeTitleLanguageArabicOptionDisplayed() {
		return isElementDisplayed(purposeTitleLanguageArabicOption);
	}

	public void clickOnAddPurposeTitleLanguageLink() {
		clickOnElement(addPurposeTitleLanguageLink);
	}

	public void clickOnPurposeTitleRow2LanguageDropdown() {
		new WebDriverWait(driver, Duration.ofSeconds(ConfigManager.getTimeout()))
				.until(ExpectedConditions.numberOfElementsToBeMoreThan(PURPOSE_TITLE_ROW_DROPDOWN_BTN_BY, 1));
		clickOnElement(driver.findElements(PURPOSE_TITLE_ROW_DROPDOWN_BTN_BY).get(1));
	}

	public boolean isPurposeTitleTextBoxDisplayed() {
		return isElementDisplayed(purposeTitleTextBox);
	}

	public boolean isPurposeSubtitleTextBoxDisplayed() {
		return isElementDisplayed(purposeSubtitleTextBox);
	}

	public String getPurposeTitleTextBoxPlaceholder() {
		return getTextFromAttribute(purposeTitleTextBox, "placeholder");
	}

	public String getPurposeSubtitleTextBoxPlaceholder() {
		return getTextFromAttribute(purposeSubtitleTextBox, "placeholder");
	}

	public void enterPurposeTitleText(String value) {
		enter(purposeTitleTextBox, value);
	}

	public void enterPurposeSubtitleText(String value) {
		enter(purposeSubtitleTextBox, value);
	}

	public boolean isSubmitButtonEnabled() {
		return isElementEnabled(submitButton);
	}

	public boolean isSubmitButtonEnabledQuick() {
		return isElementDisplayedQuick(By.id("create_oidc_submit_btn"),
				ABSENCE_CHECK_TIMEOUT) && submitButton.isEnabled();
	}

	public boolean isPartnerIdFieldLabelDisplayed() {
		return isElementDisplayed(partnerIdFieldLabel);
	}

	public boolean isPartnerTypeFieldDisplayed() {
		return isElementDisplayed(partnerTypeFieldLabel) && isElementDisplayed(partnerTypeContext);
	}

	public String getPartnerTypeContextText() {
		return getTextFromLocator(partnerTypeContext).trim();
	}

	public boolean isPartnerTypeContextDisabled() {
		return isElementDisabled(partnerTypeContext);
	}

	public boolean isPolicyGroupFieldDisplayed() {
		return isElementDisplayed(policyGroupFieldLabel) && isElementDisplayed(policyGroupContext);
	}

	public String getPolicyGroupContextText() {
		return getTextFromLocator(policyGroupContext).trim();
	}

	public boolean isPolicyGroupContextDisabled() {
		return isElementDisabled(policyGroupContext);
	}

	public boolean isPolicyNameFieldLabelDisplayed() {
		return isElementDisplayed(policyNameFieldLabel);
	}

	public boolean isOidcClientNameFieldLabelDisplayed() {
		return isElementDisplayed(oidcClientNameFieldLabel);
	}

	public boolean isPublicKeyFieldLabelDisplayed() {
		return isElementDisplayed(publicKeyFieldLabel);
	}

	public boolean isLogoUriFieldLabelDisplayed() {
		return isElementDisplayed(logoUriFieldLabel);
	}

	public boolean isRedirectUriFieldLabelDisplayed() {
		return isElementDisplayed(redirectUriFieldLabel);
	}

	public boolean isGrantTypeFieldLabelDisplayed() {
		return isElementDisplayed(grantTypeFieldLabel);
	}

	public String getFirstOidcClientRowName() {
		return getTextFromLocator(firstOidcClientRowName).trim();
	}

	public boolean waitForFirstOidcClientRowName(String expectedName) {
		return waitForElementText(firstOidcClientRowName, expectedName);
	}

	public String getFirstAdminOidcClientRowName() {
		return getTextFromLocator(firstAdminOidcClientRowName).trim();
	}

	public boolean waitForFirstAdminOidcClientRowName(String expectedName) {
		return waitForElementText(firstAdminOidcClientRowName, expectedName);
	}

	// Partner view: the OIDC client name filter is a dropdown (the admin view has a text box instead).
	public void selectOidcClientNameInFilter(String clientName) {
		try {
			dropdown(oidcSelectClientNameFilter, clientName);
		} catch (IOException e) {
			throw new RuntimeException("Could not select OIDC client name in filter: " + clientName, e);
		}
	}

	public String getFirstOidcClientRowStatus() {
		return getTextFromLocator(firstOidcClientRowStatus).trim();
	}

	public void clickOnGrantTypeDropdown() {
		clickOnElement(grantTypeDropdown);
	}

	public void clickOnAddClientNameLanguageButton() {
		if (isElementDisplayedQuick(By.id("add_client_name_lang_map_entry_top"), ABSENCE_CHECK_TIMEOUT)) {
			clickOnElement(addClientNameLanguageButtonEditTop);
		} else if (isElementDisplayedQuick(By.id("add_client_name_lang_map_entry_inline"), ABSENCE_CHECK_TIMEOUT)) {
			clickOnElement(addClientNameLanguageButtonEditInline);
		} else {
			clickOnElement(addClientNameLanguageButton);
		}
	}

	public void clickOnClientNameLanguageDropdownRow1() {
		clickOnElement(clientNameLanguageDropdownRow1);
	}

	public void clickOnClientNameLanguageDropdownRow2() {
		clickOnElement(clientNameLanguageDropdownRow2);
	}

	public boolean isEnglishLanguageOptionDisplayed() {
		return isElementDisplayed(englishLanguageOption);
	}

	public boolean isFrenchLanguageOptionDisplayed() {
		return isElementDisplayed(frenchLanguageOption);
	}

	public boolean isArabicLanguageOptionDisplayed() {
		return isElementDisplayed(arabicLanguageOption);
	}

	public void selectFrenchForClientNameLanguageRow2() {
		clickOnElement(frenchLanguageOptionRow2);
	}

	public void enterClientNameForLanguageRow1(String value) {
		enter(clientNameLanguageInputRow1, value);
	}

	public void enterClientNameForLanguageRow2(String value) {
		enter(clientNameLanguageInputRow2, value);
	}

	public boolean isClientNameLanguageRow2Displayed() {
		return isElementDisplayed(clientNameLanguageInputRow2);
	}

	public String getClientNameLanguageRow1SelectedText() {
		return getTextFromLocator(clientNameLanguageDropdownRow1).trim();
	}

	public boolean isClientNameLanguageRow1SelectedTextEqualTo(String expectedText) {
		return waitForElementText(clientNameLanguageDropdownRow1, expectedText);
	}

	public boolean isAddClientNameLanguageButtonDisplayed() {
		return isElementDisplayedQuick(By.id("add_client_name_lang_map_entry_top"), ABSENCE_CHECK_TIMEOUT)
				|| isElementDisplayedQuick(By.id("add_client_name_lang_map_entry_inline"), ABSENCE_CHECK_TIMEOUT)
				|| isElementDisplayed(addClientNameLanguageButton);
	}

	public String getClientNameLanguageRow1Placeholder() {
		return getTextFromAttribute(clientNameLanguageInputRow1, "placeholder");
	}

	public boolean isEnglishLanguageOptionRow2Displayed() {
		return isElementDisplayed(englishLanguageOptionRow2);
	}

	public boolean isEnglishLanguageOptionRow2DisplayedQuick() {
		return isElementDisplayedQuick(By.xpath("//button[starts-with(@id,'client_name_lang_map_lang_2_option') and text()='English']"),
				ABSENCE_CHECK_TIMEOUT);
	}

	public boolean isFrenchLanguageOptionRow2Displayed() {
		return isElementDisplayed(frenchLanguageOptionRow2);
	}

	public boolean isForgotPasswordBannerToggleOn() {
		return isElementSelected(forgotPasswordBannerToggle);
	}

	public boolean isSignUpBannerToggleOn() {
		return isElementSelected(signUpBannerToggle);
	}

	public void clickOnForgotPasswordBannerInfoIcon() {
		clickOnElement(forgotPasswordBannerInfoIcon);
	}

	public String getForgotPasswordBannerInfoTooltipText() {
		return getTextFromLocator(forgotPasswordBannerInfoTooltip).trim();
	}

	public String getPartnerOidcClientPrimaryNameText() {
		return getTextFromLocator(partnerOidcClientPrimaryName).trim();
	}

	public String getAdminOidcClientPrimaryNameText() {
		return getTextFromLocator(adminOidcClientPrimaryName).trim();
	}

	public boolean isClientNameMultilangLabelDisplayed() {
		return isElementDisplayed(clientNameMultilangLabel);
	}

	public boolean isClientNameMultilangTableDisplayed() {
		return isElementDisplayed(clientNameMultilangTable);
	}

	public boolean isClientNameMultilangTableDisplayedQuick() {
		return isElementDisplayedQuick(By.id("oidc_client_client_name_multilang"), ABSENCE_CHECK_TIMEOUT);
	}

	public boolean isClientNameMultilangTableContaining(String text) {
		return getTextFromLocator(clientNameMultilangTable).contains(text);
	}

	public boolean isForgotPasswordBannerViewLabelDisplayed() {
		return isElementDisplayed(forgotPasswordBannerViewLabel);
	}

	public boolean isSignUpBannerViewLabelDisplayed() {
		return isElementDisplayed(signUpBannerViewLabel);
	}

	public boolean isConsentExpiryViewLabelDisplayed() {
		return isElementDisplayed(consentExpiryViewLabel);
	}

	public boolean isUserInfoResponseTypeViewLabelDisplayed() {
		return isElementDisplayed(userInfoResponseTypeViewLabel);
	}

	public boolean isPurposeTypeViewLabelDisplayed() {
		return isElementDisplayed(purposeTypeViewLabel);
	}

	public boolean isPurposeTitleViewLabelDisplayed() {
		return isElementDisplayed(purposeTitleViewLabel);
	}

	public boolean isPurposeSubtitleViewLabelDisplayed() {
		return isElementDisplayed(purposeSubtitleViewLabel);
	}

	public boolean isPurposeTitleTableDisplayed() {
		return isElementDisplayed(purposeTitleTable);
	}

	public boolean isPurposeTitleTableDisplayedQuick() {
		return isElementDisplayedQuick(By.xpath(
				"//p[normalize-space()='Purpose Title (Multi-language)']/following-sibling::div[contains(@class,'border')][1]//table"),
				ABSENCE_CHECK_TIMEOUT);
	}

	public boolean isPurposeSubtitleTableDisplayed() {
		return isElementDisplayed(purposeSubtitleTable);
	}

	public boolean isPurposeSubtitleTableDisplayedQuick() {
		return isElementDisplayedQuick(By.xpath(
				"//p[normalize-space()='Purpose Subtitle (Multi-language)']/following-sibling::div[contains(@class,'border')][1]//table"),
				ABSENCE_CHECK_TIMEOUT);
	}

	public boolean isPurposeTitleTableContaining(String text) {
		return getTextFromLocator(purposeTitleTable).contains(text);
	}

	public boolean isPurposeSubtitleTableContaining(String text) {
		return getTextFromLocator(purposeSubtitleTable).contains(text);
	}

	public boolean isBlankOptionalValueDisplayedFor(String fieldLabel) {
		return isElementDisplayedQuick(
				By.xpath("//p[normalize-space()=" + xpathLiteral(fieldLabel)
						+ "]/following-sibling::p[normalize-space()='-'][1]"),
				ABSENCE_CHECK_TIMEOUT);
	}

	public boolean isViewOidcPageReadOnly() {
		int editableInputs = driver.findElements(By.cssSelector(
				"input:not([type='hidden']):not([disabled]), textarea:not([disabled]), select:not([disabled])"))
				.size();
		int contentEditable = driver.findElements(By.cssSelector("[contenteditable='true']")).size();
		int interactiveModificationControls = driver.findElements(By.cssSelector(
				"button:not([disabled])[id*='edit'], button:not([disabled])[id*='save'], button:not([disabled])[id*='update'], button:not([disabled])[id*='delete'], button:not([disabled])[id*='submit']:not([id*='back']), input[type='checkbox']:not([disabled]), input[type='radio']:not([disabled]), [role='switch']:not([disabled])"))
				.size();
		return editableInputs == 0 && contentEditable == 0 && interactiveModificationControls == 0
				&& isViewOidcClientDetailsPageTitleDisplayed() && isOidcClientDetailsBackButtonDisplayed()
				&& !isViewOidcEditActionDisplayedQuick() && !isViewOidcCreateFormControlsDisplayedQuick()
				&& isMandatoryFieldRenderedAsPlainText("oidc_client_details_partner_id_context")
				&& isMandatoryFieldRenderedAsPlainText("oidc_client_details_policy_name_context");
	}

	public boolean isViewOidcEditActionDisplayedQuick() {
		return isElementDisplayedQuick(By.id("oidc_edit_btn"), ABSENCE_CHECK_TIMEOUT)
				|| isElementDisplayedQuick(By.id("oidc_edit_submit_btn"), ABSENCE_CHECK_TIMEOUT)
				|| isElementDisplayedQuick(By.cssSelector("button[id*='edit_submit'], button[id*='_edit_btn']"),
						ABSENCE_CHECK_TIMEOUT);
	}

	public boolean isViewOidcCreateFormControlsDisplayedQuick() {
		return isElementDisplayedQuick(By.id("forgot_password_banner_toggle"), ABSENCE_CHECK_TIMEOUT)
				|| isElementDisplayedQuick(By.id("signup_banner_toggle"), ABSENCE_CHECK_TIMEOUT)
				|| isElementDisplayedQuick(By.id("consent_expiry_input"), ABSENCE_CHECK_TIMEOUT)
				|| isElementDisplayedQuick(By.id("user_info_response_type_dropdown_btn"), ABSENCE_CHECK_TIMEOUT)
				|| isElementDisplayedQuick(By.id("purpose_type_dropdown_btn"), ABSENCE_CHECK_TIMEOUT);
	}

	public boolean isPartnerOidcViewErrorMessageDisplayedQuick() {
		return isElementDisplayedQuick(By.id("view_oidc_client_details_error_msg"), ABSENCE_CHECK_TIMEOUT);
	}

	public boolean isPartnerOidcUnexpectedErrorDisplayed() {
		return isElementDisplayedQuick(By.id("view_oidc_clients_unexpected_error"),
				Duration.ofSeconds(ConfigManager.getTimeout()));
	}

	public boolean isPartnerOidcUnexpectedErrorGoBackButtonDisplayed() {
		return isElementDisplayedQuick(By.id("view_oidc_clients_go_back_btn"),
				Duration.ofSeconds(ConfigManager.getTimeout()));
	}

	public void clickOnPartnerOidcUnexpectedErrorGoBackButton() {
		click(By.id("view_oidc_clients_go_back_btn"));
	}

	public boolean isAdminOidcViewErrorMessageDisplayedQuick() {
		return isElementDisplayedQuick(By.id("view_admin_oidc_client_details_error_msg"), ABSENCE_CHECK_TIMEOUT);
	}

	public boolean isAdminOidcUnexpectedErrorDisplayed() {
		return isElementDisplayedQuick(By.id("view_admin_oidc_clients_unexpected_error"), ABSENCE_CHECK_TIMEOUT)
				|| isElementDisplayedQuick(By.id("view_admin_oidc_clients_go_back_btn"), ABSENCE_CHECK_TIMEOUT);
	}

	public void clickOnAdminOidcUnexpectedErrorGoBackButton() {
		click(By.id("view_admin_oidc_clients_go_back_btn"));
	}

	public boolean isPrimaryInformationSectionAboveAdditionalInformation() {
		return primaryInformationSectionHeader.getLocation().getY() < additionalInformationSectionHeader.getLocation()
				.getY();
	}

	public String getOidcClientDetailsPartnerIdText() {
		return getTextFromLocator(oidcClientDetailsPartnerIdContext).trim();
	}

	public String getOidcClientDetailsOrgNameText() {
		return getTextFromLocator(oidcClientDetailsOrgNameContext).trim();
	}

	public String getOidcClientDetailsPolicyNameText() {
		return getTextFromLocator(oidcClientDetailsPolicyNameContext).trim();
	}

	public String getClientNameMultilangTableText() {
		return getTextFromLocator(clientNameMultilangTable).trim();
	}

	public boolean isClientNameMultilangTableShowingLanguageAndValue(String languageLabel, String clientNameValue) {
		return isElementDisplayedQuick(
				By.xpath("//div[@id='oidc_client_client_name_multilang']//tr[td[normalize-space()="
						+ xpathLiteral(languageLabel) + "] and td[normalize-space()=" + xpathLiteral(clientNameValue)
						+ "]]"),
				ABSENCE_CHECK_TIMEOUT);
	}

	public boolean isMandatoryFieldRenderedAsPlainText(String fieldContextId) {
		return isElementDisplayedQuick(By.cssSelector("p#" + fieldContextId), ABSENCE_CHECK_TIMEOUT)
				&& driver.findElements(By.cssSelector("#" + fieldContextId + " input, #" + fieldContextId
						+ " textarea, #" + fieldContextId + " select")).isEmpty();
	}

	public void enterEditOidcClientName(String value) {
		enter(editOidcClientName, value);
	}

	public String getEditOidcClientNameValue() {
		return getTextFromAttribute(editOidcClientName, "value");
	}

	public void enterEditOidcLogoUri(String value) {
		enter(editOidcLogoUriInput, value);
	}

	public void enterEditOidcRedirectUri(String value) {
		enter(editOidcRedirectUriInput, value);
	}

	public boolean isEditOidcPartnerIdDisabled() {
		return isElementDisabled(editOidcPartnerIdField);
	}

	public boolean isEditOidcPolicyGroupDisabled() {
		return isElementDisabled(editOidcPolicyGroupField);
	}

	public boolean isEditOidcPolicyNameDisabled() {
		return isElementDisabled(editOidcPolicyNameField);
	}

	public boolean isEditOidcPublicKeyReadOnly() {
		if (!isElementDisplayed(editOidcPublicKeyField)) {
			return false;
		}
		String tagName = editOidcPublicKeyField.getTagName();
		String contentEditable = editOidcPublicKeyField.getAttribute("contenteditable");
		boolean notContentEditable = contentEditable == null || "false".equalsIgnoreCase(contentEditable);
		String publicKeyText = getTextFromLocator(editOidcPublicKeyField);
		return "pre".equalsIgnoreCase(tagName) && notContentEditable && publicKeyText != null
				&& !publicKeyText.isBlank()
				&& driver.findElements(By.cssSelector("#edit_oidc_public_key input, #edit_oidc_public_key textarea"))
						.isEmpty();
	}

	public boolean isOidcEditSubmitButtonEnabled() {
		return isElementEnabled(oidcEditSubmitButton);
	}

	public boolean isOidcEditSubmitButtonDisabled() {
		return isElementDisabled(oidcEditSubmitButton);
	}

	public boolean isEditOidcUndoChangesButtonDisplayed() {
		return isElementDisplayed(editOidcUndoChangesButton);
	}

	public boolean isEditOidcInvalidLogoUrlErrorDisplayed() {
		return isElementDisplayed(editOidcInvalidLogoUrlError);
	}

	public boolean isEditOidcInvalidRedirectUrlErrorDisplayed() {
		return isElementDisplayed(editOidcInvalidRedirectUrlError);
	}

	public boolean isAdditionalInformationSectionCollapsedQuick() {
		try {
			WebElement toggleIcon = additionalInformationSectionHeader
					.findElement(By.xpath("../img[@alt='Toggle']"));
			String className = toggleIcon.getAttribute("class");
			return className == null || !className.contains("rotate-180");
		} catch (NoSuchElementException e) {
			return !isElementDisplayedQuick(By.id("consent_expiry_input"), ABSENCE_CHECK_TIMEOUT);
		}
	}

	public String getPurposeTitleTextValue() {
		return getTextFromAttribute(purposeTitleTextBox, "value");
	}

	public String getPurposeSubtitleTextValue() {
		return getTextFromAttribute(purposeSubtitleTextBox, "value");
	}

	public String getEditOidcRedirectUriValue() {
		return getTextFromAttribute(editOidcRedirectUriInput, "value");
	}

	public void filterListByClientName(String oidcClientName) {
		getFirstOidcClientRowName();
		clickOnFilterButton();
		selectOidcClientNameInFilter(oidcClientName);
	}

	public boolean isFirstOidcClientRowNameExact(String oidcClientName) {
		return waitForFirstOidcClientRowName(oidcClientName);
	}

	public static DashboardPage loginAsAuthPartner(WebDriver driver) {
		DashboardPage dashboardPage = new DashboardPage(driver);
		dashboardPage.clickOnProfileDropdown();
		LoginPage loginPage = dashboardPage.clickOnLogoutButton();
		loginPage.enterUserName(GlobalConstants.AUTH_PARTNER_ID);
		loginPage.enterPassword(GlobalConstants.PARTNER_PASSWORD);
		loginPage.clickOnLoginButton();
		return new DashboardPage(driver);
	}

	public static OidcClientPage openCreateOidcClientForm(WebDriver driver) {
		DashboardPage dashboardPage = loginAsAuthPartner(driver);
		OidcClientPage oidcClientPage = dashboardPage.clickOnAuthenticationServicesTitle();
		if (!oidcClientPage.isOidcClientTabDisplayed()) {
			throw new RuntimeException("OIDC Client tab was not displayed after opening Authentication Services");
		}
		oidcClientPage.clickOnCreateOidcClientButton();
		return oidcClientPage;
	}

	public static OidcClientPage openEditOidcClientForm(WebDriver driver, String oidcClientName) {
		DashboardPage dashboardPage = loginAsAuthPartner(driver);
		OidcClientPage oidcClientPage = dashboardPage.clickOnAuthenticationServicesTitle();
		if (!oidcClientPage.isOidcClientTabDisplayed()) {
			throw new RuntimeException("OIDC Client tab was not displayed after opening Authentication Services");
		}
		oidcClientPage.filterListByClientName(oidcClientName);
		if (!oidcClientPage.isFirstOidcClientRowNameExact(oidcClientName)) {
			throw new RuntimeException("OIDC client was not found in the filtered list: " + oidcClientName);
		}
		oidcClientPage.clickOidcDetailsElipsisButton();
		if (!oidcClientPage.isOidcEditButtonDisplayed()) {
			throw new RuntimeException("OIDC edit button was not displayed for: " + oidcClientName);
		}
		oidcClientPage.clickOnOidcEditButton();
		return oidcClientPage;
	}

	public void deactivateFilteredOidcClient() {
		clickOidcDetailsElipsisButton();
		clickOnOidcDeactivateButton();
		clickOnDeactivateSubmitButtonButton();
	}

}
