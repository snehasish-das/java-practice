package javapractice.my.practice;

import java.util.Base64;

public class EncodeDecode {
    public static void main(String[] args) {
        String str = "Noy na Dos";
        Base64.Encoder encoder = Base64.getEncoder();
        Base64.Decoder decoder = Base64.getDecoder();

        String encodedStr = encoder.encodeToString(str.getBytes());
        System.out.println(String.valueOf(encodedStr));

        byte[] decodedStr = decoder.decode(encodedStr);
        System.out.println(new String(decodedStr));
    }
}
