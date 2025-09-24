package Pratice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import genericutillity.SeleniumUtility;

public class FacebookSeanario {

	public static void main(String[] args) throws InterruptedException {
		SeleniumUtility sUtil=new SeleniumUtility();
		WebDriver driver=new ChromeDriver();
		sUtil.maximizeWindow(driver);
		sUtil.impilicityWait(driver, 15);
		sUtil.getaplication(driver, "https://www.facebook.com/");
		WebElement ele=driver.findElement(By.xpath("//input[@type='text']"));
		Thread.sleep(1000);
		ele.sendKeys("robin@gmail.com");
		Thread.sleep(1000);
		driver.navigate().refresh();
		ele.sendKeys("rolex@gmail.com");
		
	}

}
