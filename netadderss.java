package sd;

import java.io.IOException;
import java.net.InetAddress;
import java.util.Scanner;
//-----------------
public class netadderss {

	public static void main(String[] args) throws IOException {
		Scanner op = new Scanner(System.in);
		System.out.print("Enter your URL");
		String h = op.nextLine();
		InetAddress [] ad = InetAddress.getAllByName(h);
		
		for (int i=0;i<ad.length;i++) {
			System.out.println(ad[i]);
		}
			
			
			
			
			
			
			
			
			
			
			
			
			
			
		

	}

}
