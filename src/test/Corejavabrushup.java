package test;

import java.util.ArrayList;

public class Corejavabrushup {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[] arr2 = {1,2,4,5,6,7,8,9,10,122};
		
		for(int i=0;i<arr2.length;i++) {
			if(arr2[i] % 2 ==0) {
				System.out.println(arr2[i]);
			}
		}
		
		ArrayList<String> a = new ArrayList<String>();
		a.add("maya");
		a.add("peeyu");
		
		System.out.println(a.get(1));
		
		for(int i=0;i<a.size();i++) {
			System.out.println(a.get(i));
		}
		
		for(String val: a) {
			System.out.println(val);
		}
		
		System.out.println(a.contains("peeyu"));
		
		
		String s = "Rahul shetty Academy";
		String[] splittedstring =s.split(" ");
		System.out.println(splittedstring[0]);
		System.out.println(splittedstring[1]);
		System.out.println(splittedstring[2]);
		
		for(int i=s.length()-1;i>0;i--) {
			System.out.println(s.charAt(i));
		}

	}

}
