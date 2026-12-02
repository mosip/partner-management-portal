package io.mosip.testrig.pmpuiv2.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.mosip.testrig.pmpuiv2.fw.util.PmpTestUtil;

public class AuthPolicyPage extends BasePage {

	private static final Duration SAVE_AS_DRAFT_ENABLE_TIMEOUT = Duration.ofSeconds(20);

	// Header button when the list has rows, empty-state button (create_policy) when it has none
	@FindBy(css = "#create_auth_policy_btn, #create_policy")
	private WebElement createAuthPolicyButton;

	@FindBy(id = "policy_group_selector_dropdown_button")
	private WebElement policyGroupDropdown;

	@FindBy(id = "policy_group_selector_search_input")
	private WebElement policyGroupDropdownSearchInput;

	@FindBy(id = "policy_group_selector_option_1")
	private WebElement policyGroupDropdownOption1;

	@FindBy(id = "policy_name_box")
	private WebElement policyNameBox;

	@FindBy(id = "policy_description_box")
	private WebElement policyDescriptionBox;

	@FindBy(id = "fileInput")
	private WebElement uploadFile;

	@FindBy(id = "create_policy_form_submit_btn")
	private WebElement saveAsDraftButton;

	@FindBy(id = "confirmation_go_back_btn")
	private WebElement goBackButton;

	@FindBy(id = "confirmation_custom_btn")
	private WebElement draftConfirmationPublishButton;

	@FindBy(id = "filter_btn")
	private WebElement filterButton;

	@FindBy(id = "policy_name_filter")
	private WebElement policyNameFilter;

	@FindBy(id = "apply_filter__btn")
	private WebElement applyFilterButton;

	@FindBy(id = "policy_name_filter_option1")
	private WebElement policyNameFilterOption1;

	@FindBy(id = "policies_list_view1")
	private WebElement policiesListViewElipsisButton;

	@FindBy(id = "policy_edit_btn")
	private WebElement policyEditButton;

	@FindBy(id = "policy_publish_btn")
	private WebElement policyPublishButton;

	@FindBy(id = "publish_policy_button")
	private WebElement publishPolicyButton;

	@FindBy(id = "success_msg_close_icon")
	private WebElement successMsgCloseButton;

	@FindBy(id = "publish_policy_close_button")
	private WebElement publishPolicyCloseButton;

	@FindBy(id = "policy_group_filter")
	private WebElement policyGroupFilterBox;

	@FindBy(id = "policy_deactivate_btn")
	private WebElement deactivateButton;

	@FindBy(id = "deactivate_policy_group__confirm_btn")
	private WebElement deactivateConfirmButton;

	@FindBy(xpath = "//h1[text()='Create Authentication Policy']")
	private WebElement titleOfCreatePolicYPage;

	@FindBy(xpath = "//p[contains(text(), 'All fields marked with')]")
	private WebElement policyFormSubTitle;

	@FindBy(xpath = "//span[text()='Select Policy Group']")
	private WebElement policyGroupPlaceholder;

	@FindBy(xpath = "//span[text()='automationui policy group']")
	private WebElement policyGroupName;

	@FindBy(xpath = "//span[text()='desc automationui policy group']")
	private WebElement policyGroupDescription;

	@FindBy(xpath = "//p[text()='No Data Available.']")
	private WebElement noDataAvailable;

	@FindBy(xpath = "//input[@placeholder='Enter name for Authentication Policy']")
	private WebElement authPolicyPlaceHolder;

	@FindBy(xpath = "//textarea[@placeholder='Enter description about Authentication Policy']")
	private WebElement authPolicyDescriptionInput;

	@FindBy(xpath = "//p[text()='The given policy name already exists. Please try with a different policy name']")
	private WebElement policyNameExistErrorMessage;

	@FindBy(id = "error_close_btn")
	private WebElement errorCloseButton;

	@FindBy(xpath = "//h6[text()='Upload Policy Data']")
	private WebElement uploadPolicyDataLabel;

	@FindBy(xpath = "//p[text()='Only .json file format is allowed for upload']")
	private WebElement uploadPolicyDataHelpText;

	@FindBy(xpath = "//textarea[@placeholder='Upload the json file successfully to display its content here']")
	private WebElement fileUploadPlaceHolder;

	@FindBy(id = "policy_data_box")
	private WebElement policyDataBox;

	@FindBy(xpath = "//textarea[contains(text(), '\"authTokenType\": \"policy\"')]")
	private WebElement uploadedPolicyData;

	@FindBy(xpath = "//p[text()='Policy data has been uploaded successfully']")
	private WebElement policyDataUploadedSuccessMessage;

	@FindBy(xpath = "//textarea[@id='policy_data_box' and contains(normalize-space(.), 'Aggfddfdteyuvdudyftftw')]")
	private WebElement editedPolicyData;

	@FindBy(xpath = "//p[text()='Please provide valid JSON data']")
	private WebElement provideValidJsonErroMessage;

	@FindBy(xpath = "//p[text()='Policy data should not exceed more than 5120 characters.']")
	private WebElement policyDataExceedChractersMessage;

	@FindBy(xpath = "//div[text()='Policy ID']")
	private WebElement policyIdHeader;

	@FindBy(xpath = "//div[text()='Policy Name']")
	private WebElement policyNameHeader;

	@FindBy(xpath = "//div[text()='Policy Description']")
	private WebElement policyDescriptionHeader;

	@FindBy(xpath = "//div[text()='Policy Group']")
	private WebElement policyGroupHeader;

	@FindBy(xpath = "//div[text()='Creation Date']")
	private WebElement creationDateHeader;

	@FindBy(xpath = "//div[text()='Status']")
	private WebElement statusHeader;

	@FindBy(xpath = "//div[text()='Action']")
	private WebElement actionHeader;

	@FindBy(xpath = "//p[text()='Policy ID']")
	private WebElement policyIdLabel;

	@FindBy(xpath = "//p[text()='Policy Name']")
	private WebElement policyNameLabel;

	@FindBy(xpath = "//p[text()='Policy Description']")
	private WebElement policyDescriptionLabel;

	@FindBy(xpath = "//p[text()='Policy Group']")
	private WebElement policyGroupLabel;

	@FindBy(xpath = "//p[text()='Status']")
	private WebElement statusLabel;

	@FindBy(xpath = "//input[@placeholder='Search Policy ID']")
	private WebElement searchPolicyId;

	@FindBy(xpath = "//input[@placeholder='Search Policy Name']")
	private WebElement searchPolicyName;

	@FindBy(xpath = "//input[@placeholder='Search Policy Description']")
	private WebElement searchPolicyDescription;

	@FindBy(xpath = "//input[@placeholder='Search Policy Group']")
	private WebElement searchPolicyGroup;

	@FindBy(xpath = "//span[text()='Select Status']")
	private WebElement selectStatus;

	@FindBy(id = "status_filter_dropdown_btn")
	private WebElement statusFilter;

	@FindBy(id = "status_filter_option1")
	private WebElement activatedStatus;

