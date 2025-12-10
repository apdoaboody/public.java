package sd;
import java.io.IOException;
import java.net.InetAddress;
import java.util.Scanner;

public class getIPAddressWithURL {

public static void main(String[] args) throws IOException {
		Scanner ui = new Scanner(System.in);
		System.out.println("hi enter your URL");
		String po = ui.nextLine();
		InetAddress [] ad = InetAddress.getAllByName(po);
			
		for (int i=0;i<ad.length;i++) {
			System.out.println(ad[i]);
			
				
	}	}		
	}			