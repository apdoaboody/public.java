package inter;

import java.io.IOException;
import java.net.NetworkInterface;
import java.util.Collections;
import java.util.Enumeration;

public class getinformationcompeuter {

	@SuppressWarnings("unused")
	public static void main(String[] args) throws IOException {
	
	Enumeration<NetworkInterface> eni = NetworkInterface.getNetworkInterfaces();
	
	
	for (NetworkInterface ip : Collections.list(eni) ) {
		System.out.println("name : " + ip.getName());
		System.out.println("Display Name : " + ip.getDisplayName());
		System.out.println("Loopback = " + ip.isLoopback());
		System.out.println("Active = " + ip.isUp());
		System.out.println("Multicast = " + ip.supportsMulticast());
		System.out.println("isPointToPoint = "+ ip.isPointToPoint());
		System.out.println("Sub Interfaces");
	
	Enumeration<NetworkInterface> eni_2 = ip.getSubInterfaces();
	
	for (NetworkInterface ip_2 : Collections.list(eni_2) ) {
		System.out.println("  " + ip_2);
		System.out.println( );
		
		}
	System.out.println( );

		
		
	
}
}}