	@FindBy(id = "status_filter_option2")
	private WebElement deactivatedStatus;

	@FindBy(id = "status_filter_option3")
	private WebElement draftStatus;

	@FindBy(xpath = "(//div[contains(text(), 'Active')])[1]")
	private WebElement statusActivated;

	@FindBy(xpath = "(//div[contains(text(), 'Deactivated')])[2]")
	private WebElement statusDeactivated;

	@FindBy(id = "policies_list_item1")
	private WebElement authPolicy1;

	@FindBy(xpath = "//h1[text()='View Authentication Policy']")
	private WebElement policyViewPageTitle;

	@FindBy(id = "auth_Policy_view_back_btn")
	private WebElement viewBackButton;

	@FindBy(id = "policy_details_view_btn")
	private WebElement viewButton;

	@FindBy(id = "policy_replicate_btn")
	private WebElement cloneButton;

	@FindBy(xpath = "//p[text()='No Results Found']")
	private WebElement noResultFound;

	@FindBy(xpath = "//button[text()='x']")
	private WebElement closeButton;

	@FindBy(id = "filter_reset_btn")
	private WebElement filterResetButton;

	@FindBy(xpath = "//h6[text()='Items per page']")
	private WebElement prefixOfPage;

	@FindBy(id = "pagination_card")
	private WebElement pagination;

	@FindBy(id = "pagination_select_record_per_page")
	private WebElement recordPerPage;

	@FindBy(id = "pagination_select_record_per_page")
	private WebElement expandForPage;

	@FindBy(id = "expand_more_FILL0_wght400_GRAD0_opsz48")
	private WebElement expandIcon;

	@FindBy(xpath = "//a[@aria-label='Previous page']")
	private WebElement previousPage;

	@FindBy(xpath = "//a[@aria-label='Next page']")
	private WebElement nextPage;

	@FindBy(xpath = "//a[@aria-label='Page 1 is your current page']")
	private WebElement page1;

	@FindBy(xpath = "//a[@aria-label='Page 2 is your current page']")
	private WebElement page2;

	@FindBy(id = "pagination_each_num_option2")
	private WebElement itemNumber;

	@FindBy(xpath = "//p[text()='8']")
	private WebElement itemPerPage8;

	@FindBy(xpath = "//p[text()='16']")
	private WebElement itemPerPage16;

	@FindBy(id = "sub_title_home_btn")
	private WebElement homeButton;

	@FindBy(id = "sub_title_btn")
	private WebElement subTitleButton;

	@FindBy(xpath = "//p[text()='Policy ID']")
	private WebElement policyId;

	@FindBy(id = "view_policy_sub_title_id")
	private WebElement policyIdContext;

	@FindBy(xpath = "//p[text()='Policy Name']")
	private WebElement policyName;

	@FindBy(xpath = "//p[text()='authpolicy03']")
	private WebElement policyNameContext;

	@FindBy(xpath = "//p[text()='Policy Group']")
	private WebElement policyGroup;

	@FindBy(xpath = "//p[text()='automationui policy group']")
	private WebElement policyGroupContext;

	@FindBy(xpath = "//p[text()='Policy Description']")
	private WebElement policyDescription;

	@FindBy(xpath = "//p[text()='authpolicy 03']")
	private WebElement policyDescriptionContext;

	@FindBy(id = "view_policy_group_description_label")
	private WebElement policyGroupDescriptionLabel;

	@FindBy(xpath = "//p[text()='desc automationui policy group']")
	private WebElement policyGroupDescriptionContext;

	@FindBy(xpath = "//p[text()='Policy Data']")
	private WebElement policyDataLabel;

	@FindBy(xpath = "//p[text()='Preview']")
	private WebElement policyDataPreviewButton;

	@FindBy(xpath = "//h2[text()='Policy Data']")
	private WebElement policyDataPopup;

	@FindBy(xpath = "//button[text()='Download']")
	private WebElement downloadButton;

	@FindBy(xpath = "//p[text()='X']")
	private WebElement previewCloseButton;

	@FindBy(xpath = "//div[text()='Deactivated']")
	private WebElement deactivateStatus;

	@FindBy(id = "view_policy_status")
	private WebElement activateStatus;

	@FindBy(xpath = "//button[text()='Select Status']")
	private WebElement selectStatusButton;

	@FindBy(xpath = "//h3[text()='Publish Policy']")
	private WebElement publishPopup;

	@FindBy(xpath = "//p[contains(text(), 'By clicking ‘Publish,’ the policy - ')]")
	private WebElement publishPopupInfoText;

	@FindBy(id = "publish_policy_cancel")
	private WebElement publishCancelButton;

	@FindBy(xpath = "//p[contains(text(), 'List of Authentication Policies')]")
	private WebElement listOfPolicies;

	@FindBy(id = "policy_group_selector_search_input")
	private WebElement clonePolicyGroupsearchInput;

	@FindBy(xpath = "//h1[text()='Policy saved as Draft']")
	private WebElement policySavedAsDraft;

	@FindBy(id = "create_policy_form_cancel_btn")
	private WebElement policyCancelButton;

	@FindBy(id = "create_policy_form_clear_btn")
	private WebElement policyClearButton;

	@FindBy(xpath = "//p[contains(text(), 'This Authentication Policy is currently in draft mode')]")
	private WebElement policyDraftInfoMessage;

	@FindBy(id = "create_policy_confirmation_header")
	private WebElement draftConfirmationHeader;

	@FindBy(id = "create_policy_confirmation_description")
	private WebElement draftConfirmationDescription;

	@FindBy(id = "block_messsage_proceed")
	private WebElement proceedButton;

	@FindBy(id = "clone_policy_popup_title")
	private WebElement clonePolicyTitle;

	@FindBy(xpath = "//p[contains(text(), 'Select the policy group to nest the cloned policy')]")
	private WebElement clonePolicyInfoMessage;

	@FindBy(id = "policy_group_selector_dropdown_button")
	private WebElement clonePolicyGroupDropdown;

	@FindBy(id = "policy_group_selector_search_input")
	private WebElement clonePolicyGroupDropdownSearchInput;

	@FindBy(xpath = "//span[text()='@#A#@']")
	private WebElement clonePolicyGroupName;

	@FindBy(id = "policy_group_selector_option_desc_1")
	private WebElement clonePolicyGroupDescription;

	@FindBy(id = "policy_group_selector_option_button_1")
	private WebElement clonePolicyGroupDropdownOption1;

	@FindBy(id = "clone_policy_cancel")
	private WebElement clonePolicyCancelButton;

	@FindBy(id = "clone_policy_button")
	private WebElement clonePolicyButton;

	@FindBy(xpath = "//p[contains(text(),'has been cloned and associated to')]")
	private WebElement cloneSuccessMessage;

	@FindBy(id = "clone_policy_close_button")
	private WebElement clonePolicyCloseButton;

	@FindBy(xpath = "//td[text()='@#A#@']")
	private WebElement updatedPolicyGroup;

