package habillage;

import java.net.URL;
import java.util.Hashtable;
import java.util.MissingResourceException;
import java.util.ResourceBundle;

import org.apache.log4j.BasicConfigurator;
import org.apache.log4j.Logger;
import org.apache.log4j.PropertyConfigurator;

public class Log extends commun.Log {

/*

 */
	
	
	
	private static Hashtable loggers = new Hashtable();
	private static boolean hasConfig = false;
	private static Object nullObject = new Object();

	private static final String ENV_NAME = "habillage.env";
	private static final ResourceBundle RESOURCE_ENV = ResourceBundle.getBundle(ENV_NAME);
	private static String defaultEnv = "DEV";
	private static String BUNDLE_NAME = "habillage.proprietes";
	
	public Log() {
		// TODO Auto-generated constructor stub
	}
	

    private static void getConfiguration() {
    	try {
        if (!hasConfig) {
            synchronized (loggers.getClass()) {
               
/*
                URL url =GestionPia.class.getClassLoader().getResource("log4j.properties");
                
               
                if (url == null) {
                    System.err.println(
                        "Fichier de propriétés du logger non trouvé");
                    BasicConfigurator.configure();
                } else {
                	
                	System.out.println(url.toString());
                	*/
                    hasConfig = true;
                //   PropertyConfigurator.configure(url);
                //	PropertyConfigurator.configure("C:\\développement\\piaweb\\src\\habillage\\log_pia.properties");
                //    System.out.println("Emplacement classe "+GestionPia.class..getResource("log_pia.properties"));
                //	PropertyConfigurator.configure("log_pia.properties");
                	PropertyConfigurator.configure(Proprietes.getString("log"));
                	System.out.println("fich log"+Proprietes.getString("log"));
                	/*
               }
               */
            }
        }
    	}
    	catch (Exception e)
    	{
    		System.out.println("log4j non trouvé");
    	}
    }

    private static Logger getLogger(Object o) {
        habillage.Log.getConfiguration();
        
        Logger l = (Logger) loggers.get(o.getClass().getName());
        
        if (l == null) {
            synchronized (loggers.getClass()) {
                l = (Logger) loggers.get(o.getClass().getName());

                if (l == null) {
                    l = (Logger) Logger.getLogger(o.getClass().getName());
                    loggers.put(o.getClass().getName(), l);
                }
            }
        }
        
        return l;
        
    }
    public static void info(Object o, String message) {
        Logger l = getLogger(o);

        if (l.isInfoEnabled()) {
            String head = o.getClass().getName() + " > ";
            l.info(head + message);
            System.out.println("LogAndré "+head+message);
        }
    }


    public static void error(String message) {
        error(nullObject, message);
    }

    public static void error(Object o, String message) {
		Logger l = habillage.Log.getLogger(o);
      //  if (l.isEnabledFor(Level.ERROR)) {
            String head = o.getClass().getName() + " > ";
            l.error(head+ message);
            System.out.println("André "+ head+ message + " : "+ l.getClass().getCanonicalName());
      //  }
    }


	private static String getEnv() {
		try {
			return "_" + RESOURCE_ENV.getString("habillage.env");
		} catch (MissingResourceException e) {
			habillage.Log.error("dans habillage.Proprietes.getEnv(), le fichier habillage.env n'a pas été trouvé. Utilisation du fichier de proprietes par defaut.");
			return "";
		}
	}
		
	private static ResourceBundle getRessource() {
		return ResourceBundle.getBundle(BUNDLE_NAME + getEnv());
	}

}
