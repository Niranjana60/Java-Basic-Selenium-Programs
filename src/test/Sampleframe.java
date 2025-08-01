package test;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Sampleframe {

	public static void main(String[] args) {
     System.setProperty("webdriver.chrome.driver", "D:\\chromedriver-win64\\chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(5,TimeUnit.SECONDS);
		
		driver.get("https://the-internet.herokuapp.com");
		
		driver.manage().window().maximize();
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		
		js.executeScript("window.scrollBy(0, 500)");	
		driver.findElement(By.xpath("//a[text()='Nested Frames']")).click();		// driver.switchTo().frame(driver.findElement(By.xpath("//frameset[@rows='50%,50%']")));		
		driver.switchTo().frame(driver.findElement(By.cssSelector("frame[name='frame-top']")));		
		driver.switchTo().frame(driver.findElement(By.cssSelector("frame[name='frame-middle']")));		
		System.out.println(driver.findElement(By.cssSelector("div#content")).getText());
	}

}
