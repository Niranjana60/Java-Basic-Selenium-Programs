package test;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Windowhandleexample {

	public static void main(String[] args) throws InterruptedException {
		
    System.setProperty("webdriver.chrome.driver", "D:\\chromedriver-win64\\chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://rahulshettyacademy.com/loginpagePractise/#");
		
		driver.findElement(By.cssSelector(".blinkingText")).click();
		
		Set<String>windows =driver.getWindowHandles();
		
		Iterator<String> it = windows.iterator();
		
		String parentid = it.next();
		
		System.out.println(parentid);
		
		String childid = it.next();
		
		driver.switchTo().window(childid);
		
		Thread.sleep(1000);
		
		System.out.println(driver.findElement(By.cssSelector(".im-para.red")).getText());
		
		String text = driver.findElement(By.cssSelector(".im-para.red")).getText().split("at")[1].trim().split(" ")[0];
		
		System.out.println(text);
		
		
		driver.close();
		
		
		//String elementchild = driver.findElement(By.cssSelector(".im-para red")).getText();
		
		//System.out.println(elementchild);
		
			
		
		
		
	}

}
