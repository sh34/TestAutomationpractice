package Config;

import java.util.Properties;
import java.io.InputStream;

public class ConfigManager {

    private static Properties configProps;
    private static Properties envProps;

    static {
    
    	InputStream inStream  = ConfigManager.class.getClassLoader().getResourceAsStream("Config.properties");

    	if (inStream == null) {
    	    throw new RuntimeException(
    	        "Config.properties not found in classpath");
    	}
        configProps = PropertyReader.loadPropertyFile("Config.properties");

        String environment = configProps.getProperty("environment");
        
        System.out.println("configProps = " + configProps);
        
        envProps =
                PropertyReader.loadPropertyFile(environment + ".properties");
        
        
        System.out.println("configProps = " + configProps);
        System.out.println("envProps = " + envProps);
    }

    
    public static String getBrowser() {
        return configProps.getProperty("browser");
    }

    public static boolean isHeadless() {
        return Boolean.parseBoolean(
                configProps.getProperty("headless"));
    }

    public static String getBaseUrl() {
        return envProps.getProperty("baseUrl");
    }

    public static String getUsername() {
        return envProps.getProperty("username");
    }

    public static String getPassword() {
        return envProps.getProperty("password");
    }
}