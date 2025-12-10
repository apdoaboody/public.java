package getCOOKipacj;

import java.net.URL;
import java.net.URLConnection;
import java.util.Scanner;

public class getcooki {
    public static void main(String[] args) throws Exception {
        Scanner in = new Scanner(System.in);
        System.out.println("hi enter your URL");
         String iny = in.nextLine();
       //  URL ki = new URL("http://" + iny + ".com");
        URL ki = new URL(iny);
        URLConnection uc = ki.openConnection();

        for (int i = 0;; i++) {
            String headername = uc.getHeaderFieldKey(i);
            String op = uc.getHeaderField(i);

            if (headername == null && op == null) {
                break;

            }
            if ("Set-Cooki".equalsIgnoreCase(headername)) {
                String[] filds = op.split(";\\s*");
                for (int j = 0; j < filds.length; j++) {

                    if ("secure".equalsIgnoreCase(filds[j])) {
                        System.out.println("secure = true");
                    }
                    else if (filds[j].indexOf('=') > 0) {
                        String[] f = filds[j].split("=");
                        if ("expires".equalsIgnoreCase(f[0])) {
                            System.out.println("expires " + f[1]);
                        }

                        else if ("domain".equalsIgnoreCase(f[0])) {

                            System.out.println("domain " + f[1]);
                        } 
                        else if ("path".equalsIgnoreCase(f[0])) {

                            System.out.println("path " + f[1]);
                        }

                    }

                }
            }

        }
        System.out.println("Done!");
    }
}
