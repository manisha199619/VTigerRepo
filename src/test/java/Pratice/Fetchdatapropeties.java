package Pratice;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import genericutillity.PropertiesUtility;

public class Fetchdatapropeties {

	public static void main(String[] args) throws IOException   {
	WebDriver driver=new ChromeDriver();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.manage().window().maximize();
//	FileInputStream fis= new FileInputStream("C:\\Users\\Admin\\Desktop\\test.properties");
//	Properties prop=new Properties();
//	prop.load(fis);
//	String URL=prop.getProperty("url");
	PropertiesUtility pUtil=new PropertiesUtility();
	String URL=pUtil.getDataFromPropertiesFile("url");
	driver.get(URL);
//	String uname=prop.getProperty("username");
//	String pn=prop.getProperty("password");
	String uname=pUtil.getDataFromPropertiesFile("username");
	String pn=pUtil.getDataFromPropertiesFile("password");
	System.out.println(uname);
	System.out.println(pn);
	

	}

}
