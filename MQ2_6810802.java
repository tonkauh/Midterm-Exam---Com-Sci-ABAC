package MQ3_6810802;

//Kittiphon maneetan
//6810802
//542

public class MQ2_6810802 {
    public static String[] changeStar(int[] list) {
        String[] result = new String[list.length];
        for (int i = 0; i < list.length; i++) {
            String numStr = String.valueOf(list[i]);
            result[i] = numStr.replaceAll(".", "*");
        }
        return result;
    }

    public static void printArray(String[] arr) {
        for (int i = 0; i < arr.length; i++) {
            if (i == arr.length - 1) {
                System.out.println(arr[i]);
            } else {
                System.out.print(arr[i] + ",");
            }
        }
    }

    public static void main(String[] args) {
        int[] mydata = {123, 1, 1234, 12, 1234};
        printArray(changeStar(mydata)); 
    }
}