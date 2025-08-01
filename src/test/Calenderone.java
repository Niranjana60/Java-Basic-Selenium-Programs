package test;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Calenderone {

	public static void main(String[] args) throws InterruptedException {
	
		System.setProperty("webdriver.chrome.driver", "D:\\chromedriver-win64\\chromedriver.exe");

		WebDriver driver = new ChromeDriver();

		driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);

		driver.get("https://www.path2usa.com/travel-companions");
		
		driver.manage().window().maximize();
		
		JavascriptExecutor js =(JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,900)");
		
		driver.findElement(By.id("form-field-travel_comp_date")).click();
		
		driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
		
		//driver.manage().timeouts().implicitlyWait(60, TimeUnit.SECONDS);
		
		//driver.close();
		
		List<WebElement>days=driver.findElements(By.className("flatpickr-day "));
		
		int count = days.size();
		
		System.out.println("Number of days" +count);
		
		//List<WebElement> months=driver.findElements(By.className("flatpickr-month"));
		
	//WebElement driver.findElement(By.className("flatpickr-current-month"));
		
		if(driver.findElement(By.className("cur-month")).equals("December"));
		       //for(int i=0;i<5;i++)
				{
					driver.findElement(By.className("flatpickr-next-month")).click();
					//driver.findElement(By.xpath("/html/body/div[10]/div[2]/div/div[2]/div/span[30]")).click();
				}
		       
		       Thread.sleep(5000);
	
	//List<WebElement> currentmonth=driver.findElements(By.className("flatpickr-month"));
	
	//System.out.println(currentmonth.size());
	

	
	
		
		//int countofmonths = months.size();
		
		//System.out.println("Number of months" +countofmonths);
		
		//for(int i=0;i<count;i++)
		//{
			//String text = driver.findElements(By.className("flatpickr-day")).get(i).getText();
		
		//if(text.equals("23")) {
			//driver.findElements(By.className("flatpickr-day")).get(i).click();
			//Thread.sleep(1000);
			//break;
		//}
		}
		
		
		
		
		

	}


