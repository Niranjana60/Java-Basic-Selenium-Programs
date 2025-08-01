package test;

import java.io.File;
import java.io.IOException;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class FileUpload {

	public static void main(String[] args) throws InterruptedException, IOException {
	
System.setProperty("webdriver.chrome.driver", "D:\\chromedriver-win64\\chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(5,TimeUnit.SECONDS);
		
		driver.get("https://altoconvertpdftojpg.com/");
		
		driver.manage().window().maximize();
		
		driver.findElement(By.id("browse")).click();
		
		Thread.sleep(1000);
		
		Runtime.getRuntime().exec("C:\\Users\\nirur\\OneDrive\\Desktop\\Autoit\\Scriptforudemy.exe");
		
		Thread.sleep(1000);
		
		driver.findElement(By.id("submit_btn")).click();
		
		//Thread.sleep(1500);
		
		WebDriverWait wait = new WebDriverWait(driver,10);
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("Download")));
		
		driver.findElement(By.linkText("Download")).click();
		
		File f = new File("C:\\Users\\nirur\\Downloads");
		if(f.exists()) {
			System.out.println("file found");
		}
		

	}

}
