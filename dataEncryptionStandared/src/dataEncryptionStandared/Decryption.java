package dataEncryptionStandared;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;

public class Decryption {

	private int[] initialPermutation = { 58, 50, 42, 34, 26, 18, 10, 2, 60, 52, 44, 36, 28, 20, 12, 4, 62, 54, 46, 38,
			30, 22, 14, 6, 64, 56, 48, 40, 32, 24, 16, 8, 57, 49, 41, 33, 25, 17, 9, 1, 59, 51, 43, 35, 27, 19, 11, 3,
			61, 53, 45, 37, 29, 21, 13, 5, 63, 55, 47, 39, 31, 23, 15, 7 };

	private int[] finalPermutation = { 40, 8, 48, 16, 56, 24, 64, 32, 39, 7, 47, 15, 55, 23, 63, 31, 38, 6, 46, 14, 54,
			22, 62, 30, 37, 5, 45, 13, 53, 21, 61, 29, 36, 4, 44, 12, 52, 20, 60, 28, 35, 3, 43, 11, 51, 19, 59, 27, 34,
			2, 42, 10, 50, 18, 58, 26, 33, 1, 41, 9, 49, 17, 57, 25 };

	private static int[][] sBoxOne = { { 14, 4, 13, 1, 2, 15, 11, 8, 3, 10, 6, 12, 5, 9, 0, 7 },
			{ 0, 15, 7, 4, 14, 2, 13, 1, 10, 6, 12, 11, 9, 5, 3, 8 },
			{ 4, 1, 14, 8, 13, 6, 2, 11, 15, 12, 9, 7, 3, 10, 5, 0 },
			{ 15, 12, 8, 2, 4, 9, 1, 7, 5, 11, 3, 14, 10, 0, 6, 13 } };

	private static int[][] sBoxTwo = { { 15, 1, 8, 14, 6, 11, 3, 4, 9, 7, 2, 13, 12, 0, 5, 10 },
			{ 3, 13, 4, 7, 15, 2, 8, 14, 12, 0, 1, 10, 6, 9, 11, 5 },
			{ 0, 14, 7, 11, 10, 4, 13, 1, 5, 8, 12, 6, 9, 3, 2, 15 },
			{ 13, 8, 10, 1, 3, 15, 4, 2, 11, 6, 7, 12, 0, 5, 14, 9 } };

	private static int[][] sBoxThree = { { 10, 0, 9, 14, 6, 3, 15, 5, 1, 13, 12, 7, 11, 4, 2, 8 },
			{ 13, 7, 0, 9, 3, 4, 6, 10, 2, 8, 5, 14, 12, 11, 15, 1 },
			{ 13, 6, 4, 9, 8, 15, 3, 0, 11, 1, 2, 12, 5, 10, 14, 7 },
			{ 1, 10, 13, 0, 6, 9, 8, 7, 4, 15, 14, 3, 11, 5, 2, 12 } };

	private static int[][] sBoxFour = { { 7, 13, 14, 3, 0, 6, 9, 10, 1, 2, 8, 5, 11, 12, 4, 15 },
			{ 13, 8, 11, 5, 6, 15, 0, 3, 4, 7, 2, 12, 1, 10, 14, 9 },
			{ 10, 6, 9, 0, 12, 11, 7, 13, 15, 1, 3, 14, 5, 2, 8, 4 },
			{ 3, 15, 0, 6, 10, 1, 13, 8, 9, 4, 5, 11, 12, 7, 2, 14 } };

	private static int[][] sBoxFive = { { 2, 12, 4, 1, 7, 10, 11, 6, 8, 5, 3, 15, 13, 0, 14, 9 },
			{ 14, 11, 2, 12, 4, 7, 13, 1, 5, 0, 15, 10, 3, 9, 8, 6 },
			{ 4, 2, 1, 11, 10, 13, 7, 8, 15, 9, 12, 5, 6, 3, 0, 14 },
			{ 11, 8, 12, 7, 1, 14, 2, 13, 6, 15, 0, 9, 10, 4, 5, 3 } };

	private static int[][] sBoxSix = { { 12, 1, 10, 15, 9, 2, 6, 8, 0, 13, 3, 4, 14, 7, 5, 11 },
			{ 10, 15, 4, 2, 7, 12, 9, 5, 6, 1, 13, 14, 0, 11, 3, 8 },
			{ 9, 14, 15, 5, 2, 8, 12, 3, 7, 0, 4, 10, 1, 13, 11, 6 },
			{ 4, 3, 2, 12, 9, 5, 15, 10, 11, 14, 1, 7, 6, 0, 8, 13 } };

