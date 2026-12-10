package io.mosip.testrig.pmpuiv2.utility;

import java.lang.reflect.Field;

import io.mosip.testrig.pmpuiv2.kernel.util.ConfigManager;
import io.mosip.testrig.pmpuiv2.locale.LocaleTextAra;
import io.mosip.testrig.pmpuiv2.locale.LocaleTextEng;
import io.mosip.testrig.pmpuiv2.locale.LocaleTextFra;

public final class LocalizedText {

	private LocalizedText() {
	}

	public static boolean matches(String actual, String... accepted) {
		if (actual == null || accepted == null) {
			return false;
		}
		String trimmed = actual.replaceAll("\\s+", " ").trim();
		for (String value : accepted) {
			if (value != null && trimmed.equals(value.replaceAll("\\s+", " ").trim())) {
				return true;
			}
		}
		return false;
	}

	public static boolean matchesCurrentLanguage(String actual, String... resourceKeys) {
		if (resourceKeys == null) {
			return false;
		}
		String[] accepted = new String[resourceKeys.length];
		for (int index = 0; index < resourceKeys.length; index++) {
			accepted[index] = getCurrentLanguageText(resourceKeys[index]);
		}
		return matches(actual, accepted);
	}

	private static String getCurrentLanguageText(String resourceKey) {
		Class<?> localeClass = "fra".equalsIgnoreCase(ConfigManager.getloginlang()) ? LocaleTextFra.class
				: "ara".equalsIgnoreCase(ConfigManager.getloginlang()) ? LocaleTextAra.class
				: LocaleTextEng.class;
		try {
			Field field = localeClass.getField(resourceKey);
			return (String) field.get(null);
		} catch (NoSuchFieldException | IllegalAccessException e) {
			throw new IllegalArgumentException("Unknown localized text resource: " + resourceKey, e);
		}
	}
}
