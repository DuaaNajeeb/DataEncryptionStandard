package dataEncryptionStandared;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;

import java.security.NoSuchAlgorithmException;

public class KeyGeneration {

	private static int[] permutedChoice_1 = { 57, 49, 41, 33, 25, 17, 9, 1, 58, 50, 42, 34, 26, 18, 10, 2, 59, 51, 43,
			35, 27, 19, 11, 3, 60, 52, 44, 36, 63, 55, 47, 39, 31, 23, 15, 7, 62, 54, 46, 38, 30, 22, 14, 6, 61, 53, 45,
			37, 29, 21, 13, 5, 28, 20, 12, 4 };

	private int[] PermutedChoice_2 = { 14, 17, 11, 24, 1, 5, 3, 28, 15, 6, 21, 10, 23, 19, 12, 4, 26, 8, 16, 7, 27, 20,
			13, 2, 41, 52, 31, 37, 47, 55, 30, 40, 51, 45, 33, 48, 44, 49, 39, 56, 34, 53, 46, 42, 50, 36, 29, 32 };

	private String key = "";
	private String initialkey = "";
	private String keyAfterPermutedChoice_1 = "";
	private ArrayList<String> list = new ArrayList<String>();

	public KeyGeneration() {

	}

	// ABCDEFGH
	public ArrayList<String> getList() {
		return list;
	}

	public void setInitialkey(String setAgain) {
		this.initialkey = setAgain;
	}

	public boolean setkeyfromUser(String keyUser) {
		initialkey = "";
		keyAfterPermutedChoice_1 = "";
		for (int i = 0; i < keyUser.length(); i++) {
			String keyInBinary = Integer.toBinaryString(keyUser.charAt(i));

			while (keyInBinary.length() < 8) {
				keyInBinary = '0' + keyInBinary;
			}
			initialkey += keyInBinary;

		}

		if (initialkey.length() == 64) {
			System.out.println("the initial key in binary is : " + initialkey);
			System.out.println("----------------------------------------------------");

			for (int i = 0; i < permutedChoice_1.length; i++) {
				// To implement PermutedChoice PC-1

				keyAfterPermutedChoice_1 = keyAfterPermutedChoice_1 + initialkey.charAt(permutedChoice_1[i] - 1);

			}
			System.out.println(" The Key After Permuted Choice PC_1 :  " + keyAfterPermutedChoice_1);

			return false;
		} else {
			System.out.println(" this key not valid please enter again 8 charactre : ");
			initialkey = "";

			return true;
		}

	}

	public void dividekeftAndRight() {
		int count = 1;

		while (count <= 16) {

			String rightSide = keyAfterPermutedChoice_1.substring(0, 28);
			String leftSide = keyAfterPermutedChoice_1.substring(28);

			leftShift(rightSide, leftSide, count);

			count++;
		}

		count = 1;

	}

	public void leftShift(String rightSide, String leftSide, int count) {
		String leftShiftRight;
		String leftShiftLeft;
		String concatAfterLeftAndShift = "";

		if (count == 1 || count == 2 || count == 9 || count == 16) {
			leftShiftRight = rightSide.substring(1) + rightSide.charAt(0);

			leftShiftLeft = leftSide.substring(1) + leftSide.charAt(0);

			concatAfterLeftAndShift = leftShiftRight.concat(leftShiftLeft);

			System.out.println(" the right side of round : " + count + " is : " + leftShiftRight);
			System.out.println(" the left side : " + count + " is : " + leftShiftLeft);
			System.out.println("------------------------------------------------------------");
		}

		else {
			leftShiftRight = rightSide.substring(2) + rightSide.substring(0, 2);
			leftShiftLeft = leftSide.substring(2) + leftSide.substring(0, 2);
			;

			concatAfterLeftAndShift = leftShiftRight.concat(leftShiftLeft);
			System.out.println(" the right side of round : " + count + " is : " + leftShiftRight);
			System.out.println(" the left side : " + count + " is : " + leftShiftLeft);
			System.out.println("------------------------------------------------------------");

		}

		keyAfterPermutedChoice_1 = concatAfterLeftAndShift;
		implementPermutedChoice_2(concatAfterLeftAndShift);

	}

