package genericutillity;


import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/**
 * this is an utility class to work with properties file
 * @author asp
 * @version 25-08-2025
 */
/**
 * this is generic method to 
 */

public class PropertiesUtility {
	public String getDataFromPropertiesFile(String key)throws IOException
	{
	FileInputStream fis=new FileInputStream(IPathUtility.propertiesPath);
	Properties prop=new Properties();
	prop.load(fis);
	String value=prop.getProperty(key);
	return value;
	}

}
