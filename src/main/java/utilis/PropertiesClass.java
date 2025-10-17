package utilis;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

public class PropertiesClass {

    // Method to get a property value by key (returns default value if not found)
    public static String getProperty(String key) {
    	 Properties properties = new Properties();
         try {
             // Load properties from the file
             FileInputStream input = new FileInputStream("src/test/resources/properties/TestData.properties");
             properties.load(input);
             
             // Retrieve the property by key
             String value = properties.getProperty(key);
             
             // Close the input stream
             input.close();
             
             // Return the value (null if not found)
             return value;
         } catch (IOException e) {
             e.printStackTrace();
             return null;  // Return null if there's an error or file not found
         }
     }
    }
