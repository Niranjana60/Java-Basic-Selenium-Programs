package test;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

//import com.sun.tools.javac.util.Assert;

public class Multiplecomponentsassignment {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "D:\\chromedriver-win64\\chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(5,TimeUnit.SECONDS);
		
		driver.get("https://rahulshettyacademy.com/angularpractice/");
		
		driver.manage().window().maximize();
		
		
		driver.findElement(By.name("name")).sendKeys("aslan");
		
		driver.findElement(By.name("email")).sendKeys("abc@gmail.com");
		
		driver.findElement(By.id("exampleInputPassword1")).sendKeys("laooplk");
		
		driver.findElement(By.id("exampleCheck1")).click();
		
		WebElement dropdownElement = driver.findElement(By.id("exampleFormControlSelect1"));
		
		Select select = new Select(dropdownElement);
		
		select.selectByVisibleText("Female");
		
		System.out.println("Selected value is :" + select.getFirstSelectedOption().getText());
		
		driver.findElement(By.id("inlineRadio1")).click();
		
		driver.findElement(By.name("bday")).sendKeys("16/02/2020");
		
		driver.findElement(By.xpath("//input[@value='Submit']")).click();
		
       JavascriptExecutor js = (JavascriptExecutor) driver;
		
		js.executeScript("window.scrollBy(0, -500)");
		
		//js.executeScript("document.body.scrollTop = 0;");
		
		//System.out.println(driver.findElement(By.xpath("//div[@class='alert alert-success alert-dismissible"]")));"
	
	   String successtext = driver.findElement(By.xpath("//div[@class='alert alert-success alert-dismissible']")).getText();
	
	  System.out.println(successtext);
		
		
			

	}

}
