import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class CryptoManagerTestStudent {
	@BeforeEach
	void setUp() throws Exception {
	}

	@AfterEach
	void tearDown() throws Exception {
	}

	@Test
	static void testIsStringInBounds() {
		assertTrue(!CryptoManager.isStringInBounds("~"));
		assertTrue(CryptoManager.isStringInBounds("HELLO THIS IS A POTATO"));
	}

	@Test
	void testVigenereEncryption() {
		assertTrue(CryptoManager.isStringInBounds(CryptoManager.vigenereEncryption("HELLO I AM A GRACKLE", "GECKO" )));
	}

	@Test
	void testVigenereDecryption() {
		assertTrue(CryptoManager.vigenereDecryption(CryptoManager.vigenereEncryption("HELLO I AM A GRACKLE", "GECKO"), "GECKO").equalsIgnoreCase("hello i am a grackle"));
	}

	@Test
	void testPlayfairEncryption() {
		assertTrue(CryptoManager.playfairDecryption(CryptoManager.playfairEncryption("HELLO I AM A GRACKLE", "GECKO"), "GECKO").equalsIgnoreCase("hello i am a grackle"));
	}

	@Test
	void testPlayfairDecryption() {
		assertTrue(CryptoManager.playfairDecryption(CryptoManager.playfairEncryption("HELLO I AM A GRACKLE", "GECKO"), "GECKO").equalsIgnoreCase("hello i am a grackle"));
	}

	@Test
	void testCaesarEncryption() {
		assertTrue(CryptoManager.caesarEncryption("HELLO I AM A GRACKLE", 4).equalsIgnoreCase("lipps$m$eq$e$kvegopi"));
	}

	@Test
	void testCaesarDecryption() {
		assertTrue(CryptoManager.caesarDecryption("LIPPS$M$EQ$E$KVEGOPI", 4).equalsIgnoreCase("hello i am a grackle"));
	}

}
