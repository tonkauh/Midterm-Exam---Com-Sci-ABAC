package MQ3_6810802;

//Kittiphon Maneetan
//6810802
//542

public class MQ1_6810802 {
    public static String encrypt(String mystr, int key) {
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < mystr.length(); i++) {
            char c = mystr.charAt(i);

            if (c >= 'a' && c <= 'z') {
                char shifted = (char) (((c - 'a' + key) % 26) + 'a');
                result.append(shifted);
            }
            else if (c >= 'A' && c <= 'Z') {
                char shifted = (char) (((c - 'A' + key) % 26) + 'A');
                result.append(shifted);
            }
            else if (c >= '0' && c <= '9') {
                char shifted = (char) (((c - '0' + key) % 10) + '0');
                result.append(shifted);
            }
            else {
                result.append(c);
            }
        }

        return result.toString();
    }

    public static void main(String[] args) {
        System.out.println(encrypt("abcde", 1));   
    }
}