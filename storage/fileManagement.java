package storage;


public class fileManagement {

    public static String toBinary(String plaintext){
        StringBuilder sb = new StringBuilder();
        for (char c : plaintext.toCharArray()){
            sb.append(String.format("%8s", Integer.toBinaryString(c)).replace(' ', '0'));
        }
        return sb.toString();
    }

    public static byte[] toByteArray(String txtBinary){
        String currStr;
        int currInt;
        int counter = 0;
        double numBytes = Math.ceil((double) txtBinary.length()/3);
        byte[] byteArray = new byte[(int) numBytes];

        for (int i = 0; i < txtBinary.length(); i = i + 4) {
            currStr = txtBinary.substring(i, i+3);
            currInt = Byte.parseByte(currStr);
            byteArray[counter] = (byte) currInt;
            counter++;
        }

        return byteArray;
    }

    public static void printByteArray(byte[] arr){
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
}
