package inter;

import java.io.IOException;
import java.net.InetAddress;



public class out {
    public static void main(String[] args)throws IOException {
       
        InetAddress ip = InetAddress.getByName("192.168.1.102");
        System.out.println("Address : " + ip.getHostAddress());
        System.out.println("Name : " + ip.getHostName());
        System.out.println("Rechable : " + ip.isReachable(2000));
     




   }
}
