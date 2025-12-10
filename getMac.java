package inter;

import java.io.IOException;
import java.net.InetAddress;
import java.net.NetworkInterface;

public class getMac {
	
 public static void main(String[] args) throws IOException {

	     
	     InetAddress ip = InetAddress.getLocalHost();
	     NetworkInterface ni = NetworkInterface.getByInetAddress(ip);
	     byte [] mac = ni.getHardwareAddress();
	   for (int i=0;i<mac.length; i++) {
	       System.out.format("%02X%s", mac[i], (i<mac.length-1)?"-":"");
	   }




	 }






	

}

