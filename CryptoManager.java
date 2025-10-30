/**
 * This is a utility class that encrypts and decrypts a phrase using three
 * different approaches. 
 * 
 * The first approach is called the Vigenere Cipher.Vigenere encryption 
 * is a method of encrypting alphabetic text based on the letters of a keyword.
 * 
 * The second approach is Playfair Cipher. It encrypts two letters (a digraph) 
 * at a time instead of just one.
 * 
 * The third approach is Caesar Cipher. It is a simple replacement cypher. 
 * 
 * @author Huseyin Aygun
 * @version 8/3/2025
 */

 /*
 * Class: CMSC203 
 * Instructor:Monshi
 * Description: Encrypts and decrypts messages using three different types of ciphers
 * Due: 10/29/2025
 * Platform/compiler:
 * I pledge that I have completed the programming  assignment independently. 
*  I have not copied the code from a student or any source. 
*  I have not given my code to any student.
*  Print your Name here: Timothy Efendiev
*/


public class CryptoManager { 

    private static final char LOWER_RANGE = ' ';
    private static final char UPPER_RANGE = '_';
    private static final int RANGE = UPPER_RANGE - LOWER_RANGE + 1;
    // Use 64-character matrix (8X8) for Playfair cipher  
    private static final String ALPHABET64 = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789 !\"#$%&'()*+,-./:;<=>?@[\\]^_";
    private static final String OUT_OF_BOUNDS_MSG = "The selected string is not in bounds, Try again.";

    public static boolean isStringInBounds(String plainText) {
        for (int i = 0; i < plainText.length(); i++) {
            if (!(plainText.charAt(i) >= LOWER_RANGE && plainText.charAt(i) <= UPPER_RANGE)) {
                return false;
            }
        }
        return true;
    }



    public static String vigenereEncryption(String plainText, String key) {
         if (!validInputs(plainText, key)) return OUT_OF_BOUNDS_MSG;

        String encrypted = "";
        int[] keyIndexes = keyIndexes(key);

        for (int i = 0; i < plainText.length(); i++) {
            int pIndex = indexOf64(plainText.charAt(i));
            int kIndex = keyIndexes[i % keyIndexes.length];
            int cIndex = (pIndex + kIndex) % RANGE;
            encrypted += ALPHABET64.charAt(cIndex);
        }
        return encrypted;
    }

    // Vigenere Decryption
    public static String vigenereDecryption(String encryptedText, String key) {
         //to be implemented by students
         if (!validInputs(encryptedText, key)) return OUT_OF_BOUNDS_MSG;

        String decrypted = "";
        int[] keyIndexes = keyIndexes(key);

        for (int i = 0; i < encryptedText.length(); i++) {
            int eIndex = indexOf64(encryptedText.charAt(i));
            int kIndex = keyIndexes[i % keyIndexes.length];
            int pIndex = mod(eIndex - kIndex, RANGE);
            decrypted += ALPHABET64.charAt(pIndex);
        }
        return decrypted;
    }




    public static String playfairEncryption(String plainText, String key) {
         //to be implemented by students
         if (!validInputs(plainText, key)) return OUT_OF_BOUNDS_MSG;

        char[][] matrix = buildPlayfairMatrix(key);
        int[] row = new int[128];
        int[] col = new int[128];
        for (int r = 0; r < 8; r++) {
            for (int c = 0; c < 8; c++) {
                char ch = matrix[r][c];
                row[ch] = r;
                col[ch] = c;
            }
        }

        if (plainText.length() % 2 != 0) plainText += "X";

        String encrypted = "";
        for (int i = 0; i < plainText.length(); i += 2) {
            char a = plainText.charAt(i);
            char b = plainText.charAt(i + 1);
            int ra = row[a], ca = col[a];
            int rb = row[b], cb = col[b];

            if (ra == rb) {
                ca = (ca + 1) % 8;
                cb = (cb + 1) % 8;
            } else if (ca == cb) {
                ra = (ra + 1) % 8;
                rb = (rb + 1) % 8;
            } else {
                int temp = ca;
                ca = cb;
                cb = temp;
            }
            encrypted += matrix[ra][ca];
            encrypted += matrix[rb][cb];
        }
        return encrypted;
    }

