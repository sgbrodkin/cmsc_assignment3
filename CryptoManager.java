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

public class CryptoManager { 
//TODO make sure everything is in bounds
    private static final char LOWER_RANGE = ' ';
    private static final char UPPER_RANGE = '_';
    private static final int RANGE = UPPER_RANGE - LOWER_RANGE + 1;
    // Use 64-character matrix (8X8) for Playfair cipher  
    private static final String ALPHABET64 = " ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789!\"#$%&'()*+,-./:;<=>?@[\\]^_";
    
    


    public static boolean isStringInBounds(String plainText) {
        for (int i = 0; i < plainText.length(); i++) {
            if (!(plainText.charAt(i) >= LOWER_RANGE && plainText.charAt(i) <= UPPER_RANGE)) {
                return false;
            }
        }
        return true;
    }

	/**
	 * Vigenere Cipher is a method of encrypting alphabetic text 
	 * based on the letters of a keyword. It works as below:
	 * 		Choose a keyword (e.g., KEY).
	 * 		Repeat the keyword to match the length of the plaintext.
	 * 		Each letter in the plaintext is shifted by the position of the 
	 * 		corresponding letter in the keyword (A = 0, B = 1, ..., Z = 25).
	 */   

    public static String vigenereEncryption(String plainText, String key) {
    	String encryptedText = "";
    	String keyBase = key;
    	if(!isStringInBounds(plainText)) {
    		return "The selected string is not in bounds, Try again.";
    	}
    	while(key.length()<plainText.length()) {
    		key+=keyBase;
    	}
    	for(int i = 0; i<plainText.length(); i++) {
    		if(plainText.charAt(i)+key.charAt(i)>=32&&plainText.charAt(i)+key.charAt(i)<96) {
    			encryptedText+=(char)(plainText.charAt(i)+(key.charAt(i)));
    		} else if(plainText.charAt(i)+key.charAt(i)<159) {
    			encryptedText+=(char)(plainText.charAt(i)+(key.charAt(i)-64));
    		} else {
    			encryptedText+=(char)(plainText.charAt(i)+(key.charAt(i)-128));
    		}
    	}
    	return encryptedText;
    }
    // Vigenere Decryption
    public static String vigenereDecryption(String encryptedText, String key) {
    	String decryptedText = "";
    	String keyBase = key;
    	if(!isStringInBounds(encryptedText)) {
    		return "The selected string is not in bounds, Try again.";
    	}
    	while(key.length()<encryptedText.length()) {
    		key+=keyBase;
    	}
    	for(int i = 0; i<encryptedText.length(); i++) {
    		if(encryptedText.charAt(i)-key.charAt(i)>=32&&encryptedText.charAt(i)-key.charAt(i)<96) {
    			decryptedText+=(char)(encryptedText.charAt(i)-(key.charAt(i)));
    		} else if (encryptedText.charAt(i)-key.charAt(i)>=-32) {
    			decryptedText+=(char)(encryptedText.charAt(i)-(key.charAt(i))+64);
    		} else {
    			decryptedText+=(char)(encryptedText.charAt(i)-(key.charAt(i))+128);
    		}
    	}
    	return decryptedText;    
    }


	/**
	 * Playfair Cipher encrypts two letters at a time instead of just one.
	 * It works as follows:
	 * A matrix (8X8 in our case) is built using a keyword
	 * Plaintext is split into letter pairs (e.g., ME ET YO UR).
	 * Encryption rules depend on the positions of the letters in the matrix:
	 *     Same row: replace each letter with the one to its right.
	 *     Same column: replace each with the one below.
	 *     Rectangle: replace each letter with the one in its own row but in the column of the other letter in the pair.
	 */    

