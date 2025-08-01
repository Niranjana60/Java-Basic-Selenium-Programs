package test;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Actionclasssecondexample {

	public static void main(String[] args) {
	System.setProperty("webdriver.chrome.driver", "D:\\chromedriver-win64\\chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.amazon.in/");
		
		driver.manage().window().maximize();
		
		WebElement sendkeys = driver.findElement(By.id("twotabsearchtextbox"));
		
		Actions a = new Actions(driver);
		
		a.moveToElement(sendkeys).click().keyDown(Keys.SHIFT).sendKeys("hello").build().perform();

	}

}
