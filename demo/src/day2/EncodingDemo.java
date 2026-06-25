package day2;

import java.util.Base64;
import java.util.Base64.Decoder;
import java.util.Base64.Encoder;

public class EncodingDemo {
	
	public static void main(String[] args) {
		
		String password="Prashant@12";
		
		System.err.println(password);
		
	  Encoder encoder=Base64.getEncoder();
	  String encoded=encoder.encodeToString(password.getBytes());
	  System.err.println(encoded);
	  
	  Decoder decoder=Base64.getDecoder();
	  byte[] decoded=decoder.decode(encoded);
	  System.err.println(decoded);
	}

}
