package day2;
// example of inner-outer classes in java

 interface Test{
	
	public void greet();
}

public class Outer {
	
	
	public class Inner implements Test{

		@Override
		public void greet() {
			// TODO Auto-generated method stub
			System.out.println("Hello to users");
			
		}
	}
	
	public static void main(String[] args) {

		
//		Outer outer = ()=>System.out.println("hello");
	}

}

