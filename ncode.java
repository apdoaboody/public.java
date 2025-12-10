package coder;

import java.util.Scanner;
import java.io.IOException;
import java.net.*;

public class ncode {
    public static void main(String[] args) throws IOException {
        Scanner input = new Scanner(System.in);
        System.out.println("Hi in the tool __DE/code Decoder Enter 'd' : {OR} Encoder Enter 'e' : ");
        // ----------------------------------------------------------->>
        String input_one = input.nextLine();
        if (input_one.equalsIgnoreCase("d")) {

            System.out.println("he is in the Box Decoder");
            System.out.println("OK :^_^:input the txt or URL : ");
            String URL_1 = input.nextLine();
            String decode_11 = URLDecoder.decode(URL_1, "UTF-8");
            System.out.println("the Decode : " + "\n" + decode_11);
        }
        if (input_one.equalsIgnoreCase("e")) {
            System.out.println("he is in the Box Encoder");
            System.out.println("OK :^_^:input the txt or URL or other things");
            String URL_2 = input.nextLine();
            String encode_11 = URLEncoder.encode(URL_2, "UTF-8");
            System.out.println("the Encode : " + "\n" + encode_11);
        }

    }
}