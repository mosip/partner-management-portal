package io.mosip.testrig.pmpuiv2.pages;

import java.time.Duration;
import java.util.List;
import java.util.NoSuchElementException;

import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.mosip.testrig.pmpuiv2.utility.GlobalConstants;

public class MapBiometricExtractorProviderPage extends BasePage {

	@FindBy(id = "page_title")
	private WebElement pageTitle;

	@FindBy(id = "title_back_icon")
	private WebElement titleBackIcon;

	@FindBy(id = "map_bio_extractor_provider_mandatory_mapping_msg")
	private WebElement mandatoryMappingBanner;

	@FindBy(id = "map_bio_extractor_provider_modality_1_dropdown_btn")
	private WebElement firstModalityDropdown;

	@FindBy(css = "[id^='map_bio_extractor_provider_modality_1_option']")
	private List<WebElement> firstModalityOptions;

	@FindBy(id = "map_bio_extractor_provider_modality_2_dropdown_btn")
	private WebElement secondModalityDropdown;

	@FindBy(css = "[id^='map_bio_extractor_provider_modality_2_option']")
	private List<WebElement> secondModalityOptions;

	@FindBy(id = "map_bio_extractor_provider_config_1_dropdown_btn")
	private WebElement firstProviderDropdown;

	@FindBy(id = "map_bio_extractor_provider_config_1_search_input")
	private WebElement firstProviderSearchInput;

	@FindBy(css = "[id^='map_bio_extractor_provider_config_1_option']")
	private List<WebElement> firstProviderOptions;

	@FindBy(css = "button[disabled] span")
	private List<WebElement> readOnlyFieldValues;

	@FindBy(id = "map_bio_extractor_provider_config_1_no_data_available")
	private WebElement firstProviderNoData;

	@FindBy(id = "map_bio_extractor_provider_add_more_btn_0")
	private WebElement addMoreButton;

	@FindBy(id = "map_bio_extractor_provider_clear_btn")
	private WebElement clearButton;

	@FindBy(id = "map_bio_extractor_provider_cancel_btn")
	private WebElement cancelButton;

	@FindBy(id = "map_bio_extractor_provider_submit_btn")
	private WebElement saveAndProceedButton;

	@FindBy(id = "map_bio_extractor_save_confirm_title")
	private WebElement saveConfirmTitle;

	@FindBy(id = "map_bio_extractor_save_confirm_submit")
	private WebElement saveConfirmButton;

	@FindBy(css = "[id^='policy_requests_ovp_map_biometric_extractor_']")
	private WebElement mapBiometricExtractorAction;

	@FindBy(id = "partner_list_item1")
	private WebElement firstPolicyRequestRow;

	@FindBy(id = "partner_list_view1")
	private WebElement firstPolicyRequestAction;

	@FindBy(xpath = "//label[normalize-space(.)='Partner ID*']/following-sibling::button[1]")
	private WebElement partnerIdValue;

	@FindBy(xpath = "//label[normalize-space(.)='Partner Type*']/following-sibling::button[1]")
	private WebElement partnerTypeValue;

	@FindBy(xpath = "//label[normalize-space(.)='Policy Name*']/following-sibling::button[1]")
	private WebElement policyNameValue;

	@FindBy(xpath = "//label[normalize-space(.)='Biometric Extractor Provider Name*']/following-sibling::button[1]")
	private WebElement providerNameValue;

	@FindBy(xpath = "//label[normalize-space(.)='Biometric Extractor Provider Version*']/following-sibling::button[1]")
	private WebElement providerVersionValue;

	public MapBiometricExtractorProviderPage(WebDriver driver) {
		super(driver);
	}

	public String waitUntilPageTitle(String expectedTitle) {
		return new WebDriverWait(driver, Duration.ofSeconds(20)).until(webDriver -> {
			String title = getTextFromLocator(pageTitle);
			return expectedTitle.equals(title == null ? "" : title.trim()) ? title.trim() : null;
		});
	}

	public String getPageTitle() {
		return getTextFromLocator(pageTitle).trim();
	}

	public String getMandatoryMappingBanner() {
		return getTextFromLocator(mandatoryMappingBanner).trim();
	}

	public boolean isMandatoryMappingBannerDisplayed() {
		return isElementDisplayed(mandatoryMappingBanner);
	}

	public boolean isReadOnlyValueDisplayed(String value) {
		for (WebElement fieldValue : readOnlyFieldValues) {
			String text = getTextFromLocator(fieldValue);
			if (text != null && value.equals(text.trim())) {
				return true;
			}
		}
		return false;
	}

	public String getPartnerId() {
		return getTextFromLocator(partnerIdValue).trim();
	}

	public String getPartnerType() {
		return getTextFromLocator(partnerTypeValue).trim();
	}

	public String getPolicyName() {
		return getTextFromLocator(policyNameValue).trim();
	}

	public boolean isSaveAndProceedDisabled() {
		return isElementDisabled(saveAndProceedButton);
	}

	public void openFirstModalityDropdown() {
		clickOnElement(firstModalityDropdown);
	}

