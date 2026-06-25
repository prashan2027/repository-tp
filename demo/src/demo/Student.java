package demo;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Student extends Human {
	
	void response() {
		System.out.println("response as student of class");
	}
	
	void eat() {
		System.out.println("eat with friends is priorty");
	}
	
	
	public static void main(String[] args) throws IOException {
		Student s=new Student();
		s.response();
		Human h=s;
		h.response();
		
		Human human=new Student();
		
		Student st=(Student)human;
		
		InputStreamReader isr=new InputStreamReader(System.in);
		BufferedReader br=new BufferedReader(isr);
		String str=br.readLine();
		System.out.println(str);
	}

}
