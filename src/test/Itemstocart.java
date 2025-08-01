package test;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Itemstocart {

	public static void main(String[] args) throws InterruptedException {
		 System.setProperty("webdriver.chrome.driver", "D:\\chromedriver-win64\\chromedriver.exe");
			
			WebDriver driver = new ChromeDriver();
			
			String [] names = {"Cucumber","Brocolli","Beetroot"};
			
			driver.manage().timeouts().implicitlyWait(5,TimeUnit.SECONDS);
			
			driver.get("https://rahulshettyacademy.com/seleniumPractise/");
			
			driver.manage().window().maximize();
			
			Thread.sleep(1000);
			
			List<WebElement>products=driver.findElements(By.cssSelector("h4.product-name"));
			
			for(int i=0;i<products.size();i++) 
			{
				String name = products.get(i).getText();
			
			
			if(name.contains("Cucumber")) 
			{
				driver.findElement(By.xpath("//button[text() = 'ADD TO CART']")).click();
				break;
			}
				
			}

	}

}
