/**
 * This class represents GFA test cases for a CryptoManager object.
 * 
 * @author Huseyin Aygun
 * @version 5/3/2025
 * 
 */
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


public class CryptoManagerTestPublic{

	 @BeforeEach
	void setUp(){
		
	}

    @AfterEach
	void tearDown(){

	}
	
    @Test
    void testIsStringInBounds() {
        assertTrue(CryptoManager.isStringInBounds("MONTGOMERY 2025!"));
        assertFalse(CryptoManager.isStringInBounds("Montgomery 2025!"));
        assertFalse(CryptoManager.isStringInBounds("MonTgomery #$%!_-"));
    }

    @Test
	void testVigenereEncryptDecrypt() {
        String plain = "MONTGOMERY 2025!";
        String key = "MNT132!";
        String encrypted = CryptoManager.vigenereEncryption(plain, key);
        String decrypted = CryptoManager.vigenereDecryption(encrypted, key);
        assertEquals(plain, decrypted);
    }
    
    @Test
    void testPlayfairEncryptDecrypt() {
        String plain = "MONTGOMERY 2025!";
        String key = "MNT132!";
        String encrypted = CryptoManager.playfairEncryption(plain, key);
        String decrypted = CryptoManager.playfairDecryption(encrypted, key);
        assertEquals("MONTGOMERY 2025!", decrypted);
    }

}