	private static int[][] sBoxSeven = { { 4, 11, 2, 14, 15, 0, 8, 13, 3, 12, 9, 7, 5, 10, 6, 1 },
			{ 13, 0, 11, 7, 4, 9, 1, 10, 14, 3, 5, 12, 2, 15, 8, 6 },
			{ 1, 4, 11, 13, 12, 3, 7, 14, 10, 15, 6, 8, 0, 5, 9, 2 },
			{ 6, 11, 13, 8, 1, 4, 10, 7, 9, 5, 0, 15, 14, 2, 3, 12 } };

	private static int[][] sBoxEight = { { 13, 2, 8, 4, 6, 15, 11, 1, 10, 9, 3, 14, 5, 0, 12, 7 },
			{ 1, 15, 13, 8, 10, 3, 7, 4, 12, 5, 6, 11, 0, 14, 9, 2 },
			{ 7, 11, 4, 1, 9, 12, 14, 2, 0, 6, 10, 13, 15, 3, 5, 8 },
			{ 2, 1, 14, 7, 4, 10, 8, 13, 15, 12, 9, 0, 3, 5, 6, 11 } };

	private static int[] ExpansionE = { 32, 1, 2, 3, 4, 5, 4, 5, 6, 7, 8, 9, 8, 9, 10, 11, 12, 13, 12, 13, 14, 15, 16,
			17, 16, 17, 18, 19, 20, 21, 20, 21, 22, 23, 24, 25, 24, 25, 26, 27, 28, 29, 28, 29, 30, 31, 32, 1 };
	private static int[] PermutationP = { 16, 7, 20, 21, 29, 12, 28, 17, 1, 15, 23, 26, 5, 18, 31, 10, 2, 8, 24, 14, 32,
			27, 3, 9, 19, 13, 30, 6, 22, 11, 4, 25 };

	private String cipherTextAsBinary = "";
	private String initialcipherText = "";
	private ArrayList<String> myList = new ArrayList<String>();
	private ArrayList<String> cipherTextAfterInitialPermutation = new ArrayList<String>();
	private KeyGeneration keyGeneration = new KeyGeneration();
	private String cipherTextAfterS_Boxes = "";
	private String cipherTextAfterPermutationTable = "";
	private String cipherTextAfterXORwithF_function = "";
	private String cipherTextAfterFinalPermutation = "";
	private ArrayList<String> list = new ArrayList<String>();
	String setAgain = "";
	File file = new File("input.txt");
	File file2 = new File("output.txt");

	public Decryption() {

	}

	public void setciphernText(String setAgain) {
		initialcipherText = setAgain;

	}

	public void setMyList() {
		myList.clear();
	}

	public ArrayList<String> getMyList() {
		return myList;
	}

	public void cipherTextConvertItToBinary(String cipherText) {
		initialcipherText = "";
		myList.clear();
		for (int i = 0; i < cipherText.length(); i++) { // To convert the plain text to binary

			String cipherTextInBinary = Integer.toBinaryString(cipherText.charAt(i));

			while (cipherTextInBinary.length() < 8) { // if each character is less the 8 bit we pad it in the lest side
				cipherTextInBinary = '0' + cipherTextInBinary;
			}
			initialcipherText += cipherTextInBinary; // add all the character in this variable to creat the plain text
														// in
														// binary

		}

		while (initialcipherText.length() > 0) {

			if (initialcipherText.length() < 64) { // if the length of the plain text exceeds 64 bit we need to divide
													// each 64 bit in a block and store it in array list
													// then the reminder if it not =64 bit we need to pad it

				while (initialcipherText.length() < 64) {

					initialcipherText += '0';

				}

				myList.add(initialcipherText);
				break;

			}

			else {

				String cutcipherText = initialcipherText.substring(0, 64);
				myList.add(cutcipherText);

				initialcipherText = initialcipherText.substring(64);
			}

		}

		for (int i = 0; i < myList.size(); i++) { // printing the plain text in binary
			System.out.println(" the cipherText in binary is :  " + myList.get(i));

		}

	}

