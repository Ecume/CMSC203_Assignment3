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


public class CryptoManagerGFATest {

    @BeforeEach
	void setUp(){
		
	}

    @AfterEach
	void tearDown(){

	}
	
    @Test
    void testIsStringInBounds() {
        assertTrue(CryptoManager.isStringInBounds("MONTGOMERY"));
    }

    @Test
	public void testVigenereEncryptDecrypt() {
        String plain = "MONTGOMERY";
        String key = "MNT";
        String encrypted = CryptoManager.vigenereEncryption(plain, key);
        String decrypted = CryptoManager.vigenereDecryption(encrypted, key);
        assertEquals(plain, decrypted);
    }
    

}
