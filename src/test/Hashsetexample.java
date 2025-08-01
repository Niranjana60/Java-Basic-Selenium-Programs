package test;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Hashsetexample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//System.setProperty("webdriver.chrome.driver","C:\\drivers\\chromedriver-win64\\chromedriver-win64");
		
		//WebDriver driver = new ChromeDriver();
		
		//driver.navigate().to("https://www.google.com/");
		
		ArrayList<String>ar = new ArrayList<String>();
		ar.add("Rahul");
		ar.add("peeyu");
		ar.add("Maya");
		
		ar.add(0,"leela");
		
		System.out.println(ar);
		
		System.out.println(ar.get(2));
		
		System.out.println(ar.isEmpty());
        
		HashSet<String> hs = new HashSet<String>();
		hs.add("usa");
		hs.add("uk");
		hs.add("usa");
		hs.add("she");
		
		
		System.out.println(hs);
		
		System.out.println("*******");
		
		Iterator<String>It = hs.iterator();
		
		//System.out.println(It.next());
		
		//System.out.println(It.next());
		
		
		while(It.hasNext()) {
			System.out.println(It.next());
			//break;
		}
		
		HashMap<Integer,String> hss = new HashMap<Integer,String>();
		hss.put(1, "Maya");
		hss.put(2, "laya");
		
		System.out.println(hss.get(0));
		
		Set sn= hss.entrySet(); Iterator itt =sn.iterator();
		
		while(itt.hasNext()) {
			System.out.println(itt.next());
			Map.Entry mp=(Map.Entry)itt.next();
			//Map.entry MP  = (Map.entry)It.next();
			System.out.println(mp.getKey()); System.out.println(mp.getValue());
		}
		
	}

}