	public boolean cipherTextAsHexaToBinary(String cipherTextAsHexa) {// this method if the plain text in (Base 16) we
																		// need to treat it according the folwoing -->

		// to check the index of the string
		initialcipherText = "";
		myList.clear();
		for (int i = 0; i < cipherTextAsHexa.length(); i++) {
			// check if the plain text that invoke to the method all the char of it in hexa
			// system otherwise it will drop
			if ((cipherTextAsHexa.charAt(i) >= 'a' && cipherTextAsHexa.charAt(i) <= 'f')
					|| (cipherTextAsHexa.charAt(i) >= 'A' && cipherTextAsHexa.charAt(i) <= 'F')
					|| (Character.isDigit(cipherTextAsHexa.charAt(i)))) {

			} else {
				return true;
			}
		}

		for (int i = 0; i < cipherTextAsHexa.length(); i++) { // convert from hex system to binary system using the
																// wrapper class

			int cipherTextHexAsValueHex = Integer.parseInt(cipherTextAsHexa.charAt(i) + "", 16);
			String cipherTextAsHexaInBainry = Integer.toBinaryString(cipherTextHexAsValueHex);

			while (cipherTextAsHexaInBainry.length() < 4) { // if the result after convert to binary less than 4 bit we
															// need to pad it
				cipherTextAsHexaInBainry = '0' + cipherTextAsHexaInBainry;

			}

			initialcipherText = initialcipherText + cipherTextAsHexaInBainry;

		}

		while (initialcipherText.length() > 0) { // if the length of the plain text less than 64 we need to pad it

			if (initialcipherText.length() < 64) {

				while (initialcipherText.length() < 64) {
					initialcipherText += '0';
				}
				myList.add(initialcipherText); // add final result to the array list
				break;

			}

			else {
				String cutcipherText = initialcipherText.substring(0, 64);
				// if the length of the plain text exceeds 64 bit we need to divide each 64 bit
				// in a block and store it in array list
				// then the reminder if it not =64 bit we need to pad it
				myList.add(cutcipherText);

				initialcipherText = initialcipherText.substring(64);
			}

		}

		for (int i = 0; i < myList.size(); i++) { // printing the result after convert it to binary
			System.out.println(" the cipherText in binary System : " + myList.get(i));

		}

		return false;

	}

	public void implementInitialPermutation() {
		String cipherTextInitialPermutation = "";
		cipherTextAfterInitialPermutation.clear();

		// (TO IMPLEMENT INITIAL PERMUTATION ) //

		for (int i = 0; i < myList.size(); i++) {

			for (int j = 0; j < initialPermutation.length; j++) {

				cipherTextInitialPermutation += myList.get(i).charAt(initialPermutation[j] - 1);
			}

			cipherTextAfterInitialPermutation.add(cipherTextInitialPermutation); // ADD THE RESULT IN ARRAY LIST
			cipherTextInitialPermutation = "";

		}

		for (int i = 0; i < cipherTextAfterInitialPermutation.size(); i++) {// this loop to print the result after
																			// implement the Initial Permutation
			// NOTE :Initial Permutation to make the data more complex
			System.out.println(
					"the cipherText after IP (Message after IP (64-bit) : " + cipherTextAfterInitialPermutation.get(i));
		}

	}

	public ArrayList<String> getcipherTextAfterInitialPermutation() {
		return cipherTextAfterInitialPermutation;
	}

	public void dividecipherText(ArrayList<String> revlist) {

		for (int i = 0; i < cipherTextAfterInitialPermutation.size(); i++) { // we need to spilt each index in left side
																				// and right side to enter them in
																				// F-function

			String left = cipherTextAfterInitialPermutation.get(i).substring(0, 32);
			String right = cipherTextAfterInitialPermutation.get(i).substring(32);
			int count = 1;

			System.out.println(" the left side after splitting is to enter it in encryption :-->  " + left);

			System.out.println(" the right side after splitting is to enter it in encryption :-->  " + right);

			while (count <= 16) {
				cipherTextAfterXORwithF_function = "";
				F_function(right, revlist, count);

				// Know implement XOR with() and left side (Mixer)

				for (int j = 0; j < cipherTextAfterPermutationTable.length(); j++) {

					if (cipherTextAfterPermutationTable.charAt(j) == left.charAt(j)) { // ( XOR-METHOD)
						cipherTextAfterXORwithF_function += '0';
					} else {
						cipherTextAfterXORwithF_function += '1';
					}

				}
				System.out.println(" cipherTextAfterXORwithF_function : " + cipherTextAfterXORwithF_function
						+ " Round : " + count + " \n" + " the key in this round is : " + revlist.get(i));

				// (SWAPPER)

				String temp = right;

				right = cipherTextAfterXORwithF_function;
				left = temp;

				count++;
			}
			String result = right.concat(left);

			implementFinalPermutation(result); // AFTER THE 16 ROUND we implement final Permutation and it is the cipher
												// text 64 bit !
			count = 1; // reset the counter

		}

	}

