package test;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Webtablesassignment {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "D:\\chromedriver-win64\\chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(5,TimeUnit.SECONDS);
		
		driver.get("http://qaclickacademy.com/practice.php");
		
		driver.manage().window().maximize();
		
		JavascriptExecutor js = (JavascriptExecutor)driver;
		
		js.executeScript("window.scrollBy(0,550)");// TODO Auto-generated method stub
        
		WebElement table = driver.findElement(By.id("product"));
		
		//driver.findElements(By.tagName("tr")).size();
		
		System.out.println(table.findElements(By.tagName("tr")).size());
		
	    var columncount = 	(table.findElements(By.tagName("tr")).get(0).findElements(By.tagName("th")).size());
	
	    System.out.println(columncount);
	
	    List<WebElement>secondrow =table.findElements(By.tagName("tr")).get(2).findElements(By.tagName("td"));
	
	    System.out.println(secondrow.get(0).getText());
	
	    System.out.println(secondrow.get(1).getText());
	
	    System.out.println(secondrow.get(2).getText());
		
		
	}

}