    // Vigenere Decryption
    public static String playfairDecryption(String encryptedText, String key) {
         //to be implemented by students
          if (!validInputs(encryptedText, key)) return OUT_OF_BOUNDS_MSG;

        char[][] matrix = buildPlayfairMatrix(key);
        int[] row = new int[128];
        int[] col = new int[128];
        for (int r = 0; r < 8; r++) {
            for (int c = 0; c < 8; c++) {
                char ch = matrix[r][c];
                row[ch] = r;
                col[ch] = c;
            }
        }

        if (encryptedText.length() % 2 != 0) encryptedText += "X";

        String decrypted = "";
        for (int i = 0; i < encryptedText.length(); i += 2) {
            char a = encryptedText.charAt(i);
            char b = encryptedText.charAt(i + 1);
            int ra = row[a], ca = col[a];
            int rb = row[b], cb = col[b];

            if (ra == rb) {
                ca = (ca + 7) % 8;
                cb = (cb + 7) % 8;
            } else if (ca == cb) {
                ra = (ra + 7) % 8;
                rb = (rb + 7) % 8;
            } else {
                int temp = ca;
                ca = cb;
                cb = temp;
            }
            decrypted += matrix[ra][ca];
            decrypted += matrix[rb][cb];
        }

        if (decrypted.substring(decrypted.length() - 1).equals("X")) {
        decrypted = decrypted.substring(0, decrypted.length() - 1);
        }
        return decrypted;
    }


 
    public static String caesarEncryption(String plainText, int key) {
        if (!isStringInBounds(plainText)) return OUT_OF_BOUNDS_MSG;

        String encrypted = "";
        for (int i = 0; i < plainText.length(); i++) {
            int pIndex = indexOf64(plainText.charAt(i));
            int cIndex = (pIndex + key) % RANGE;
            if (cIndex < 0) cIndex += RANGE;
            encrypted += ALPHABET64.charAt(cIndex);
        }
        return encrypted;

    }

    // Caesar Decryption


    public static String caesarDecryption(String encryptedText, int key) {
        if (!isStringInBounds(encryptedText)) return OUT_OF_BOUNDS_MSG;

        String decrypted = "";
        for (int i = 0; i < encryptedText.length(); i++) {
            int eIndex = indexOf64(encryptedText.charAt(i));
            int pIndex = (eIndex - key) % RANGE;
            if (pIndex < 0) pIndex += RANGE;
            decrypted += ALPHABET64.charAt(pIndex);
        }
        return decrypted;
    }    
    private static boolean validInputs(String text, String key) {
        return key != null && key.length() > 0 &&
               isStringInBounds(text) && isStringInBounds(key);
    }

    //way to simiplfy mod operation in code
    private static int mod(int a, int m) {
        int r = a % m;
        return (r < 0) ? r + m : r;
    }

    private static int indexOf64(char ch) {
        return ALPHABET64.indexOf(ch);
    }

    private static int[] keyIndexes(String key) {
        int[] arr = new int[key.length()];
        for (int i = 0; i < key.length(); i++) {
            arr[i] = indexOf64(key.charAt(i));
        }
        return arr;
    }

    private static char[][] buildPlayfairMatrix(String key) {
        boolean[] used = new boolean[128];
        char[] sequence = new char[RANGE];
        int pos = 0;

        for (int i = 0; i < key.length(); i++) {
            char ch = key.charAt(i);
            if (!used[ch]) {
                used[ch] = true;
                sequence[pos++] = ch;
            }
        }
        for (int i = 0; i < ALPHABET64.length(); i++) {
            char ch = ALPHABET64.charAt(i);
            if (!used[ch]) {
                used[ch] = true;
                sequence[pos++] = ch;
            }
        }

        char[][] matrix = new char[8][8];
        int idx = 0;
        for (int r = 0; r < 8; r++) {
            for (int c = 0; c < 8; c++) {
                matrix[r][c] = sequence[idx++];
            }
        }
        return matrix;
    }

}
