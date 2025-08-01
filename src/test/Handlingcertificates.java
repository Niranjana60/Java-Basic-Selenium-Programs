package test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Handlingcertificates {

	public static void main(String[] args) {
		
	ChromeOptions options = new ChromeOptions();
	
		
    System.setProperty("webdriver.chrome.driver", "D:\\chromedriver-win64\\chromedriver.exe");
		
	WebDriver driver = new ChromeDriver();
		
	driver.get("https://expired.badssl.com/");
	

	
	
		

	}

}