	@FindBy(xpath = "//div[text()='Draft']")
	private WebElement clonedPolicyStatusDraft;

	@FindBy(xpath = "//p[text()='This policy already exists within the selected policy group. Please choose a different policy group to proceed further.']")
	private WebElement alreadyExistErrorMessage;

	@FindBy(xpath = "//img[contains(@src, 'close_icon') and @alt='closeIcon']")
	private WebElement closeIcon;

	@FindBy(xpath = "//div[text()='Draft']")
	private WebElement viewPolicyStatusDraft;

	@FindBy(xpath = "//p[contains(text(), 'Do you want to deactivate Policy')]")
	private WebElement deactivatePolicyPopup;

	@FindBy(xpath = "//p[text()='Upon clicking ‘Confirm’, the selected Authentication Policy will be deactivated.']")
	private WebElement deactivatePolicyInfoMessage;

	@FindBy(id = "deactivate_policy_group_cancel_btn")
	private WebElement deactivateCancelButton;

	@FindBy(xpath = "//p[text()='Error:  Active Partner-Policy Linking Detected!']")
	private WebElement partnerPolicyLinkActivated;

	@FindBy(id = "alert_error_popup_okay_btn")
	private WebElement alertErrorOkButton;

	@FindBy(xpath = "//p[text()='Error: Partner - Policy Request Detected!']")
	private WebElement partnerPolicyLinkPending;

	@FindBy(xpath = "//h1[text()='Edit Authentication Policy']")
	private WebElement editPolicyPageTitle;

	@FindBy(xpath = "//span[text()='automationui policy group']")
	private WebElement editPolicyGroupDropdownValue;

	@FindBy(xpath = "//span[text()='automationui policy group']")
	private WebElement disabledPolicyGroupDropdown;

	@FindBy(xpath = "//input[@id='policy_name_box' and @value='editauthpolicy']")
	private WebElement editPolicyNameValue;

	@FindBy(xpath = "//textarea[@id='policy_description_box' and text()='editauthpolicy']")
	private WebElement editPolicyDescriptionValue;

	@FindBy(xpath = "//textarea[contains(text(), '\"authTokenType\": \"policy\"')]")
	private WebElement editPolicyDataContext;

	@FindBy(xpath = "//h6[text()='Re-Upload Policy Data']")
	private WebElement reuploadPolicyDataLabel;

	@FindBy(id = "fileInput")
	private WebElement reUploadFile;

	@FindBy(id = "edit_policy_undo_changes_btn")
	private WebElement undoChangesButton;

	@FindBy(id = "edit_policy_form_cancel_btn")
	private WebElement editPolicyFormCancelButton;

	@FindBy(id = "edit_policy_form_submit_btn")
	private WebElement editPolicyFormSubmitButton;

	@FindBy(xpath = "//h1[text()='Authentication Policy updated and submitted successfully!']")
	private WebElement editPolicySuccessTitle;

	@FindBy(xpath = "//p[contains(text(), 'The Authentication Policy for Policy Group')]")
	private WebElement editPolicySuccessSubTitle;

	@FindBy(id = "confirmation_go_back_btn")
	private WebElement editSuccessGoBackButton;

	@FindBy(id = "confirmation_home_btn")
	private WebElement editSuccessHomeButton;

	@FindBy(id = "sub_title_home_btn")
	private WebElement subTitleHomeButton;

	@FindBy(xpath = "//p[text()='Your changes will be lost, are you sure you want to proceed?']")
	private WebElement confirmationMessage;

	@FindBy(id = "block_messsage_proceed")
	private WebElement changesLostProceedButton;

	@FindBy(id = "block_message_cancel")
	private WebElement changesLostCancelButton;

	@FindBy(xpath = "//span[contains(text(), 'Invalid character. Allowed special characters')]")
	private WebElement specialCharactersAreNotAllowedErrorMessage;

	@FindBy(xpath = "//span[text()='Re-Upload']")
	private WebElement reUploadButton;

	@FindBy(xpath = "//p[text()='Invalid input parameter - info in policy data']")
	private WebElement invalidInfoInPolicyData;

	@FindBy(id = "create_policy_error_msg")
	private WebElement policyGroupNotActiveMessage;

	@FindBy(xpath = "//li[text()='No policy groups found']")
	private WebElement noPolicyGroupFound;

	@FindBy(id = "policy_group_selector_option_button_1")
	private WebElement clonePolicyGroupOption;

	public AuthPolicyPage(WebDriver driver) {
		super(driver);
	}

	public void clickOnCreateAuthPolicyButton() {
		clickOnElement(createAuthPolicyButton);
	}

	public void selectPolicyGroupDropdown(String value) {

		clickOnElement(policyGroupDropdown);
		waitForPolicyGroupFirstPage();
		clearTextBox(policyGroupDropdownSearchInput);
		enter(policyGroupDropdownSearchInput, value);

		By policyGroupOption = By.xpath("//span[normalize-space()='" + value + "']");

		try {
			waitScrollAndClick(policyGroupOption);
		} catch (TimeoutException | NoSuchElementException e) {
			logger.warn("Policy group not found: " + value);
			throw new NoSuchElementException("Failed to select policy group: " + value, e);
		}
	}

	public void selectDeactivatePolicyGroupInDropdown(String policyGroupValue) {
		clickOnElement(policyGroupDropdown);
		enter(policyGroupDropdownSearchInput, policyGroupValue);
	}

	public void enterPolicyName(String policyNameValue) {
		enter(policyNameBox, policyNameValue);
	}

	public void enterpolicyDescription(String policyDescValue) {
		enter(policyDescriptionBox, policyDescValue);
	}

	public void uploadPolicyData() {
		uploadImage(uploadFile, PmpTestUtil.getResourceFilePath("pmp_uiv2_cert", "policyData.json"));
	}

	public void uploadExceedData() {
		uploadImage(uploadFile, PmpTestUtil.getResourceFilePath("pmp_uiv2_cert", "exceedData.json"));
	}

	public void uploadInvalidPolicyData() {
		uploadImage(uploadFile, PmpTestUtil.getResourceFilePath("pmp_uiv2_cert", "invalidData.json"));
	}

	public void uploadBlankData() {
		uploadImage(uploadFile, PmpTestUtil.getResourceFilePath("pmp_uiv2_cert", "BlankData.json"));
	}

	public void uploadAlphabetData() {
		uploadImage(uploadFile, PmpTestUtil.getResourceFilePath("pmp_uiv2_cert", "Alphabet.json"));
	}

	public void uploadSpecialChData() {
		uploadImage(uploadFile, PmpTestUtil.getResourceFilePath("pmp_uiv2_cert", "SpecialCharacter.json"));
	}

	public void clickOnSaveAsDraftButton() {
		clickOnElement(saveAsDraftButton);
	}

	public void clickOnGoBackButton() {
		clickOnElement(goBackButton);
	}

	public void clickOnFilterButton() {
		clickOnElement(filterButton);
	}

