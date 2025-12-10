package ping;

import java.io.IOException;
import java.net.InetAddress;

import java.util.Scanner;

public class ping {

	@SuppressWarnings({ "resource", "static-access" })
	public static void main(String[] args) throws IOException {
		System.out.print("Hi In The Ping Enter The Ip or Domain : ");
		String input = new Scanner(System.in).nextLine();
		InetAddress net = InetAddress.getByName(input);
		System.out.println(net.getHostName());
		System.out.println(net.getLoopbackAddress());
		System.out.println(net.getHostAddress());

	}
}
