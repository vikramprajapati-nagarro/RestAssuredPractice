package Utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

    public static String readConfig(String key) throws IOException {

        Properties properties = new Properties();
        FileInputStream file = new FileInputStream("src/test/resources/config.properties");
        properties.load(file);

        return (properties.getProperty(key));
    }
}
