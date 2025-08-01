package test;

import java.util.List;
import java.util.stream.Collectors;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Webtablesort {

	public static void main(String[] args) {
	
      System.setProperty("webdriver.chrome.driver", "D:\\chromedriver-win64\\chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/offers");
		
		driver.findElement(By.xpath("//tr/th[1]")).click();
		
		List<WebElement>elementslist=driver.findElements(By.xpath("//tr//td[1]"));
		
		List<String>originallist=elementslist.stream().map(s->s.getText()).collect(Collectors.toList());
		
		List<String>sortedlist = originallist.stream().sorted().collect(Collectors.toList());
		
		Assert.assertTrue(originallist.equals(sortedlist));
		List<Object>price;
		
		//scan the name column with getext-->beans-->print price of rice
	do {	
		List<WebElement>rows=driver.findElements(By.xpath("//tr//td[1]"));
		price=rows.stream().filter(s->s.getText().contains("Carrot")).map(s->getPriceVeggie(s)).
		collect(Collectors.toList());
		price.forEach(a->System.out.println(a));
		
		if(price.size()<1)
		{
			driver.findElement(By.xpath("//ul[@aria-label='Pagination']")).click();
		}

	}while(price.size()<1);
	}

	private static Object getPriceVeggie(WebElement s) {
		// TODO Auto-generated method stub
		String pricevalue = s.findElement(By.xpath("following-sibling::td[1]")).getText();
		return pricevalue;
	}

}