	public boolean isFilterButtonDisplayedOrEnabled() {
		return isElementEnabled(filterButton);
	}

	public boolean isFilterButtonDisplayedOrEnabledQuick() {
		return isElementDisplayedQuick(By.id("filter_btn"), ABSENCE_CHECK_TIMEOUT) && filterButton.isEnabled();
	}

	public void enterPolicyNameInFilter(String policyNameFilterValue) {
		enter(policyNameFilter, policyNameFilterValue);
	}

	public void clickOnPolicyNameFilter() {
		clickOnElement(policyNameFilter);
		clickOnElement(policyNameFilterOption1);
	}

	public void clickOnApplyFilterButton() {
		clickOnElement(applyFilterButton);
	}

	public void clickOnActionButton() {
		clickOnElement(policiesListViewElipsisButton);
	}

	public void clickOnPolicyPublishButton() {
		clickOnElement(policyPublishButton);
	}

	public void clickOnPublishPolicyButton() {
		clickOnElement(publishPolicyButton);
	}

	public void clickOnSuccessMsgCloseButton() {
		clickOnElement(successMsgCloseButton);
	}

	public void clickOnPublishPolicyCloseButton() {
		clickOnElement(publishPolicyCloseButton);
	}

	public void enterPolicyGroupInFilterBox(String policyGroupFilterValue) {
		enter(policyGroupFilterBox, policyGroupFilterValue);
	}

	public boolean isDeactivateButtonEnabled() {
		return isElementDisplayed(deactivateButton);
	}

	public void clickOnDeactivateButton() {
		clickOnElement(deactivateButton);
	}

	public void clickOnDeactivateConfirmButton() {
		clickOnElement(deactivateConfirmButton);
	}

	public boolean isTitleOfCreatePolicYPageDisplayed() {
		return isElementDisplayed(titleOfCreatePolicYPage);
	}

	public boolean isPolicyFormSubTitleDisplayed() {
		return isElementDisplayed(policyFormSubTitle);
	}

	public boolean isPolicyGroupDropdownDisplayed() {
		return isElementDisplayed(policyGroupDropdown);
	}

	public void clickOnPolicyGroupDropdown() {
		clickOnElement(policyGroupDropdown);
	}

	public void openPolicyGroupDropdown() {
		WebElement button = new WebDriverWait(driver, Duration.ofSeconds(20))
				.until(ExpectedConditions.elementToBeClickable(By.id("policy_group_selector_dropdown_button")));
		if (!"true".equals(button.getAttribute("aria-expanded"))) {
			clickOnElement(button);
		}
		waitForPolicyGroupOptionsPresent();
		// Mount debounce can leave fetchData true after the first page lands, which keeps the
		// "loading more" marker up and blocks page 2. Reopen once so the next fetch clears it.
		if (!driver.findElements(By.id("policy_group_selector_loading_more")).isEmpty()) {
			reopenPolicyGroupDropdownToClearFetch();
		}
		waitForPolicyGroupFirstPage();
	}

	public boolean isPolicyGroupDropdownSearchInputDisplayed() {
		return isElementDisplayed(policyGroupDropdownSearchInput);
	}

	public int waitForPolicyGroupOptionCount(int expectedCount) {
		new WebDriverWait(driver, Duration.ofSeconds(20)).until(d -> policyGroupOptionButtons().size() >= expectedCount
				&& d.findElements(By.id("policy_group_selector_loading_more")).isEmpty());
		return policyGroupOptionButtons().size();
	}

	public int scrollPolicyGroupList(int currentCount) {
		waitForPolicyGroupFirstPage();
		if (!driver.findElements(By.id("policy_group_selector_loading_more")).isEmpty()) {
			reopenPolicyGroupDropdownToClearFetch();
			waitForPolicyGroupFirstPage();
		}
		int settled = policyGroupOptionButtons().size();
		if (settled > currentCount) {
			return settled;
		}
		int baseline = Math.max(settled, currentCount);
		new WebDriverWait(driver, Duration.ofSeconds(20)).until(d -> {
			if (!d.findElements(By.id("policy_group_selector_loading_more")).isEmpty()) {
				return false;
			}
			java.util.List<WebElement> lists = d.findElements(By.id("policy_group_selector_dropdown_listbox"));
			if (!lists.isEmpty()) {
				((JavascriptExecutor) d).executeScript(
						"const list = arguments[0];"
								+ "const buttons = list.querySelectorAll(\"button[id^='policy_group_selector_option_button_']\");"
								+ "if (buttons.length) { buttons[buttons.length - 1].scrollIntoView({block:'end'}); }"
								+ "list.scrollTop = list.scrollHeight;"
								+ "list.dispatchEvent(new Event('scroll'));",
						lists.get(0));
			}
			return policyGroupOptionButtons().size() > baseline;
		});
		return policyGroupOptionButtons().size();
	}

	private void waitForPolicyGroupOptionsPresent() {
		new WebDriverWait(driver, Duration.ofSeconds(20)).until(d -> !d.findElements(By.cssSelector(
				"#policy_group_selector_dropdown_listbox button[id^='policy_group_selector_option_button_']"))
				.isEmpty());
	}

	private void reopenPolicyGroupDropdownToClearFetch() {
		By buttonId = By.id("policy_group_selector_dropdown_button");
		WebElement button = new WebDriverWait(driver, Duration.ofSeconds(10))
				.until(ExpectedConditions.elementToBeClickable(buttonId));
		if ("true".equals(button.getAttribute("aria-expanded"))) {
			clickOnElement(button);
			new WebDriverWait(driver, Duration.ofSeconds(10))
					.until(d -> !"true".equals(d.findElement(buttonId).getAttribute("aria-expanded")));
		}
		button = new WebDriverWait(driver, Duration.ofSeconds(10))
				.until(ExpectedConditions.elementToBeClickable(buttonId));
		clickOnElement(button);
		new WebDriverWait(driver, Duration.ofSeconds(10))
				.until(d -> "true".equals(d.findElement(buttonId).getAttribute("aria-expanded")));
		waitForPolicyGroupOptionsPresent();
	}

	public int searchOpenPolicyGroupDropdown(String value) {
		clearTextBox(policyGroupDropdownSearchInput);
		enter(policyGroupDropdownSearchInput, value);
		By optionName = policyGroupOptionName(value);
		new WebDriverWait(driver, Duration.ofSeconds(20)).until(d -> policyGroupOptionButtons().size() == 1
				&& !d.findElements(optionName).isEmpty());
		return policyGroupOptionButtons().size();
	}

	public void clickPolicyGroupOption(String value) {
		waitScrollAndClick(policyGroupOptionName(value));
	}

	private By policyGroupOptionName(String value) {
		return By.xpath(
				"//ul[@id='policy_group_selector_dropdown_listbox']//span[starts-with(@id,'policy_group_selector_option_name_') and normalize-space()="
						+ xpathLiteral(value) + "]");
	}

	public String getSelectedPolicyGroupText() {
		return driver.findElement(By.id("policy_group_selector_dropdown_button_text")).getText().trim();
	}