	public boolean isModalityOptionDisplayed(int row, String modality) {
		for (WebElement option : modalityOptions(row)) {
			if (optionShowsModality(option, modality)) {
				return true;
			}
		}
		return false;
	}

	public void openModalityDropdown(int row) {
		clickOnElement(row == 1 ? firstModalityDropdown : secondModalityDropdown);
	}

	public void selectModality(int row, String modality) {
		openModalityDropdown(row);
		for (WebElement option : modalityOptions(row)) {
			if (optionShowsModality(option, modality)) {
				clickOnElement(option);
				return;
			}
		}
		throw new NoSuchElementException("Biometric modality was not offered: " + modality);
	}

	public String getFirstModalityText() {
		return getTextFromLocator(firstModalityDropdown).trim();
	}

	public void openFirstProviderDropdown() {
		clickOnElement(firstProviderDropdown);
	}

	public void selectFirstProvider() {
		clickOnElement(firstProviderOptions.get(0));
	}

	public void selectProviderConfiguration(String configurationName) {
		clickOnElement(firstProviderDropdown);
		enter(firstProviderSearchInput, configurationName);
		for (WebElement option : firstProviderOptions) {
			String optionText = getTextFromLocator(option);
			if (optionText != null && configurationName.equalsIgnoreCase(optionText.trim())) {
				clickOnElement(option);
				return;
			}
		}
		throw new NoSuchElementException("Biometric extractor configuration was not offered: " + configurationName);
	}

	public String waitUntilFirstProviderConfigurationSelected() {
		return new WebDriverWait(driver, Duration.ofSeconds(20)).until(webDriver -> {
			String configuration = getTextFromLocator(firstProviderDropdown);
			if (configuration == null) {
				return null;
			}
			configuration = configuration.trim();
			return configuration.isEmpty()
					|| GlobalConstants.SELECT_BIOMETRIC_PROVIDER.equals(configuration) ? null : configuration;
		});
	}

	public boolean isFirstProviderListEmpty() {
		return isElementDisplayedQuick(firstProviderNoData, ABSENCE_CHECK_TIMEOUT);
	}

	public String getProviderName() {
		return getTextFromLocator(providerNameValue).trim();
	}

	public String getProviderVersion() {
		return getTextFromLocator(providerVersionValue).trim();
	}

	public void clickAddMore() {
		clickOnElement(addMoreButton);
	}

	public void clickClearForm() {
		clickOnElement(clearButton);
	}

	public void clickCancel() {
		clickOnElement(cancelButton);
	}

	public void clickSaveAndProceed() {
		clickOnElement(saveAndProceedButton);
	}

	public boolean isSaveConfirmationDisplayed() {
		return isElementDisplayedQuick(saveConfirmTitle, ABSENCE_CHECK_TIMEOUT);
	}

	public void confirmSave() {
		clickOnElement(saveConfirmButton);
	}

	public void clickTitleBack() {
		clickOnElement(titleBackIcon);
	}

	public void openFirstPolicyRequestAction() {
		clickOnElement(firstPolicyRequestAction);
	}

	public boolean isMapBiometricExtractorActionDisplayed() {
		return isElementDisplayedQuick(mapBiometricExtractorAction, ABSENCE_CHECK_TIMEOUT);
	}

	public boolean isMapBiometricExtractorActionDisabled() {
		// Loading and permanently disabled both use pointer-events-none. Require the
		// disabled state to hold so a brief eligibility-loading flash cannot pass.
		Duration hold = Duration.ofSeconds(3);
		final long[] disabledSinceMillis = { 0L };
		try {
			new WebDriverWait(driver, Duration.ofSeconds(30)).until(webDriver -> {
				if (!isElementDisplayedQuick(mapBiometricExtractorAction, ABSENCE_CHECK_TIMEOUT)) {
					disabledSinceMillis[0] = 0L;
					return null;
				}
				String value = mapBiometricExtractorAction.getAttribute("class");
				boolean disabled = value != null && value.contains("pointer-events-none");
				if (!disabled) {
					disabledSinceMillis[0] = 0L;
					return null;
				}
				long now = System.currentTimeMillis();
				if (disabledSinceMillis[0] == 0L) {
					disabledSinceMillis[0] = now;
					return null;
				}
				return now - disabledSinceMillis[0] >= hold.toMillis() ? "disabled" : null;
			});
			return true;
		} catch (TimeoutException timeout) {
			return false;
		}
	}

	public void openMapBiometricExtractorAction() {
		clickOnElement(mapBiometricExtractorAction);
	}

	public String getFirstPolicyRequestRowText() {
		return getTextFromLocator(firstPolicyRequestRow).trim();
	}

	private List<WebElement> modalityOptions(int row) {
		return row == 1 ? firstModalityOptions : secondModalityOptions;
	}

	private boolean optionShowsModality(WebElement option, String modality) {
		return isElementDisplayedQuick(option, ABSENCE_CHECK_TIMEOUT)
				&& modality.equalsIgnoreCase(getTextFromLocator(option).trim());
	}
}
