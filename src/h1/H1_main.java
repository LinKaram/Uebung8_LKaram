package h1;

public class H1_main {

	public static void main(String[] args) {
		
		Bruch b = new Bruch(25, 5);
		b.shorten();
        System.out.println(b.zaehler + "/" + b.nenner); // 5/1
        System.out.println(b.hasSameValueAs(b));
	}

}
