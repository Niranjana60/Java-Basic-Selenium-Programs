package test;

import java.text.SimpleDateFormat;
import java.util.Date;

public class Datedemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Date d = new Date();
		
		SimpleDateFormat sdf = new SimpleDateFormat("mm/dd/yyyy");
		
		System.out.println(sdf.format(d));
		
		System.out.println(d.toString());

	}

}
