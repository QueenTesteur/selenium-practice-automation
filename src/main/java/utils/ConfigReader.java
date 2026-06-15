package utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {

    private static final Properties config = new Properties();
    private static final Properties testData = new Properties();

    static {
        loadFile(config, "config.properties");
        loadFile(testData, "testdata.properties");
    }

    private static void loadFile(Properties props, String fileName) {
        try (InputStream in = ConfigReader.class.getClassLoader().getResourceAsStream(fileName)) {
            if (in == null) {
                throw new RuntimeException(fileName + " introuvable dans le classpath");
            }
            props.load(in);
        } catch (IOException e) {
            throw new RuntimeException("Erreur lors du chargement de " + fileName, e);
        }
    }

    public static String get(String key) {
        String value = config.getProperty(key);
        if (value == null) throw new RuntimeException("Clé introuvable dans config.properties : " + key);
        return value;
    }

    public static String getData(String key) {
        String value = testData.getProperty(key);
        if (value == null) throw new RuntimeException("Clé introuvable dans testdata.properties : " + key);
        return value;
    }

    public static int getInt(String key) {
        return Integer.parseInt(get(key));
    }
}
