/*
 * Class: CMSC203 
 * Instructor: Monshi
 * Description: JUnit Test testing each encrypt and decrypt method in CryptoManager
 * Due: 10/29/2025
 * Platform/compiler:
 * I pledge that I have completed the programming  assignment independently. 
*  I have not copied the code from a student or any source. 
*  I have not given my code to any student.
*  Print your Name here: Timothy Efendiev
*/


import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class CryptoManagerTestStudent {

    @Test
    void testVigenereEncryptDecrypt() {
        String plain = "HELLO WORLD 2025!";
        String key = "SECRET";
        String encrypted = CryptoManager.vigenereEncryption(plain, key);
        String decrypted = CryptoManager.vigenereDecryption(encrypted, key);
        assertEquals(plain, decrypted, "Vigenere decryption should return the original text.");
    }

    @Test
    void testPlayfairEncryptDecrypt() {
        String plain = "PLAYFAIR TEST 2025!";
        String key = "PUZZLEKEY";
        String encrypted = CryptoManager.playfairEncryption(plain, key);
        String decrypted = CryptoManager.playfairDecryption(encrypted, key);
        assertEquals(plain, decrypted, "Playfair decryption should return the original text.");
    }

    @Test
    void testCaesarEncryptDecrypt() {
        String plain = "CAESAR CIPHER 2025!";
        int key = 10;
        String encrypted = CryptoManager.caesarEncryption(plain, key);
        String decrypted = CryptoManager.caesarDecryption(encrypted, key);
        assertEquals(plain, decrypted, "Caesar decryption should return the original text.");
    }


}
