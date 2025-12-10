package sd;

import java.io.IOException;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Scanner;

public class ipVSip {

	public static void main(String[] args) throws IOException {
		Scanner lo = new Scanner(System.in);
		System.out.println("Hi Enter your URL_1 TO VS");
		String url_1 =lo.nextLine();
		System.out.println("Hi Enter your URL_2 TO VS");
		String url_2 =lo.nextLine();
		 InetAddress [] ad_1 = InetAddress.getAllByName(url_1);
		//ad_1
			for (int i=0;i<ad_1.length;i++) {
				System.out.println("the IP :"+ url_1+ad_1[i]);	
					
			}
			//ad_2
			 InetAddress [] ad_2 = InetAddress.getAllByName(url_2);
				
				for (int j=0;j<ad_2.length;j++) {
					System.out.println("the IP :"+ url_2+ad_2[j]);	
						
				}
	InetAddress iq = InetAddress.getByName(url_1);
	InetAddress us = InetAddress.getByName(url_2);
	if (iq.equals(us)) {
		System.out.println("same");
	}
	else {
		System.out.println("not same");
		
		
	
	
	}
	System.out.println("Done!");
	}
		
	}





