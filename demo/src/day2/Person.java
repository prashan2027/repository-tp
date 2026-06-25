package day2;


public class Person implements Cloneable {
	
	private String name;
	private int age;
	
	public Person() {
       this("Anonymous",-1);
	}
	
	public Person(String name,int age){
		this.name=name;
		this.age=age;
	}
	
	public void print() {
		System.out.println("good morning "+name+" your age is:"+age);
	}
	
	@Override
	public boolean equals(Object obj) {
		
		if(obj instanceof Person) {
			
			Person p=(Person)obj;
			
			if(this.age==p.age && p.equals(obj)) 
		    return true;		
		}
		return false;
		
	}
	
	
	
	public static void main(String[] args) {
		Person p=new Person("Prashant",21);
		p.print();
		Person p2=new Person();
		p2.print();
		System.out.println(p);// implicitly calls tostring() method of object class:
		System.out.println(p.equals(p2));
		
//		clone 
//		Person person = p.clone();
		
		String s1="Hello";
		String s2=new String("Hello");
		String s3="Hello";
		System.out.println(s1.equals(s2));
		System.out.println(s1.equals(s3));
		s1=s1+"world";
		System.out.println(s1);
		
		String num="9021384705";
		String numRegex="[6-9][0-9]{9}";
		
	
		System.out.println(num.matches(numRegex));
		
				
	}
	
	
}
