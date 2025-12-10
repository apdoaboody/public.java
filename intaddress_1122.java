package sd;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Scanner;

@SuppressWarnings("unused")
public class intaddress_1122 {

	public static void main(String[] args) {
		
		try {
			InetAddress ip = InetAddress.getLocalHost();
			String op = ip.getHostAddress();
			System.out.println("Address is : " + op);
			System.out.println("Yeees!!!!! this is your IP address ^^");
		} catch (UnknownHostException e) {			
			
			System.out.println("I dont know your local address");
			
			
		}
		
		
	}

}
