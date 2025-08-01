package test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Streamsex {

	public static void main(String[] args) {
    ArrayList<String>names = new ArrayList<String>();
		
    names.add("abhijeet");
    names.add("alka");
    names.add("aron");
    names.add("Maya");
    names.add("heena");
    
    Long c = names.stream().filter(s->s.startsWith("a")).count();
    
    System.out.println(c);
    
   Long d = Stream.of("Abhijeet","Alka","arya","Ram").filter(s->
    {
    	s.startsWith("A");
    	return true;
    }).count();
    
    System.out.println(d);
		
	//print all names in arraylist
    
    names.stream().filter(s->s.length()>4).forEach(s->System.out.println(s));
    
  //print all names in arraylist and convert to upper case
    
   // Stream.of("Abhijeet","Alka","arya","Ram").filter(s->s.endsWith("a")).map(s->s.toUpperCase()).forEach(s->System.out.println(s));
    
    List<String>namestwo=Arrays.asList("Azbhijeet","Don","Alekhya","Rama","Adam");
    namestwo.stream().filter(s1->s1.startsWith("A")).sorted().map(s1->s1.toUpperCase()).forEach(s1->System.out.println(s1));
    
    //match and collect methods
    //collect methods used to convert your items it into list
    
   // boolean flag = namestwo.a
		
    List<String>ls=Stream.of("Abhijeet","Alka","arya","Ram").filter(s->s.endsWith("a")).map(s->s.toUpperCase())
    		.collect(Collectors.toList());
    ls.get(0);
    System.out.println(ls.get(0));
    
    List<Integer>values=Arrays.asList(3,2,5,7,9,3,5,6,7);
    values.stream().distinct().forEach(s->System.out.println(s));
    
    
      
	}

}
