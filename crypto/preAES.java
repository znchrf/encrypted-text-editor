package crypto;

//contains all functions necessary to convert plain text to a series of 128-bit blocks in column major order compatible with AES algorithm

public class preAES {

    // returns String of the binary equivalent of the plain text, with a space between each byte/character
    public static String toBinary(String plaintext){
        StringBuilder sb = new StringBuilder();
        for (char c : plaintext.toCharArray()){
            sb.append(String.format("%8s", Integer.toBinaryString(c)).replace(' ', '0'));
            sb.append(" ");
        }
        return sb.toString();
    }

    // takes in the binary equivalent of plain text from toBinary(), evaluates if it can be divided into groups of 128 bits with no remainder, and if it can't, adds zeros to make it able to be divided into groups of 128 bits
    public static String addZeros(String binText){
        String binTextNoSpaces = binText.replaceAll(" ", "");
        int numBits = binTextNoSpaces.length();
        String fullBinText = binText;
        if (numBits%128 != 0){
            int numZeros = 128 - numBits%128;
            for (int index = 0; index < numZeros/8; index++) {
                fullBinText = fullBinText + "00000000 ";
            }
        }
        return fullBinText;
    }

    // returns an array containing each individual byte in fullBinText
    public static String[] toByteArray1D(String fullBinText){
        return fullBinText.split(" ");
    }

    public static String[][][] to128BitBlocks(String[] byteArray1D){
        int numBlocks = byteArray1D.length/16;
        String[][][] output = new String[numBlocks][4][4];
        int indexOfByteArray1D = 0;

        for (int b = 0; b < output.length; b++) {
            for (int r = 0; r < output[b].length; r++) {
                for (int c = 0; c < output[b][r].length; c++) {
                    output[b][c][r] = byteArray1D[indexOfByteArray1D];
                    indexOfByteArray1D++;
                }
            }
        }
        return output;
    }

    //prints String[] arr in a legible manner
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

    public static void printBlock128Bit(String[][] arr2D){
        for (int r = 0; r < arr2D.length; r++) {
            printByteArray1D(arr2D[r]);
        }
    }

    public static void printAllBlocks(String[][][] arr3D){
        for (int r = 0; r < arr3D.length; r++) {
            printBlock128Bit(arr3D[r]);
        }
    }


    public static String[][][] prepareForAES(String plaintext){
        String binText = toBinary(plaintext);
        String fullBinText = addZeros(binText);
        String[] byteArray = toByteArray1D(fullBinText);
        String[][][] blockArray = to128BitBlocks(byteArray);
        return blockArray;
    }

}