	private java.util.List<WebElement> policyGroupOptionButtons() {
		return driver.findElements(By.cssSelector(
				"#policy_group_selector_dropdown_listbox button[id^='policy_group_selector_option_button_']"));
	}

	public boolean isPolicyGroupPlaceHolderDisplayed() {
		return isElementDisplayed(policyGroupPlaceholder);
	}

	public void selectPolicyGroup(String policyGroupValue) {
		clickOnElement(policyGroupDropdown);
		enter(policyGroupDropdownSearchInput, policyGroupValue);
	}

	public void enterDeactivatedPolicyGroup(String policyGroupValue) {
		clickOnElement(policyGroupDropdown);
		enter(policyGroupDropdownSearchInput, policyGroupValue);
	}

	public boolean isPolicyGroupNameDisplayed() {
		return isElementDisplayed(policyGroupName);
	}

	public boolean isPolicyGroupDescriptionDisplayed() {
		return isElementDisplayed(policyGroupDescription);
	}

	public boolean isNoDataAvailableDisplayed() {
		return isElementDisplayed(noDataAvailable);
	}

	public boolean isAuthPolicyPlaceHolderDisplayed() {
		return isElementDisplayed(authPolicyPlaceHolder);
	}

	public boolean isPolicyDescriptionPlaceHolderDisplayed() {
		return isElementDisplayed(authPolicyDescriptionInput);
	}

	public boolean isPolicyNameExistErrorMessageDisplayed() {
		return isElementDisplayed(policyNameExistErrorMessage);
	}

	public void clickOnErrorCloseButton() {
		clickOnElement(errorCloseButton);
	}

	public boolean isUploadPolicyDataLabelDisplayed() {
		return isElementDisplayed(uploadPolicyDataLabel);
	}

	public boolean isUploadPolicyDataHelpTextDisplayed() {
		return isElementDisplayed(uploadPolicyDataHelpText);
	}

	public boolean isFileUploadPlaceHolderDisplayed() {
		return isElementDisplayed(fileUploadPlaceHolder);
	}

	public boolean isPolicyDataBoxEnabled() {
		return isElementEnabled(policyDataBox);
	}

	public boolean isPolicyDataBoxEnabledQuick() {
		return isElementDisplayedQuick(By.id("policy_data_box"), ABSENCE_CHECK_TIMEOUT) && policyDataBox.isEnabled();
	}

	public boolean isPolicyDataContentDisplayed() {
		return isElementDisplayed(uploadedPolicyData);
	}

	public boolean isPolicyDataUploadedSuccessMessageDisplayed() {
		return isElementDisplayed(policyDataUploadedSuccessMessage);
	}

	public void editPolicyData(String policyData) {
		enter(policyDataBox, policyData);
	}

	public boolean isPolicyDataEdited() {
		return isElementDisplayed(editedPolicyData);
	}

	public boolean isProvideValidJsonDataErrorMessageDisplayed() {
		return isElementDisplayed(provideValidJsonErroMessage);
	}

	public void clearTextBoxPolicyData() {
		clickOnElement(policyDataBox);
		clearTextBox(policyDataBox);
	}

	public boolean isPolicyDataExceedChractersMessageDisplayed() {
		return isElementDisplayed(policyDataExceedChractersMessage);
	}

	public boolean isPolicyIdHeaderTextDisplayed() {
		return isElementDisplayed(policyIdHeader);
	}

	public boolean isPolicyNameHeaderTextDisplayed() {
		return isElementDisplayed(policyNameHeader);
	}

	public boolean isPolicyDescriptionHeaderTextDisplayed() {
		return isElementDisplayed(policyDescriptionHeader);
	}

	public boolean isPolicyGroupHeaderTextDisplayed() {
		return isElementDisplayed(policyGroupHeader);
	}

	public boolean isCreatedDateHeaderTextDisplayed() {
		return isElementDisplayed(creationDateHeader);
	}

	public boolean isStatusHeaderTextDisplayed() {
		return isElementDisplayed(statusHeader);
	}

	public boolean isPolicyIdFilterLabelDisplayed() {
		return isElementDisplayed(policyIdLabel);
	}

	public boolean isPolicyNameFilterLabelDisplayed() {
		return isElementDisplayed(policyNameLabel);
	}

	public boolean isPolicyDescriptionFilterLabelDisplayed() {
		return isElementDisplayed(policyDescriptionLabel);
	}

	public boolean isPolicyGroupFilterLabelDisplayed() {
		return isElementDisplayed(policyGroupLabel);
	}

	public boolean isStatusFilterLabelDisplayed() {
		return isElementDisplayed(statusLabel);
	}

	public boolean isPolicyIdFilterPlaceHolderDisplayed() {
		return isElementDisplayed(searchPolicyId);
	}

	public boolean isPolicyNameFilterPlaceHolderDisplayed() {
		return isElementDisplayed(searchPolicyName);
	}

	public boolean isPolicyGroupDescriptionFilterPlaceHolderDisplayed() {
		return isElementDisplayed(searchPolicyDescription);
	}

	public boolean isPolicyGroupFilterPlaceHolderDisplayed() {
		return isElementDisplayed(searchPolicyGroup);
	}

	public boolean isStatusFilterPlaceHolderDisplayed() {
		return isElementDisplayed(selectStatus);
	}

	public void selectActivateStatusFilter() {
		clickOnElement(statusFilter);
		clickOnElement(activatedStatus);
	}

	public void selectDeactivateStatusFilter() {
		clickOnElement(statusFilter);
		clickOnElement(deactivatedStatus);
	}

	public boolean isPolicyStatusActivateDisplayed() {
		return isElementDisplayed(statusActivated);
	}

	public boolean isPolicyStatusDeactivateDisplayed() {
		return isElementDisplayed(statusDeactivated);
	}

	public void clickOnActivatedAuthPolicy() {
		clickOnElement(authPolicy1);
	}

	public void clickOnDeactivatedAuthPolicy() {
		clickOnElement(authPolicy1);
	}

	public boolean isPolicyViewPageTitleDisplayed() {
		return isElementDisplayed(policyViewPageTitle);
	}

	public boolean isPolicyViewPageTitleDisplayedQuick() {
		return isElementDisplayedQuick(By.xpath("//h1[text()='View Authentication Policy']"), ABSENCE_CHECK_TIMEOUT);
	}

	public void clickOnViewBackButton() {
		clickOnElement(viewBackButton);
	}

	public boolean isViewButtonDisplayed() {
		return isElementDisplayed(viewButton);
	}

	public boolean isCloneButtonDisplayed() {
		return isElementDisplayed(cloneButton);
	}

	public boolean isCloneButtonEnabled() {
		return isElementEnabled(cloneButton);
	}

	public boolean isPolicyGroupDropdownEnabled() {
		return isElementEnabled(disabledPolicyGroupDropdown);
	}

	public boolean isDeactivateButtonDisplayed() {
		return isElementDisplayed(deactivateButton);
	}

