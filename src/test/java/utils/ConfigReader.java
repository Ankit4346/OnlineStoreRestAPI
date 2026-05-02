package utils;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

	Properties properties;
	String filePath=".//src//test//resources//config.properties";
	
	public ConfigReader() throws FileNotFoundException, IOException {
		
		properties = new Properties();
		try(FileInputStream fis=new FileInputStream(filePath)){
			properties.load(fis);			
		}	
		catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to load config.properties file");
        }	
	}
	
	public String getProperty(String key) {
		
		return properties.getProperty(key);
	}
	
     public int getIntProperty(String key) {
		
		return Integer.parseInt(properties.getProperty(key));
	}
	
	
}
