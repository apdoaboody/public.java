package interfacev;

import java.io.IOException;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.Enumeration;

public class GetInfoInterfae {

	public static void main(String[] args) throws IOException {
		Enumeration inter = NetworkInterface.getNetworkInterfaces();
		
		while(inter.hasMoreElements()) {
			
			NetworkInterface n = (NetworkInterface) inter.nextElement();
			System.out.println(n);
		}
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}
}
