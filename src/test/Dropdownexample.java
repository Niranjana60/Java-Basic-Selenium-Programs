package test;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import junit.framework.Assert;

public class Dropdownexample {

	public static void main(String[] args) throws InterruptedException {
		 System.setProperty("webdriver.chrome.driver", "D:\\chromedriver-win64\\chromedriver.exe");
			
			WebDriver driver = new ChromeDriver();
			
			driver.manage().timeouts().implicitlyWait(5,TimeUnit.SECONDS);
			
			driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
			
			driver.manage().window().maximize();
			
			Thread.sleep(1000);
			
			driver.findElement(By.id("ctl00_mainContent_chk_StudentDiscount")).click();
			
			System.out.println(driver.findElement(By.id("ctl00_mainContent_chk_StudentDiscount")).isSelected());
			
			//Assert.assertFalse(driver.findElement(By.id("ctl00_mainContent_chk_StudentDiscount")).isSelected());
			
			List <WebElement> checkbox = driver.findElements(By.xpath("//input[@type ='checkbox']"));
			
			System.out.println(checkbox.size());
			
			driver.close();

	}

}
