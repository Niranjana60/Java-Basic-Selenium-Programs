package test;

import java.util.ArrayList;

public class ArrayListexample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ArrayList<String>a1 = new ArrayList<String>();
		
		a1.add("abhijeet");
		a1.add("alka");
		a1.add("aron");
		a1.add("Maya");
		a1.add("heena");
		
		int count = 0;
		
		for(int i=0;i<a1.size();i++) {
			String actual = a1.get(i);
			
			if(actual.startsWith("a"))
			{
				count++;
			}
		}
		
		System.out.println(count);
		
		

	}

}