	public boolean isNoResultsFoundMessageDisplayed() {
		return isElementDisplayed(noResultFound);
	}

	public void clickOnPolicyNameCloseButton() {
		clickOnElement(policyNameFilter);
		clickOnElement(closeButton);
	}

	public void clickOnPolicyGroupCloseButton() {
		clickOnElement(policyGroupFilterBox);
		clickOnElement(closeButton);
	}

	public boolean isApplyFilterButtonEnabled() {
		return isElementEnabled(applyFilterButton);
	}

	public boolean isApplyFilterButtonEnabledQuick() {
		return isElementDisplayedQuick(By.id("apply_filter__btn"),
				ABSENCE_CHECK_TIMEOUT) && applyFilterButton.isEnabled();
	}

	public boolean isFilterResetButtonAvailableOrEnabled() {
		return isElementEnabled(filterResetButton);
	}

	public boolean isFilterResetButtonAvailableOrEnabledQuick() {
		return isElementDisplayedQuick(By.id("filter_reset_btn"),
				ABSENCE_CHECK_TIMEOUT) && filterResetButton.isEnabled();
	}

	public void clickOnFilterResetButton() {
		clickOnElement(filterResetButton);
	}

	public boolean isPrefixOfPageDisplayed() {
		return isElementDisplayed(prefixOfPage);
	}

	public boolean isPaginationDisplayed() {
		return isElementDisplayed(pagination);
	}

	public boolean isRecordPerPageDisplayed() {
		return isElementDisplayed(recordPerPage);
	}

	public boolean isexpandIconDisplayed() {
		return isElementDisplayed(expandIcon);
	}

	public boolean isPreviusPageButtonDisplayed() {
		return isElementDisplayed(previousPage);
	}

	public boolean isNextPageButtonDisplayed() {
		return isElementDisplayed(nextPage);
	}

	public void clickOnNextPageButton() {
		By currentPage = By.xpath("//a[contains(@aria-label,'is your current page')]");
		String pageBefore = driver.findElements(currentPage).isEmpty() ? null
				: driver.findElement(currentPage).getAttribute("aria-label");
		clickOnElement(nextPage);
		// A click landing while the list re-renders after a filter is lost, so retry once if the page did not move
		if (pageBefore != null && !hasCurrentPageChanged(currentPage, pageBefore)) {
			clickOnElement(nextPage);
		}
	}

	private boolean hasCurrentPageChanged(By currentPage, String pageBefore) {
		try {
			return new WebDriverWait(driver, Duration.ofSeconds(10)).until(d -> {
				java.util.List<WebElement> current = d.findElements(currentPage);
				return !current.isEmpty() && !pageBefore.equals(current.get(0).getAttribute("aria-label"));
			});
		} catch (TimeoutException e) {
			return false;
		}
	}

	public void clickOnPreviusPageButton() {
		clickOnElement(previousPage);
	}

	public boolean isPage1Displayed() {
		return isElementDisplayed(page1);
	}

	public boolean isPage2Displayed() {
		return isElementDisplayed(page2);
	}

	// react-paginate labels the link "Page 2", or "Page 2 is your current page" once selected.
	public boolean hasSecondPage() {
		return isElementDisplayedQuick(By.xpath("//a[starts-with(@aria-label,'Page 2')]"), ABSENCE_CHECK_TIMEOUT);
	}

	public boolean isItemPerPage8Displayed() {
		return isElementDisplayed(itemPerPage8);
	}

	public void selectItemPerPageNumber() {
		clickOnElement(expandForPage);
		clickOnElement(itemNumber);
	}

	public boolean isItemPerPage16Displayed() {
		return isElementDisplayed(itemPerPage16);
	}

	public void clickOnViewButton() {
		clickOnElement(viewButton);
	}

	public boolean isHomeButtonDisplayed() {
		return isElementDisplayed(homeButton);
	}

	public boolean isSubTitleDisplayed() {
		return isElementDisplayed(subTitleButton);
	}

	public boolean isPolicyIdLabelDisplayed() {
		return isElementDisplayed(policyId);
	}

	public boolean isPolicyIdContextDisplayed() {
		return isElementDisplayed(policyIdContext);
	}

	public boolean isPolicyNameLabelDisplayed() {
		return isElementDisplayed(policyName);
	}

	public boolean isPolicyNameContextDisplayed() {
		return isElementDisplayed(policyNameContext);
	}

	public boolean isPolicyGroupLabelDisplayed() {
		return isElementDisplayed(policyGroup);
	}

	public boolean isPolicyGroupContextDisplayed() {
		return isElementDisplayed(policyGroupContext);
	}

	public boolean isPolicyDescriptionLabelDisplayed() {
		return isElementDisplayed(policyDescription);
	}

	public boolean isPolicyDescriptionContextDisplayed() {
		return isElementDisplayed(policyDescriptionContext);
	}

	public boolean isPolicyGroupDescriptionLabelDisplayed() {
		return isElementDisplayed(policyGroupDescriptionLabel);
	}

	public boolean isPolicyGroupDescriptionContextDisplayed() {
		return isElementDisplayed(policyGroupDescriptionContext);
	}

	public boolean isPolicyDataLabelDisplayed() {
		return isElementDisplayed(policyDataLabel);
	}

	public boolean isPolicyDataPreviewDisplayed() {
		return isElementDisplayed(policyDataPreviewButton);
	}

	public boolean isPolicyDataTitleDisplayed() {
		return isElementDisplayed(policyDataLabel);
	}

	public boolean isPolicyDataPopupDisplayed() {
		return isElementDisplayed(policyDataPopup);
	}

	public boolean isDownloadButtonDisplayed() {
		return isElementDisplayed(downloadButton);
	}

	public boolean isCloseButtonDisplayed() {
		return isElementDisplayed(previewCloseButton);
	}

	public void clickOnPolicyDataPreviewButton() {
		clickOnElement(policyDataPreviewButton);
	}

	public void clickOnDownloadButton() {
		clickOnElement(downloadButton);
	}

	public void clickOnPreviewCloseButton() {
		clickOnElement(previewCloseButton);
	}

	public boolean isPolicyStatusActivatedDisplayed() {
		return isElementDisplayed(activateStatus);
	}

	public boolean isPolicyStatusDeactivatedDisplayed() {
		return isElementDisplayed(deactivateStatus);
	}

	public void clickOnSubTitleButton() {
		clickOnElement(subTitleButton);
	}

	public void clickOnHomeButton() {
		clickOnElement(homeButton);
	}

	public void clickOnSelectStatusButton() {
		clickOnElement(statusFilter);
		clickOnElement(selectStatusButton);
	}

	public void clickOnExpandIcon() {
		clickOnElement(expandForPage);
	}

	public boolean isPolicyPublishButtonDisplayed() {
		return isElementDisplayed(policyPublishButton);
	}

	public boolean isPublishPopupDisplayed() {
		return isElementDisplayed(publishPopup);
	}