	public void F_function(String right, ArrayList<String> revlist, int count) {
		String cipherTextAfterExpansion = "";
		String cipherTextAfterXOR = "";
		String keyOfRounds = revlist.get(count - 1);
		// System.out.println(" the lenght of key round is : "+keyOfRounds.length());
		for (int i = 0; i < ExpansionE.length; i++) {

			cipherTextAfterExpansion += right.charAt(ExpansionE[i] - 1);

		}

		System.out.println(" (IN ROUND --> : )" + keyOfRounds);

		System.out.println("\n cipher Text After Expansion : " + cipherTextAfterExpansion);
//		System.out.println(" the lenght of the plain text after  Expansion : " + plainTextAfterExpansion.length());
//		System.out.println(" the key generation lenght is : " + list.size());

//		for (int i = 0; i < list.size(); i++) {
//			System.out.println("lalallalal" +list.get(i));
//		}

//		System.out.println(keyOfRounds);
//		System.out.println(plainTextAfterExpansion);
//		
		for (int i = 0; i < cipherTextAfterExpansion.length(); i++) { // KNOW XOR

			if (cipherTextAfterExpansion.charAt(i) == keyOfRounds.charAt(i)) {
				cipherTextAfterXOR += '0';
			} else {
				cipherTextAfterXOR += '1';
			}

		}

		System.out.println(" the cipher Text After XOR  : " + cipherTextAfterXOR + "\n");
		System.out.println(" the lenght of the : " + cipherTextAfterXOR.length() + "\n");

		S_boxSubstitution(cipherTextAfterXOR);

		implementPermutation(cipherTextAfterS_Boxes);

	}

	public void S_boxSubstitution(String cipherTextAfterXOR) {
		cipherTextAfterS_Boxes = "";

		implementS_boxSubstitution(cipherTextAfterXOR.substring(0, 6), sBoxOne);
		implementS_boxSubstitution(cipherTextAfterXOR.substring(6, 12), sBoxTwo);
		implementS_boxSubstitution(cipherTextAfterXOR.substring(12, 18), sBoxThree);
		implementS_boxSubstitution(cipherTextAfterXOR.substring(18, 24), sBoxFour);
		implementS_boxSubstitution(cipherTextAfterXOR.substring(24, 30), sBoxFive);
		implementS_boxSubstitution(cipherTextAfterXOR.substring(30, 36), sBoxSix);
		implementS_boxSubstitution(cipherTextAfterXOR.substring(36, 42), sBoxSeven);
		implementS_boxSubstitution(cipherTextAfterXOR.substring(42), sBoxEight);

		System.out.println(" After S_boxSubstitution is : " + cipherTextAfterS_Boxes + "\n");

	}

	public void implementS_boxSubstitution(String half, int[][] sBox) {
		String firstBit = half.charAt(0) + "";
		String lastBit = half.charAt(half.length() - 1) + "";
		String rowAsBinary = firstBit.concat(lastBit);

		System.out.println(" row in binary :" + rowAsBinary);
		String columnAsBinary = half.substring(1, 5);////////////////////

		System.out.println(" column in binary :" + columnAsBinary);

		int row = Integer.parseInt(rowAsBinary, 2);
		int column = Integer.parseInt(columnAsBinary, 2);

		System.out.println(" row is : " + row + " columan is : " + column);

		int answerInDec = sBox[row][column];

		String answerAsBinary = Integer.toBinaryString(answerInDec);

		while (answerAsBinary.length() < 4) {

			answerAsBinary = '0' + answerAsBinary;
		}

		cipherTextAfterS_Boxes += answerAsBinary;

	}

	public void implementPermutation(String resultS_Boxs) {

		cipherTextAfterPermutationTable = "";
		for (int i = 0; i < PermutationP.length; i++) {
			cipherTextAfterPermutationTable += resultS_Boxs.charAt(PermutationP[i] - 1);

		}

		System.out.println(" the cipher Text after Permutation Table : " + cipherTextAfterPermutationTable);

	}

	public void implementFinalPermutation(String cipherTextAfterPermutationTable) {
		cipherTextAfterFinalPermutation = "";

		for (int i = 0; i < finalPermutation.length; i++) {

			cipherTextAfterFinalPermutation += cipherTextAfterPermutationTable.charAt(finalPermutation[i] - 1);

		}
		list.add(cipherTextAfterPermutationTable);

		// System.out.println(" the cipher text is : " +
		// cipherTextAfterFinalPermutation);

	}

	public String getPlainTextAsHexa() {// the cipher text as Hexa format
		String result = "";
		// System.out.println(" \n the cipher text in hex System is : \n");

		for (int j = 0; j < list.size(); j++) {
			for (int i = 0; i < cipherTextAfterFinalPermutation.length(); i += 4) {

				String fourBit = cipherTextAfterFinalPermutation.substring(i, i + 4);

				int decimal = Integer.parseInt(fourBit, 2);

				// System.out.print(Integer.toHexString(decimal).toUpperCase());

				result += Integer.toHexString(decimal).toUpperCase();

			}
		}

		System.out.println("\n===================================================\n");
		return result;
	}

	public String getPlainTextAsASCIIcode() {
		String result = "";
		// System.out.println(" the cipher text as ASCII code : ");

		for (int i = 0; i < cipherTextAfterFinalPermutation.length(); i += 8) {

			String eightBit = cipherTextAfterFinalPermutation.substring(i, i + 8);

			int decimal = Integer.parseInt(eightBit, 2);

			result += (char) decimal;

		}
		System.out.println("\n===================================================\n");
		return result;
	}


}
