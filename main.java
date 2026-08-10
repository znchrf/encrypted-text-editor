
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.nio.file.Paths;

import crypto.fileManagement;
import crypto.preAES;
import crypto.PBKDF2;

public class main {
    public static void main(String[] args) {
        String[] salt = PBKDF2.generateSalt();
        preAES.printByteArray1D(salt);

    }
}