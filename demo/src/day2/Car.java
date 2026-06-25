package day2;

public class Car {
	private String model;
	private String[] features;
	
 public Car(String model,String[] f) {
	 this.model=model;
	 this.features=f;
 }
 
 public void spec() {
	 
	 for(String f:features) {
		 System.out.println(f);
	 }
 }
 
 public static void main(String[] args) {
	 String[] s= {"speed","look"};
	Car c=new Car("Nexon",s);
 c.spec();
 System.err.println(c.model);
}

}
