package test;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Autosuggestdropdown {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
      System.setProperty("webdriver.chrome.driver", "D:\\chromedriver-win64\\chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(5,TimeUnit.SECONDS);
		
		driver.get("http://qaclickacademy.com/practice.php");
		
		driver.manage().window().maximize();
		
		driver.findElement(By.id("autocomplete")).sendKeys("Ind");
		
		Thread.sleep(2000);
		
		driver.findElement(By.id("autocomplete")).sendKeys(Keys.DOWN);
		
		driver.findElement(By.id("autocomplete")).sendKeys(Keys.DOWN);
		
		
		System.out.println(driver.findElement(By.id("autocomplete")).getAttribute("value"));
		

	}

}
