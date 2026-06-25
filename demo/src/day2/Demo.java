package day2;

public class Demo<T> {
	private T data;
	
	public Demo(T data) {
		this.data=data;
	}
	
	public T getData() {
		return data;
	}
	
	public T setData(T data) {
		return this.data=data;
	}
	
	public static void main(String[] args) {
	 Demo<String> d=new Demo<String>("prashant");
	 System.out.println(d.data);
	 System.out.println(d.getData());
	 
	 
	 
	}

}