    public static String playfairEncryption(String plainText, String key) {
    	 String encryptedText = "";
         char[][] matrix = new char[8][8];
         boolean clean;
         int charLocations;
         int xLoc = 0;
         if(!isStringInBounds(plainText)) {
     		return "The selected string is not in bounds, Try again.";
     	}
         for(int i = 0; i<key.length(); i++) {
        	 matrix[i/8][i%8] = key.charAt(i);
        	 if(key.charAt(i)=='#') {
        		 xLoc = i;
        	 }
         }
         //tracking which from the master list we're trying to add right now
         int k = 0;
         //looping over the matrix
         for(int j = key.length(); j<64; j++) {
        	 clean = true;
        	 //checking to see if we've already put this character in
        	 for(int m = 0; m<key.length(); m++) {
        		 if(key.charAt(m)==ALPHABET64.charAt(k)) {
        			 clean = false;
        		 }
        	 }
        	 //if we haven't. then we can just add it in the next spot
        	 if(clean) {
        		matrix[j/8][j%8] = ALPHABET64.charAt(k);
        	 } else {
        		 //if already put in, have to make sure we don't skip an entry 
        		 j--;
        	 }
        	 k++;
         }
         if(plainText.length()%2==1) {
        	plainText+="#";
         }
         for(int n = 0; n<plainText.length(); n+=2) {
        	 charLocations = 0;
        	 for(int p = 0; p<64; p++) {
        		if(matrix[p/8][p%8]==plainText.charAt(n)) {
        			charLocations+=p*100;
        		}
        		if(matrix[p/8][p%8]==plainText.charAt(n+1)) {
        			charLocations+=p;
        		}
        		if(matrix[p/8][p%8]=='#') {
        			xLoc=p;
        		}
        		
        	 }
        	 //double letter protection
        	 if(charLocations%101==0) {
        		 charLocations -= (charLocations/101);
        		 charLocations += xLoc;
        	 }
        	 //row case
        	 if((charLocations%100)/8==(charLocations/100)/8) {
        		 if(((charLocations/100)+1)%8==0) {
        			 encryptedText+=matrix[(charLocations/100)/8][0];
        		 } else {
        			 encryptedText+=matrix[(charLocations/100)/8][(charLocations/100)%8+1];
        		 }
        		 if(((charLocations%100)+1)%8==0) {
        			 encryptedText+=matrix[(charLocations%100)/8][0];
        		 } else {
        			 encryptedText+=matrix[(charLocations%100)/8][(charLocations%100)%8+1];
        		 }
        	 //column case
        	 } else if((charLocations%100)%8==(charLocations/100)%8) {
        		 if(((charLocations/100)+1)/8==7) {
        			 encryptedText+=matrix[0][(charLocations/100)%8];
        		 } else {
        			 encryptedText+=matrix[(charLocations/100/8)+1][(charLocations/100)%8];
        		 }
        		 if(((charLocations%100)+1)/8==7) {
        			 encryptedText+=matrix[0][(charLocations%100)%8];
        		 } else {
        			 encryptedText+=matrix[(charLocations%100)/8+1][(charLocations%100)%8];
        		 }
        	 //rectangle case
        	 } else {
        		 encryptedText+=matrix[(charLocations/100)/8][(charLocations%100)%8];
        		 encryptedText+=matrix[(charLocations%100/8)][(charLocations/100)%8];
        	 }
         }
         return encryptedText;
    }

