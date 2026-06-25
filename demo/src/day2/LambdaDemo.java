package day2;

@FunctionalInterface
interface Hello{
	String greet();
	
	default  void demo() {
		System.out.println("demo is here");
	}
	
	private void Test() {
		System.err.println("Test is here");
	}
	
	static void check() {
		System.err.println("working");
	}
}

@FunctionalInterface
interface Printer{
	void print(String name);
}
public class LambdaDemo implements Hello {
	
	public static void main(String[] args) {
		
		Hello h= ()->"Hello Lambda";
		h.greet();
		h.demo();
//		h.Test(); cannot be called by object bcz of private (outside world can't see the Test() method)
		Hello.check();
		
		
		Hello h2=()->{
			String msg="Hello from lambda 2";
			return msg;
		};
		
		h2.greet();
		
		Printer p1=(name)->System.out.println(name);
		p1.print("prashant");
	
		
		
	}

	@Override
	public String greet() {
		// TODO Auto-generated method stub
		return null;
	}

}
