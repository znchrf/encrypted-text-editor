
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.nio.file.Paths;
import storage.fileManagement;

public class main {
    public static void main(String[] args) {

        String bintext = fileManagement.toBinary("h");
        System.out.println(bintext);
        byte[] arr = fileManagement.toByteArray(bintext);
        fileManagement.printByteArray(arr);

    }
}