package crypto;

import java.security.SecureRandom;

public class PBKDF2 {

    public static String byteToString(byte byt){
        int by = byt & 0xff;
        String byteStr1 = Integer.toBinaryString(by);
        String byteString = byteStr1;
        if (byteStr1.length() < 8){
            int numZeros = 8 - byteStr1.length();
            for (int i = 0; i < numZeros; i++) {
                byteString = "0" + byteString;
            }
        }
        return byteString;
    }

    public static String[] generateSalt(){
        SecureRandom sr = new SecureRandom();
        byte[] byteSalt = sr.generateSeed(16);
        String[] salt = new String[16];
        for (int i = 0; i < 16; i++) {
            salt[i] = byteToString(byteSalt[i]);
        }
        return salt;
    }

}
