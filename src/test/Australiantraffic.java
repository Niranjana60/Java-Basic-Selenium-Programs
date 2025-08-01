package test;

public class Australiantraffic implements Centraltraffic,Continentaltraffic {

	public static void main(String[] args) {
		Centraltraffic a = new Australiantraffic();
		
		a.redStop();
		a.GreenGo();
		a.Flashyellow();
		
		Continentaltraffic ct = new Australiantraffic();
		ct.Trainsymbol();
	}

	@Override
	public void GreenGo() {
		System.out.println("let go");
		
	}

	@Override
	public void redStop() {
		System.out.println("stop");
		
	}

	@Override
	public void Flashyellow() {
		System.out.println("beep");
		
	}

	@Override
	public void Trainsymbol() {
		System.out.println("Train symbol");
		
	}



}