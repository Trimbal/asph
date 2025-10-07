package habillage;

import java.util.MissingResourceException;
import java.util.ResourceBundle;

public class Proprietes {
	
	private static final String ENV_NAME = "habillage.env";
	private static final ResourceBundle RESOURCE_ENV = ResourceBundle.getBundle(ENV_NAME);
	private static String defaultEnv = "DEV";
	private static String BUNDLE_NAME = "habillage.proprietes";
	//private static ResourceBundle RESOURCE_BUNDLE = ResourceBundle.getBundle(BUNDLE_NAME);

	public Proprietes() {
	}
/*
	public static String getString(String key) {
		try {
			return RESOURCE_BUNDLE.getString(key);
		} catch (MissingResourceException e) {
			return '!' + key + '!';
		}
	}*/

	public static String getString(String key) {
		try {
			return getRessource().getString(key);

		} catch (MissingResourceException e) {
			commun.Log.error("erreur dans habillage.Proprietes.getString() : "+e);
			return '!' + key + '!';
		}
	}
	
	public static String getEnv() {
		try {
			return "_" + RESOURCE_ENV.getString("habillage.env");
		} catch (MissingResourceException e) {
			commun.Log.error("dans habillage.Proprietes.getEnv(), le fichier habillage.env n'a pas été trouvé. Utilisation du fichier de proprietes par defaut.");
			return "";
		}
	}
		
	private static ResourceBundle getRessource() {
		return ResourceBundle.getBundle(BUNDLE_NAME + getEnv());
	}
}

/*
import java.util.MissingResourceException;
import java.util.ResourceBundle;

public class Proprietes {
	
	private static final String BUNDLE_NAME = "habillage.proprietes";
	private static final ResourceBundle RESOURCE_BUNDLE = ResourceBundle.getBundle(BUNDLE_NAME);	
	
	public Proprietes() {
	}

	public static String getString(String key) {
		try {
			return RESOURCE_BUNDLE.getString(key);
		} catch (MissingResourceException e) {
			return '!' + key + '!';
		}
	}
	
	public static void main (String[] args)
	{
		System.out.println ("test");
	}
}

*/