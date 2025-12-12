package h1;

public class Bruch {
	
	int zaehler;
	
	int nenner;
	
	public Bruch( int zaehler, int nenner ) {
		this.zaehler = zaehler;
		this.nenner = nenner;
	}
	
	private int ggT(int x, int y) {
		
		int a = Math.max(x, y);
		int b = Math.min(x, y);
		
		while (b != 0) {
			int r = a % b;
			a = b;
			b = r;
		}
		return a;
	}
	
	public void shorten() {
		int t = ggT(zaehler, nenner);
		zaehler = zaehler / t;
		nenner = nenner / t;
	}
	
	public boolean hasSameValueAs( Bruch b) {
		shorten();
		if ( b.zaehler / zaehler == b.nenner / nenner ) {
			return true;
		} else {
			return false;
		}
	}

}
