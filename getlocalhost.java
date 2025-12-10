package inter;

import java.io.IOException;
import java.net.InetAddress;

public class getlocalhost {

	@SuppressWarnings("unused")
	public static void main(String[] args) throws IOException {
		
		InetAddress op = InetAddress.getLocalHost();
		
		try {
			String opl  = op.getHostAddress();
			System.out.println("IP is : " + opl);
		} catch (Exception e) {
			System.out.println("I dont know local address");
			
		}
		
		
		
		
		
		
		
		

	}

}
