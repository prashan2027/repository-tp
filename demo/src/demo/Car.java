package demo;

public abstract class Car {
	
	private String name;
	private String feature;
	
	public Car(String name,String feature) {
		this.name=name;
		this.feature=feature;
	}
	
	public Car() {
		
	}
	
	public void getName() {
		
	}
	
	public abstract void getFeature();
	
	public abstract void getBoth();

}
