package test;

import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import junit.framework.Assert;

public class Webtablefilter {

	public static void main(String[] args) {
		
      System.setProperty("webdriver.chrome.driver", "D:\\chromedriver-win64\\chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(5,TimeUnit.SECONDS);
	
		
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/offers");
		
		driver.findElement(By.id("search-field")).sendKeys("Rice");
		
	     List<WebElement>veggielist=driver.findElements(By.xpath("//tr/td[1]"));
	     
	     List<WebElement>filterdlist=veggielist.stream().filter(veggies->veggies.getText().contains("Rice")).collect(Collectors.toList());
	
        Assert.assertEquals(veggielist.size(),filterdlist.size());
	
	}

}
