package h1;

public class H1_main {
	
	public static void main( String[] args ) {
	Bruch a = new Bruch(5, 3);
	Bruch b = new Bruch(15, 9);
	System.out.println(a.hasSameValueAs(b));
	a.shorten();
	
	System.out.println(a.nenner);
	System.out.println(a.zaehler);
	
	}
	
	
	

}
