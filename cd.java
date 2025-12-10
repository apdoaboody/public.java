package sd;

import java.io.IOException;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Scanner;

public class cd {

	public static void main(String[] args) throws IOException {
		Scanner ki = new Scanner(System.in);
		System.out.print("Enter your IP : ");
		String kj = ki.nextLine();
		InetAddress ia = InetAddress.getByName(kj);
		System.out.println(" {The ip Address} : "+kj+" {nmae is} : "+ia.getHostName());
		System.out.println("Done!");

	}

}