	public boolean isPublishPopupInfoTextDisplayed() {
		return isElementDisplayed(publishPopupInfoText);
	}

	public boolean isPublishPolicyButtonDisplayed() {
		return isElementDisplayed(publishPolicyButton);
	}

	public boolean isPublishCancelButtonDisplayed() {
		return isElementDisplayed(publishCancelButton);
	}

	public void clickOnPublishCancelButton() {
		clickOnElement(publishCancelButton);
	}

	public boolean isListOfPoliciesPageDisplayed() {
		return isElementDisplayed(listOfPolicies);
	}

	public void clickOnCloneButton() {
		clickOnElement(cloneButton);
	}

	public void selectPolicyGroupDropdownForClone(String value) {
		clickOnElement(clonePolicyGroupDropdown);
		enter(clonePolicyGroupsearchInput, value);
		By policyGroupOption = By.xpath("//span[normalize-space()='" + value + "']");
		click(policyGroupOption);
	}

	public boolean isPolicySavedAsDraftMessageDisplayed() {
		return isElementDisplayed(policySavedAsDraft);
	}

	public boolean isSaveAsDraftButtonEnabled() {
		return isElementEnabled(saveAsDraftButton);
	}

	public boolean isSaveAsDraftButtonEnabledQuick() {
		return isElementDisplayedQuick(By.id("create_policy_form_submit_btn"),
				ABSENCE_CHECK_TIMEOUT) && saveAsDraftButton.isEnabled();
	}

	public boolean waitForSaveAsDraftButtonEnabled() {
		try {
			new WebDriverWait(driver, SAVE_AS_DRAFT_ENABLE_TIMEOUT).until(driver -> saveAsDraftButton.isEnabled());
			return true;
		} catch (TimeoutException e) {
			return false;
		}
	}

	public boolean isSaveAsDraftButtonDisabled() {
		return isElementDisabled(saveAsDraftButton);
	}

	public void clickOnPolicyCancelButton() {
		clickOnElement(policyCancelButton);
	}

	public void clickOnPolicyClearButton() {
		clickOnElement(policyClearButton);
	}

	public boolean isPolicyDraftInfoMessageDisplayed() {
		return isElementDisplayed(policyDraftInfoMessage);
	}

	public String getDraftConfirmationDescriptionText() {
		return getTextFromLocator(draftConfirmationDescription).replaceAll("\\s+", " ").trim();
	}

	public String getDraftConfirmationHeaderText() {
		return getTextFromLocator(draftConfirmationHeader).trim();
	}

	public boolean isDraftConfirmationPublishButtonDisplayed() {
		return isElementDisplayed(draftConfirmationPublishButton);
	}

	public boolean isDraftConfirmationGoBackButtonDisplayed() {
		return isElementDisplayed(goBackButton);
	}

	public String getDraftConfirmationPublishButtonText() {
		return getTextFromLocator(draftConfirmationPublishButton).trim();
	}

	public String getDraftConfirmationGoBackButtonText() {
		return getTextFromLocator(goBackButton).trim();
	}

	public boolean isPublishButtonLeftOfGoBackButton() {
		return getElementLeftEdge(draftConfirmationPublishButton) < getElementLeftEdge(goBackButton);
	}

	public void clickOnDraftConfirmationPublishButton() {
		clickOnElement(draftConfirmationPublishButton);
	}

	public String describeDraftConfirmationButtons() {
		return (String) ((JavascriptExecutor) driver).executeScript(
				"var out=[];" + "document.querySelectorAll('button').forEach(function(b){"
						+ "  var r=b.getBoundingClientRect();"
						+ "  if(r.width>0 && r.height>0){"
						+ "    out.push('[id='+(b.id||'-')+\" text='\"+b.innerText.trim()+\"' left=\"+Math.round(r.left)+' disabled='+b.disabled+']');"
						+ "  }});" + "return out.join(' | ');");
	}

	public void clickOnProceedButton() {
		clickOnElement(proceedButton);
	}

	public boolean isClonePolicyPopupTitleDisplayed() {
	    By clonePolicyTitle = By.id("clone_policy_popup_title");
	    return isDisplayed(clonePolicyTitle);
	}

	public boolean isClonePolicyPopupTitleDisplayedQuick() {
		return isElementDisplayedQuick(By.id("clone_policy_popup_title"), ABSENCE_CHECK_TIMEOUT);
	}

	public boolean isClonePolicyInfoMessageDisplayed() {
		return isElementDisplayed(clonePolicyInfoMessage);
	}

	public boolean isClonePolicyGroupDropdownDisplayed() {
		return isElementDisplayed(clonePolicyGroupDropdown);
	}

	public void clickOnClonePolicyGroupDropdown() {
		clickOnElement(clonePolicyGroupDropdown);
	}

	public boolean isClonePolicyGroupSearchInputDisplayed() {
		return isElementDisplayed(clonePolicyGroupDropdownSearchInput);
	}

	public void searchPolicyGroupForClone(String value) {
		enter(clonePolicyGroupDropdownSearchInput, value);
	}

	public boolean isClonePolicyGroupNameDisplayed() {
		return isElementDisplayed(clonePolicyGroupName);
	}

	public boolean isClonePolicyGroupDescriptionDisplayed() {
		return isElementDisplayed(clonePolicyGroupDescription);
	}

	public void selectPolicyGroupForClone(String value) {
		clickOnElement(clonePolicyGroupDropdown);
		clickOnElement(clonePolicyGroupDropdownSearchInput);
		enter(clonePolicyGroupDropdownSearchInput, value);
		By policyGroupOption = By.xpath("//span[normalize-space()='" + value + "']");
		click(policyGroupOption);
	}

	public void selectPolicyGroupForClonePolicy(String value) {
		enter(clonePolicyGroupDropdownSearchInput, value);
		By policyGroupOption = By.xpath("//span[normalize-space()='" + value + "']");
		click(policyGroupOption);
	}

	public void selectValidPolicyGroupForClone(String value) {
		clickOnElement(clonePolicyGroupDropdown);
		clickOnElement(clonePolicyGroupDropdownSearchInput);
		enter(clonePolicyGroupDropdownSearchInput, value);
		By policyGroupOption = By.xpath("//span[normalize-space()='" + value + "']");
		click(policyGroupOption);
	}

	public boolean isClonePolicyButtonAvailable() {
		return isElementDisplayed(clonePolicyButton);
	}

	public boolean isClonePolicyCancelButtonAvailable() {
		return isElementDisplayed(clonePolicyCancelButton);
	}

	public boolean isClonePolicyButtonEnabled() {
		return isElementEnabled(clonePolicyButton);
	}

	public boolean isClonePolicyButtonEnabledQuick() {
		return isElementDisplayedQuick(By.id("clone_policy_button"),
				ABSENCE_CHECK_TIMEOUT) && clonePolicyButton.isEnabled();
	}

	public void clickOnClonePolicyButton() {
		clickOnElement(clonePolicyButton);
	}

