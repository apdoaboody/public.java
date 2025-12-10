import IOException;
import java.net.URLConnection;
import java.nio.channels.NetworkChannel;
import java.net.URL;
import java.io.InputStreamReader;
public class ReadTheHTML
{
 public static void main(String[] args)throws IOException{
   
    System.out.println("Hiing the programing");
    URL bn = new URL("http://192.168.1.1");
    URLConnection mo = u.openConnection();
    BufferedReader br = new BufferedReader(new InputStreamReader(mo.getInputStream()))
    String s = br.readLien();
    while (s != null)
    {
         System.out.println(s);
   }     s = br.readLien();

  } 

}






































