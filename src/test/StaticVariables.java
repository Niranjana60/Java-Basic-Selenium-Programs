package test;

public class StaticVariables {
	
	String name;
	String address;
	static String city = "Bangalore";
	
	public StaticVariables(String name,String address) {
		
		this.name = name;
		this.address = address;
		
		
	}
	
	public void getaddress() {
		System.out.println(address+" "+city);
	}

	public static void main(String[] args) {
		StaticVariables obj = new StaticVariables("Bob","china");
		StaticVariables obj2 = new StaticVariables("lob","japan");
		
		obj.getaddress();
		obj2.getaddress();
		
		
	}

}