	public void implementPermutedChoice_2(String concatAfterLeftAndShift) {
		String keyAfterPermutedChoice_2 = "";

		for (int i = 0; i < PermutedChoice_2.length; i++) {
			keyAfterPermutedChoice_2 += concatAfterLeftAndShift.charAt(PermutedChoice_2[i] - 1);
		}
		list.add(keyAfterPermutedChoice_2);

		keyAfterPermutedChoice_2 = "";

	}

	public boolean hexKey(String hexadecimalKey) {
		initialkey = "";
		keyAfterPermutedChoice_1 = "";
		// to check the index of the string

		for (int i = 0; i < hexadecimalKey.length(); i++) {

			if ((hexadecimalKey.charAt(i) >= 'a' && hexadecimalKey.charAt(i) <= 'f')
					|| (hexadecimalKey.charAt(i) >= 'A' && hexadecimalKey.charAt(i) <= 'F')
					|| (Character.isDigit(hexadecimalKey.charAt(i)))) {

			} else {
				return true;
			}
		}
		// initialkey

		for (int i = 0; i < hexadecimalKey.length(); i++) {

			int keyHexAsValueHex = Integer.parseInt(hexadecimalKey.charAt(i) + "", 16);
			String keyInBainry = Integer.toBinaryString(keyHexAsValueHex);

			while (keyInBainry.length() < 4) {
				keyInBainry = '0' + keyInBainry;

			}

			initialkey = initialkey + keyInBainry;

		}

		System.out.println(" the inial key in hex is : " + initialkey);

		if (initialkey.length() == 64) {

			for (int i = 0; i < permutedChoice_1.length; i++) {
				// To implement PermutedChoice PC-1

				keyAfterPermutedChoice_1 = keyAfterPermutedChoice_1 + initialkey.charAt(permutedChoice_1[i] - 1);

			}
			System.out.println(" The Key After Permuted Choice PC_1 :  " + keyAfterPermutedChoice_1);

			return false;

		} else {
			System.out.println(" the lenght if key in hexa Decimal not equal 64 :(");
			return true;
		}

	}

	public void randomKey() {
		KeyGenerator keyGen;
		try {
			keyGen = KeyGenerator.getInstance("DES");
			SecretKey secretKey = keyGen.generateKey();
			byte[] keyBytes = secretKey.getEncoded();

			for (int i = 0; i < keyBytes.length; i++) {
				System.out.println(keyBytes.length);
				String keyRandom = Integer.toBinaryString(keyBytes[i]);

				while (keyRandom.length() < 8) {
					keyRandom = '0' + keyRandom;
				}

				initialkey = initialkey + keyRandom;

			}

			System.out.println(" the initialkey Random key in Bianary is : " + initialkey + "and the lenght "
					+ initialkey.length());

			for (int j = 0; j < permutedChoice_1.length; j++) {
				// To implement PermutedChoice PC-1

				keyAfterPermutedChoice_1 = keyAfterPermutedChoice_1 + initialkey.charAt(permutedChoice_1[j] - 1);

			}
			System.out.println(" The Key After Permuted Choice PC_1 :  " + keyAfterPermutedChoice_1);

		} catch (NoSuchAlgorithmException e) {
			System.out.println(e.getMessage());
		}

	}

	public ArrayList<String> getArrayReversToDecryption() {
		Collections.reverse(list);
		return list;

	}

	public void getKeyAsHexa() {// the cipher text as Hexa format

		for (int i = 0; i < list.size(); i++) {
			for (int j = 0; j < list.get(i).length(); j += 4) {

				String fourBit = list.get(i).substring(j, j + 4);

				int decimal = Integer.parseInt(fourBit, 2);

				System.out.print(Integer.toHexString(decimal).toUpperCase());
			}
			System.out.println();

		}
	}

}
