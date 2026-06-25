package demo;

public abstract class Human {
	
	public String name="prashant";
	
	void eat() {
		System.out.println("eating ..");
	}
	
	void run() {
		System.out.println("as Human we Run same");
	}
	
	abstract void response();

}
