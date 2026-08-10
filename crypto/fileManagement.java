package crypto;
import java.util.ArrayList;

// outdated, this was my first attempt at implementing what is now preAES. keeping for now for reference

public class fileManagement {

    //converts String plain text to a String of its binary equivalent, separated by spaces after every character/byte
    public static String toBinary(String plaintext){
        StringBuilder sb = new StringBuilder();
        for (char c : plaintext.toCharArray()){
            sb.append(String.format("%8s", Integer.toBinaryString(c)).replace(' ', '0'));
            sb.append(" ");
        }
        return sb.toString();
    }

    //using strings to represent binary bytes to make XOR procedures easier
    public static String[] toByteArray1D(String txtBinary){
        String[] strArray =  txtBinary.split(" ");
        ArrayList<String> outputList = new ArrayList<String>();
        for (int i = 0; i < strArray.length; i++) {
            outputList.add(strArray[i]);
        }

        int emptySpaceNeeded = outputList.size()%128;
        if (emptySpaceNeeded != 0){
            for (int i = 0; i < emptySpaceNeeded; i++) {
                outputList.add("00000000");
            }
        }

        String[] output = new String[outputList.size()];
        for (int index = 0; index < outputList.size(); index++) {
            output[index] = outputList.get(index);
        }
        return output;
    }

    //prints String[] byteArray in a legible manner
    public static void printByteArray1D(String[] arr){
        String output = "{";
        for (int i = 0; i < arr.length; i++) {
            if (i == arr.length - 1){
                output = output + arr[i] + "}";
            }
            else{
                output = output + arr[i] + ", ";
            }
        }
        System.out.println(output);
    }

    public static String[][] toBlock128Bit(String[] byteArray1D){
        String[][] output = new String[4][4];
        int cnt = 0;

        for (int r = 0; r < output.length; r++) {
            for (int c = 0; c < output[r].length; c++) {
                output[c][r] = byteArray1D[cnt];
                cnt++;
            }
            
        }
        return output;
    }

    public static void printBlock128Bit(String[][] block128Bit){
        for (int r = 0; r < block128Bit.length; r++) {
            printByteArray1D(block128Bit[r]);
        }
    }
}
