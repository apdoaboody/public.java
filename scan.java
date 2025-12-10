import java.io.IOException;
import java.net.Socket;
import java.net.UnknownHostException;

public class scan {

    public static void main(String[] args) throws IOException {
    String host = args.length > 0?args[0]:"LocalHost";
    for (int i =1;i<1024;i++){
        try {
            Socket s = new Socket(host,i);
            System.out.println("There is a server on port " + i + " of " + host);
            s.close();
        }catch(UnknownHostException e){
            System.err.println(e);

        }catch (IOException e){



        }


    }


    }
}
