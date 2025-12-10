package package_001;


import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class getsource {

	
	public static void main (String [] args) throws IOException  {
		
		URL ei = new URL("http://192.168.1.1/index.html");
		HttpURLConnection huc =(HttpURLConnection)ei.openConnection();
		Map <String, List<String>> header =huc.getHeaderFields();
		Set<String> hky =header.keySet();
		
		for(String s :hky)
		System.out.println("Key: " + s + "Value" + header.get(s));
		
		
	}
}
