package test;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Customdownload {

	public static void main(String[] args) throws InterruptedException, IOException {
		
		String downloadpath = System.getProperty("user.dir");
		
     System.setProperty("webdriver.chrome.driver", "D:\\chromedriver-win64\\chromedriver.exe");
     
     HashMap<String, Object> chromePrefs = new HashMap<String, Object>();

     chromePrefs.put("profile.default_content_settings.popups", 0);

     chromePrefs.put("download.default_directory", downloadpath);
     
     ChromeOptions options=new ChromeOptions();

     options.setExperimentalOption("prefs", chromePrefs);
     
		WebDriver driver = new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(5,TimeUnit.SECONDS);
		
		driver.get("https://altoconvertpdftojpg.com/");
		
		driver.manage().window().maximize();
		
		driver.findElement(By.id("browse")).click();
		
		Thread.sleep(1000);
		
		Runtime.getRuntime().exec("C:\\Users\\nirur\\OneDrive\\Desktop\\Autoit\\Scriptforudemy.exe");
		
		driver.findElement(By.id("submit_btn")).click();
		
		WebDriverWait wait = new WebDriverWait(driver,15);
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("Download")));
		
		driver.findElement(By.linkText("Download")).click();
		
		Thread.sleep(5000);
		
		File f = new File(downloadpath+ "/Irfan.jpg");
		if(f.exists()) {
			System.out.println("file found");
		}
		

	}
		
	}


