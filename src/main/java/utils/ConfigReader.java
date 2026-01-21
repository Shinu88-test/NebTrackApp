package utils;

import java.io.InputStream;
import java.util.Properties;


public class ConfigReader {
	

	private static Properties properties = new Properties();

    static {
        try {
         //   String env = System.getProperty("env", "dev");
            String file = "config" + ".properties";

            InputStream is =
                ConfigReader.class
                    .getClassLoader()
                    .getResourceAsStream(file);

            if (is == null) {
                throw new RuntimeException("Config file not found: " + file);
            }

            properties.load(is);

        } catch (Exception e) {
            throw new RuntimeException("Failed to load config", e);
        
}
}
    
    public static String get(String key) {
        return System.getProperty(key, properties.getProperty(key));
    }
}