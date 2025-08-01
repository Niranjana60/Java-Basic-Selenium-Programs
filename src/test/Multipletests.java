package test;

import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Multipletests {

	public static void main(String[] args) throws InterruptedException {
		
     System.setProperty("webdriver.chrome.driver", "D:\\chromedriver-win64\\chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(5,TimeUnit.SECONDS);
		
		driver.get("http://qaclickacademy.com/practice.php");
		
		driver.manage().window().maximize();
		
		System.out.println(driver.findElements(By.tagName("a")).size());
		
		JavascriptExecutor js = (JavascriptExecutor)driver;
		
		js.executeScript("window.scrollTo(0, document.body.scrollHeight)");
		
       WebElement footerdriver = driver.findElement(By.id("gf-BIG"));
       
       System.out.println(footerdriver.findElements(By.tagName("a")).size());
       
     //to find count of links in first column
       
       WebElement columndriver = footerdriver.findElement(By.xpath("//table/tbody/tr/td/ul"));
       
       System.out.println(columndriver.findElements(By.tagName("a")).size());
        
       for(int i =1;i<columndriver.findElements(By.tagName("a")).size();i++) 
       {   
    	  String clickonlink = Keys.chord(Keys.CONTROL,Keys.ENTER);
    	   columndriver.findElements(By.tagName("a")).get(i).sendKeys(clickonlink);	
    	   
    	   Thread.sleep(5000L);
       }
    	  Set<String>abc= driver.getWindowHandles();
    	  
    	  Iterator<String>it=abc.iterator();
    	  
    	  while(it.hasNext()) {
    		  driver.switchTo().window(it.next());
    		  
    		  System.out.println(driver.getTitle());
    		  
    		  driver.close();
    	  }
    	  
    	  
       }
		
		
	}


