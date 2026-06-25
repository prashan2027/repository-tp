package demo;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class TestCar {
	
	public static void main(String[] args) throws IOException {
		
//		Car car=new ElectricCar();
		
//		String s="";
//		int c=0;
//		while(c!='n') {
//			c=System.in.read();
//			s+=(char)c;
//			
//		}
		
		InputStreamReader isr=new InputStreamReader(System.in);
		BufferedReader br=new BufferedReader(isr);
		String s=br.readLine();
		System.out.println(s);
	}

}
