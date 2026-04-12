package no.hvl.dat110.util;

/**
 * exercise/demo purpose in dat110
 * @author tdoy
 *
 */

import java.io.UnsupportedEncodingException;
import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class Hash { 
	
	
	public static BigInteger hashOf(String entity) {

		BigInteger hashint = null;

		// Task: Hash a given string using MD5 and return the result as a BigInteger.
		try {
		// we use MD5 with 128 bits digest
            MessageDigest md = MessageDigest.getInstance("MD5");
			// compute the hash of the input 'entity'
			//md.update(entity.getBytes());
			md.update(entity.getBytes(StandardCharsets.UTF_8));
			byte[] digest = md.digest();
			/* convert the hash into hex format
			StringBuilder hexString = new StringBuilder();
			for (byte b : digest) {
				String hex = Integer.toHexString(0xff & b);
				if (hex.length() == 1) hexString.append('0');
				hexString.append(hex);
			}*/
			String h = toHex(digest);
			// convert the hex into BigInteger
			//hashint = new BigInteger(hexString.toString(), 16);
			hashint = new BigInteger(h, 16);
			//hashint = new BigInteger(1, digest);
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }

		// return the BigInteger
		
		return hashint;
	}
	
	public static BigInteger addressSize() {
		
		// Task: compute the address size of MD5
		
		// compute the number of bits = bitSize()
		int bits = 128;
		// compute the address size = 2 ^ number of bits
		BigInteger size = BigInteger.valueOf(2).pow(bits);
		// return the address size
		return size;
	}
	
	public static int bitSize() {
		
		int digestlen = 0;
		
		// find the digest length
        MessageDigest md = null;
        try {
            md = MessageDigest.getInstance("MD5");
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
		digestlen = md.getDigestLength();

		return digestlen*8;
	}
	
	public static String toHex(byte[] digest) {
		StringBuilder strbuilder = new StringBuilder();
		for(byte b : digest) {
			strbuilder.append(String.format("%02x", b&0xff));
		}
		return strbuilder.toString();
	}

}
