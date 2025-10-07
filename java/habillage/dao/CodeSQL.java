package habillage.dao;

import java.util.MissingResourceException;
import java.util.ResourceBundle;

public class CodeSQL {
	private static final String BUNDLE_NAME = "habillage.dao.codeSQL"; //$NON-NLS-1$

	private static final ResourceBundle RESOURCE_BUNDLE = ResourceBundle.getBundle(BUNDLE_NAME);

	private CodeSQL() {
	}

	public static String getString(String key) {
		try {
			return RESOURCE_BUNDLE.getString(key);
		} catch (MissingResourceException e) {
			return '!' + key + '!';
		}
	}
}
