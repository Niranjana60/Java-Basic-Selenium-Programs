package test;

import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignmentwindowhandle {

	public static void main(String[] args) throws InterruptedException {
		 System.setProperty("webdriver.chrome.driver", "D:\\chromedriver-win64\\chromedriver.exe");
			
			WebDriver driver = new ChromeDriver();
			
			driver.manage().timeouts().implicitlyWait(5,TimeUnit.SECONDS);
			
			driver.get("https://the-internet.herokuapp.com");
			
			driver.manage().window().maximize();
			
			JavascriptExecutor js = (JavascriptExecutor) driver;
			
			js.executeScript("window.scrollBy(0, 500)");
			
			driver.findElement(By.linkText("Multiple Windows")).click();
			
			driver.findElement(By.linkText("Click Here")).click();
			
			Set<String>windows=driver.getWindowHandles();
			
			Iterator<String> it = windows.iterator();
			
			String parentid = it.next();
			
			System.out.println(parentid);
			
			String childid = it.next();
			
			System.out.println(childid);
			
			driver.switchTo().window(childid);
			
			Thread.sleep(1000);
			
		  // WebElement text = driver.findElement(By.xpath("//[contains(text(),'New Window')]"))
			
			String text = driver.findElement(By.xpath("/html/body/div/h3")).getText();
			
		    System.out.println(text);
		    
		    driver.switchTo().window(parentid);
		    
		    String parentwindowtext = driver.findElement(By.xpath("//h3[normalize-space()='Opening a new window']")).getText();
		    
		    System.out.println(parentwindowtext);
		    
		 
		    
		    Thread.sleep(1000);
			driver.close();
		   
		   
			
	}

}