    // Playfair Decryption
    public static String playfairDecryption(String encryptedText, String key) {
    	 String decryptedText = "";
         char[][] matrix = new char[8][8];
         boolean clean;
         int char1Row = -1;
         int char1Col = -1;
         int char2Row = -1;
         int char2Col = -1;
         int xLoc = 0;
         for(int i = 0; i<key.length(); i++) {
        	 matrix[i/8][i%8] = key.charAt(i);
        	 if(key.charAt(i)=='#') {
        		 xLoc = i;
        	 }
         }
         if(!isStringInBounds(encryptedText)) {
     		return "The selected string is not in bounds, Try again.";
     	}
         //tracking which from the master list we're trying to add right now
         int k = 0;
         //looping over the matrix
         for(int j = key.length(); j<64; j++) {
        	 clean = true;
        	 //checking to see if we've already put this character in
        	 for(int m = 0; m<key.length(); m++) {
        		 if(key.charAt(m)==ALPHABET64.charAt(k)) {
        			 clean = false;
        		 }
        	 }
        	 //if we haven't. then we can just add it in the next spot
        	 if(clean) {
        		matrix[j/8][j%8] = ALPHABET64.charAt(k);
        		if(ALPHABET64.charAt(k)=='#') {
           		 xLoc = j;
           	 	}
        	 } else {
        		 //if already put in, have to make sure we don't skip an entry 
        		 j--;
        	 }
        	 k++;
         }
         for(int m = 0; m<encryptedText.length(); m+=2) {
        	 //search for chars
        	 for(int n = 0; n<64; n++){
        		 if(encryptedText.charAt(m)==matrix[n/8][n%8]) {
        			 char1Row = n/8;
        			 char1Col = n%8;
        		 }
        		 if(encryptedText.charAt(m+1)==matrix[n/8][n%8]) {
        			 char2Row = n/8;
        			 char2Col = n%8;
        		 }
        	 }
        	 //if in same row
        	 if(char1Row==char2Row) {
        		 if(char1Col==0) {
        			decryptedText+=matrix[char1Row][7];
        			if(matrix[char1Row][char2Col-1]!='#') {
        				decryptedText+=matrix[char1Row][char2Col-1];
        			} else {
        				decryptedText+=matrix[char1Row][7];
        			}
        		 } else if(char2Col == 0) {
        			 decryptedText+=matrix[char1Row][char1Col-1];
        			 if(matrix[char1Row][7]!='#') {
        				 decryptedText+=matrix[char1Row][7];
        			 } else {
        				 decryptedText+=matrix[char1Row][char1Col-1];
        			 }
        		 }else {
        			 decryptedText+=matrix[char1Row][char1Col-1];
        			 if(matrix[char1Row][char2Col-1]!='#') {
        				 decryptedText+=matrix[char1Row][char2Col-1];
        			 } else {
        				 decryptedText+=matrix[char1Row][char1Col-1];
        			 }
        		 }
        	 } 
        	 //if same column
        	 else if (char2Col==char1Col) {
        		 if(char1Row == 0) {
        			 decryptedText+=matrix[7][char2Col];
        			 if(matrix[char2Row-1][char2Col]!='#') {
        				 decryptedText+=matrix[char2Row-1][char2Col];
        			 } else {
        				 decryptedText+=matrix[7][char2Col];
        			 }
        		 } else if(char2Row == 0) {
        			 decryptedText+=matrix[char1Row-1][char2Col];
        			 if(matrix[7][char2Col]!='#') {
        				 decryptedText+=matrix[7][char2Col];
        			 } else {
        				 decryptedText+=matrix[char1Row-1][char2Col];
        			 }
        		 }else {
        			 decryptedText+=matrix[char1Row-1][char2Col];
        			 if(matrix[char2Row-1][char2Col]!='#') {
        				 decryptedText+=matrix[char2Row-1][char2Col];
        			 } else {
        				 decryptedText+=matrix[char1Row-1][char2Col];
        			 }
        		 }
        	 }
        	 //rectangle
        	 else {
        		 decryptedText+=matrix[char1Row][char2Col];
        		 if(matrix[char2Row][char1Col]!='#') {
        			 decryptedText+=matrix[char2Row][char1Col];
        		 } else {
        			 decryptedText+=matrix[char1Row][char2Col];
        		 }
        	 }
        	 
         }
    	return decryptedText;
    }

    /**
     * Caesar Cipher is a simple substitution cipher that replaces each letter in a message 
     * with a letter some fixed number of positions down the alphabet. 
     * For example, with a shift of 3, 'A' would become 'D', 'B' would become 'E', and so on.
     */    
 
    public static String caesarEncryption(String plainText, int key) {
    	String encryptedText = "";
    	if(!isStringInBounds(plainText)) {
    		return "The selected string is not in bounds, Try again.";
    	}
    	for(int i = 0; i<plainText.length(); i++) {
    		if(plainText.charAt(i)+key<=UPPER_RANGE&&plainText.charAt(i)+key>=LOWER_RANGE) {
    			encryptedText+=(char)(plainText.charAt(i)+key);
    		} else if (plainText.charAt(i)+key>UPPER_RANGE) {
    			encryptedText+=(char)(plainText.charAt(i)+key-RANGE);
    		} else {
    			encryptedText+=(char)(plainText.charAt(i)+key+RANGE);
    		}
    	}
    	return encryptedText;
    }

    // Caesar Decryption
    public static String caesarDecryption(String encryptedText, int key) {
    	return caesarEncryption(encryptedText, -key);
    }    

}