	public void clickOnClonePolicyCloseButton() {
		clickOnElement(clonePolicyCloseButton);
	}

	public boolean isClonePolicyCancelButtonEnabled() {
		return isElementEnabled(clonePolicyCancelButton);
	}

	public boolean isClonePolicyCancelButtonEnabledQuick() {
		return isElementDisplayedQuick(By.id("clone_policy_cancel"),
				ABSENCE_CHECK_TIMEOUT) && clonePolicyCancelButton.isEnabled();
	}

	public boolean isClonePolicyCloseButtonEnabled() {
		return isElementEnabled(clonePolicyCloseButton);
	}

	public boolean isClonedSuccessMessageDisplayed() {
		return isElementDisplayed(cloneSuccessMessage);
	}

	public boolean isUpdatedPolicyGroupDisplayed() {
		return isElementDisplayed(updatedPolicyGroup);
	}

	public boolean isClonedPolicyStatusDraftDisplayed() {
		return isElementDisplayed(clonedPolicyStatusDraft);
	}

	public void clickOnClonePolicyCancelButton() {
		clickOnElement(clonePolicyCancelButton);
	}

	public boolean isAlreadyExistErrorMessageDisplayed() {
		return isElementDisplayed(alreadyExistErrorMessage);
	}

	public void clickOnCloseIcon() {
		clickOnElement(closeIcon);
	}

	public boolean isViewPolicyDetailsStatusDraftDisplayed() {
		return isElementDisplayed(viewPolicyStatusDraft);
	}

	public boolean isViewButtonEnabled() {
		return isElementEnabled(viewButton);
	}

	public boolean isDeactivatePolicyPopupDisplayed() {
		return isElementDisplayed(deactivatePolicyPopup);
	}

	public boolean isDeactivatePolicyPopupDisplayedQuick() {
		return isElementDisplayedQuick(By.xpath("//p[contains(text(), 'Do you want to deactivate Policy')]"),
				ABSENCE_CHECK_TIMEOUT);
	}

	public boolean isDeactivatePolicyPopupTitleDisplayed() {
		return isElementDisplayed(deactivatePolicyPopup);
	}

	public boolean isDeactivatePolicyInfoMessageDisplayed() {
		return isElementDisplayed(deactivatePolicyInfoMessage);
	}

	public boolean isPartnerPolicyLinkActivatedErrorDisplayed() {
		return isElementDisplayed(partnerPolicyLinkActivated);
	}

	public void clickOnAlertErrorOkButton() {
		clickOnElement(alertErrorOkButton);
	}

	public boolean isPartnerPolicyLinkPendingErrorDisplayed() {
		return isElementDisplayed(partnerPolicyLinkPending);
	}

	public boolean isDeactivateConfirmButtonAvailable() {
		return isElementDisplayed(deactivateConfirmButton);
	}

	public boolean isDeactivateCancelButtonAvailable() {
		return isElementDisplayed(deactivateCancelButton);
	}

	public void clickOnDeactivateCancelButton() {
		clickOnElement(deactivateCancelButton);
	}

	public boolean isEditButtonEnable() {
		return isElementEnabled(policyEditButton);
	}

	public void clickOnEditButton() {
		clickOnElement(policyEditButton);
	}

	public boolean isEditPolicyPageTitleDisplayed() {
		return isElementDisplayed(editPolicyPageTitle);
	}

	public boolean isPolicyNameBoxDisplayed() {
		return isElementDisplayed(policyNameBox);
	}

	public boolean isEditPolicyGroupDropdownValueDisplayed() {
		return isElementDisplayed(editPolicyGroupDropdownValue);
	}

	public boolean isEditPolicyNameValueDisplayed() {
		return isElementDisplayed(editPolicyNameValue);
	}

	public boolean isEditPolicyDescriptionValueDisplayed() {
		return isElementDisplayed(editPolicyDescriptionValue);
	}

	public boolean isEditPolicyDataContextDisplayed() {
		return isElementDisplayed(editPolicyDataContext);
	}

	public boolean isReUploadPolicyDataLabelDisplayed() {
		return isElementDisplayed(reuploadPolicyDataLabel);
	}

	public boolean isReuploadButtonDisplayed() {
		return isElementDisplayed(reUploadButton);
	}

	public boolean isPolicyDescriptionBoxDisplayed() {
		return isElementDisplayed(policyDescriptionBox);
	}

	public boolean isEditPolicyClearButtonDisplayed() {
		return isElementDisplayed(undoChangesButton);
	}

	public boolean isEditPolicyCancelButtonDisplayed() {
		return isElementDisplayed(editPolicyFormCancelButton);
	}

	public boolean isEditPolicySubmitButtonDisplayed() {
		return isElementDisplayed(editPolicyFormSubmitButton);
	}

	public boolean isEditPolicySuccessTitleDisplayed() {
		return isElementDisplayed(editPolicySuccessTitle);
	}

	public boolean isEditPolicySuccessSubTitleDisplayed() {
		return isElementDisplayed(editPolicySuccessSubTitle);
	}

	public boolean isEditSuccessGoBackButtonEnabled() {
		return isElementEnabled(editSuccessGoBackButton);
	}

	public boolean isEditSuccessHomeButtonEnabled() {
		return isElementEnabled(editSuccessHomeButton);
	}

	public void clickOnEditPolicyFormCancelButton() {
		clickOnElement(editPolicyFormCancelButton);
	}

	public void clickOnEditPolicyFormSubmitButton() {
		clickOnElement(editPolicyFormSubmitButton);
	}

	public boolean isChangesLostConfirmationMessageDisplayed() {
		return isElementDisplayed(confirmationMessage);
	}

	public void clickOnChangesLostProceedButton() {
		clickOnElement(changesLostProceedButton);
	}

	public void clickOnChangesLostCancelButton() {
		clickOnElement(changesLostCancelButton);
	}

	public void clickOnUndoChangesButton() {
		clickOnElement(undoChangesButton);
	}

	public boolean isSpecialCharactersAreNotAllowedErrorMessageDisplayed() {
		return isElementDisplayed(specialCharactersAreNotAllowedErrorMessage);
	}

	public boolean isEditPolicySubmitButtonEnabled() {
		return isElementEnabled(editPolicyFormSubmitButton);
	}

	public boolean isInvalidInfoInPolicyDataErrorDisplayed() {
		return isElementDisplayed(invalidInfoInPolicyData);
	}

	public boolean isPolicyGroupNotActiveErrorDisplayed() {
		return isElementDisplayed(policyGroupNotActiveMessage);
	}

	public boolean isNoPolicyGroupFoundDisplayed() {
		return isElementDisplayed(noPolicyGroupFound);
	}

	public void clearClonePolicyGroupDropdownValue() {
		clearTextBox(clonePolicyGroupDropdownSearchInput);
	}

	public void selectDeactivatedPolicyGroupInDropdown(String policyGroupValue) {
		clickOnElement(policyGroupDropdown);
		enter(policyGroupDropdownSearchInput, policyGroupValue);
	}

}