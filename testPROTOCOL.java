import java.net.MalformedURLException;
import java.net.URL;

public class testPROTOCOL {


    public static void main(String[] args)throws  MalformedURLException {

    testProtocol("http://adc.org");
    testProtocol("https://www.amazon.com");



    }

    private static void testProtocol(String url) throws MalformedURLException {

        try {
            URL u = new URL(url);
            System.out.println(u.getProtocol() + " is supported ");
        }catch (MalformedURLException e){
            String protocol = url.substring(0,url.indexOf(":"));
            System.out.println(protocol + " :  is not supported");
        }


    }
}
