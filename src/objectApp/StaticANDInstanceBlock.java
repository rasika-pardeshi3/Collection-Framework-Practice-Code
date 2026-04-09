package objectApp;

public class StaticANDInstanceBlock  {
	static {
		System.out.println("I am Static block");
	}
	{
		System.out.println("I am Instance block");
	}

	public static void main(String[] args) {
		System.out.println("I am in main method");

	}

}
