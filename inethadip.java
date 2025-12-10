package sd;

import java.io.IOException;
import java.net.InetAddress;
import java.util.Scanner;


public class inethadip {
	
	public static void main(String[] args ) throws IOException {
		Scanner ki = new Scanner(System.in);
		System.out.print("Enter your IP :");
		String io = ki.nextLine();
		InetAddress hy = InetAddress.getByName(io);
		System.out.println("HostAddress :"+hy.getHostAddress());
		System.out.println("HostName :"+hy.getHostName());
		System.out.println("Address :"+hy.getAddress());
		System.out.println("LocalHost :"+hy.getLocalHost());
		System.out.println(hy.getLoopbackAddress());
		
		
		
		
		
	}
	
}
