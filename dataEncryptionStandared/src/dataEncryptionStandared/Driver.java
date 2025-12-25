package dataEncryptionStandared;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Driver {
	public static void printMenue() {
		System.out.println(" here is the meue please enter your choice : \n");
		System.out.println(" any wrong entery the program will shut down !\n ");
		System.out.println(" 1. Key Expansion \n");
		System.out.println(" 2. Encrypt \n");
		System.out.println(" 3. Decrypt \n");
		System.out.println(" 4. Cryptanalysis: Kasiski Examination \n");
		System.out.println(" 5. Exit \n ");
		System.out.println("=====================================================");
	}

	public static void readingChoice() {
		System.out.println(" did you want to read from ==> : \n");
		System.out.println(" 1- consol \n");
		System.out.println(" 2- file \n");
		System.out.println("----------------------------------------------------------");

	}

	public static void numberingSystem() {
		System.out.println(" 1- enter it as word (String ) like abcdefes containg only 8 cha \n");
		System.out.println(
				" 2- enter it as hexaDecemail : \n  Hexadecimal mean the char bettween ( a --> f ) or ( A-->F ) of ( 1--> 9)\n");
		System.out.println("----------------------------------------------------------");
	}

	public static void enteringKey() {
		System.out.println(" which type  of key do you need : \n");
		System.out.println(" 1- entering by user \n");
		System.out.println(" 2- generated it random \n");
		System.out.println("----------------------------------------------------------");
	}

	public static void main(String[] args) throws ArrayIndexOutOfBoundsException, FileNotFoundException {
		Scanner input = new Scanner(System.in);
		KeyGeneration key = new KeyGeneration();
		int choice, choiceEnteringKey, choiceisTrueNumberingSystem;
		String keyFromUser, setAgain = "", plainText, plainTextAsHexa, cipherText, cipherTextAsHexa;
		Encryption encryption = new Encryption();
		Decryption decryption = new Decryption();
        File file=new File("input.txt");
		do {
			printMenue();
			choice = input.nextInt();

			switch (choice) {

			case 1: {// key Expansion
				enteringKey(); // to print if the key random or from user

				boolean isTrueenteringKey = true;
				while (isTrueenteringKey) {
					choiceEnteringKey = input.nextInt();

					switch (choiceEnteringKey) {
					case 1: {

						System.out.println(
								" please enter the key as you want  we have a condition \n ** the key length should ne 64 bit otherwise it will droped **\n ");
						boolean isTrueNumberingSystem = true;

						while (isTrueNumberingSystem) {// this loop to keep ask the to enter true choice of numbering
														// system menue

							numberingSystem();
							choiceisTrueNumberingSystem = input.nextInt();

							switch (choiceisTrueNumberingSystem) {

							case 1: {// entering the key as String

								isTrueNumberingSystem = false;
								System.out.println(" the key as String ");
								keyFromUser = input.next();
								boolean totest = key.setkeyfromUser(keyFromUser);

								while (totest) { // this for loop to keep ask the user to enter true key
									keyFromUser = input.next();
									totest = key.setkeyfromUser(keyFromUser);

								}
								// key.impplementPermutedChoice();
								key.setInitialkey(setAgain);

								key.dividekeftAndRight();
								// in there to keep doing of generated 16 key
								key.setInitialkey(setAgain);
								int j = 1;
								for (int i = 0; i < key.getList().size(); i++) {

									System.out.println(
											" the key in round :  " + j + " in binary is :  " + key.getList().get(i));
									j++;

									System.out.println(
											"----------------------------------------------------------------------");

								}

							}
								break;

							case 2: {// entering the key as hexaDecamial

								isTrueNumberingSystem = false;
								System.out.println(" 16 hexadecamal");
								System.out.println(" enter the key just in hexadecimal otherwise it will droped :");
								System.out.println(
										" Hexadecimal mean the char bettween ( a --> f ) or ( A-->F ) of ( 1--> 9)");
								String hexadecimalKey = input.next();
								// boolean totest=;
								while (key.hexKey(hexadecimalKey)) {
									System.out.println(" in valid input ! please enter HexaDecimal key ");
									hexadecimalKey = input.next();
									key.hexKey(hexadecimalKey);

								}
								// key.impplementPermutedChoice();
								key.setInitialkey(setAgain);

								key.dividekeftAndRight();
								// in there to keep doing of generated 16 key
								key.setInitialkey(setAgain);
								int j = 1;
								for (int i = 0; i < key.getList().size(); i++) {

									System.out.println(
											" the key in round :  " + j + " in binary is :  " + key.getList().get(i));

									System.out.println(
											"----------------------------------------------------------------------");
									j++;
								}

								key.getKeyAsHexa();

							}
								break;

							default: {
								System.out.println(
										" wrong enter plaease enter the  type of key ( numbering System of the key )");
							}

							}

						}

						System.out.println(" case 1 ");

						isTrueenteringKey = false;
					}
						break;

					case 2: {

						System.out.println(
								" know you need to generate the key RANDOM  her is the result of these key in each round : ");

						key.randomKey();
						key.setInitialkey(setAgain);

						key.dividekeftAndRight();
						// in there to keep doing of generated 16 key
						key.setInitialkey(setAgain);
						int j = 1;
						for (int i = 0; i < key.getList().size(); i++) {

							System.out
									.println(" the key in round :  " + j + " in binary is :  " + key.getList().get(i));

							System.out
									.println("----------------------------------------------------------------------");
							j++;
						}

						key.getKeyAsHexa();
						System.out.println(" case 2 ");

						isTrueenteringKey = false;

					}
						break;

					default: {
						System.out.println(" this choice nit valid enter again : ");

					}

					}
				}

			}
				break;

			case 2: {////////////////////////////////////////////////
				System.out.println(" Know this choice will implement the encryption ! : ");
				System.out.println(" please ennter youe choice : \n ");
				readingChoice();
				int plainChoice = input.nextInt();

				boolean isplainChoice = true;

				while (isplainChoice) {

					switch (plainChoice) {

					case 1: {// reading from console

						isplainChoice = false;

						System.out.println(" know choice the System of the plain : \n");
						numberingSystem();
						int numberingSystemChoie = input.nextInt();
						boolean isnumberingSystem = true;

						while (isnumberingSystem) {

							switch (numberingSystemChoie) {

							case 1: {// plain text ASCII
								isnumberingSystem = false;
								System.out.println(" please enter your plain text : ");
								plainText = input.next();
								///////////////////////////////
								System.out.println(" the plain text is : " + plainText);
								///////////////
								encryption.plainTextConvertItToBinary(plainText);
								encryption.setPlainText(setAgain);

//								for(int i=0;i<encryption.getMyList().size();i++) {
//									System.out.println(" in Binary is : "+encryption.getMyList().get(i));
//								}
								/////////
								// this body to encrypt
								encryption.implementInitialPermutation();
								///////
								///
								///
								for (int i = 0; i < encryption.getPlainTextAfterInitialPermutation().size(); i++) {
									System.out.println(" the plain text after IP (Message after IP (64-bit)) : \n "
											+ encryption.getPlainTextAfterInitialPermutation().get(i));
								}
								////////////////////////

//							      for(int i=0;i<key.getList().size();i++) {
//							    	  System.out.println("blabalablaba "+key.getList().get(i));
//							    	  
//							      }

								encryption.dividePlainText(key.getList());
								encryption.setPlainText(setAgain);
								///////////////////
								///
								System.out.println(" the cipher text in Hexa is : " + encryption.getCipherTextAsHexa());
								System.out.println(
										" the cipher text in ASCII code is : " + encryption.getCipherTextAsASCIIcode());

//								 for(int i=0;i<encryption.getPlainTextAfterInitialPermutation().size();i++) {
//							    	  System.out.println(" the plain text after IP (Message after IP (64-bit)) : \n "+encryption.getPlainTextAfterInitialPermutation().get(i));
//							      }

							}
								break;

							case 2: {// HEXA DEC
								isnumberingSystem = false;
								////////////////////
								System.out.println(" please enter your plainText in Hexa Decemail : ");
								plainTextAsHexa = input.next();
								////////////////////////
								System.out.println(" the plain text in hexa decmsil is  : " + plainTextAsHexa);
								//////////////////
								// encryption.plainTextAsHexaToBinary(plainTextAsHexa);
								boolean isplainTextAsHexaToBinary = encryption.plainTextAsHexaToBinary(plainTextAsHexa);

								while (isplainTextAsHexaToBinary) {

									System.out.println(" in valid charactre of plain text enter again : ");
									plainTextAsHexa = input.next();

									isplainTextAsHexaToBinary = encryption.plainTextAsHexaToBinary(plainTextAsHexa);

								}
								///////////// to convert it to encrypet

								System.out.println("GOOD ENTERED ! ");
								encryption.plainTextAsHexaToBinary(plainTextAsHexa);

								for (int i = 0; i < encryption.getMyList().size(); i++) {
									System.out.println(
											" the plain text (hexa to binary ) : \n" + encryption.getMyList().get(i));

								}

								encryption.implementInitialPermutation();

								for (int i = 0; i < encryption.getPlainTextAfterInitialPermutation().size(); i++) {
									System.out.println(" the plain text after IP (Message after IP (64-bit)) : \n "
											+ encryption.getPlainTextAfterInitialPermutation().get(i));
								}

								encryption.dividePlainText(key.getList());
								encryption.setPlainText(setAgain);
								System.out.println(" the cipherText in Hexa is : " + encryption.getCipherTextAsHexa());
								System.out.println(
										" the cipherText in ASCII code : " + encryption.getCipherTextAsASCIIcode());

							}
								break;

							default: {
								System.out
										.println(" this choice not vaild of entering numbering System enter again : ");
								numberingSystemChoie = input.nextInt();
							}

							}

						}

					}
						break;

					case 2: {// reading from file
                           encryption.readFile(file);
						System.out.println(" latter -->");

					}
						break;

					default: {

						System.out.println(" This chice not valid please enter again (consol or file ) enter again \n");
						plainChoice = input.nextInt();

					}

					}
				}

			}
				break;

			case 3: {

				System.out.println(" Know this choice will implement the Dncryption ! : ");
				System.out.println(" please ennter youe choice : \n ");
				readingChoice();
				int cipherChoice = input.nextInt();

				boolean iscipherChoice = true;

				while (iscipherChoice) {

					switch (cipherChoice) {

					case 1: {// reading from console

						iscipherChoice = false;

						System.out.println(" know choice the System of the cipher : \n");
						numberingSystem();
						int numberingSystemChoie = input.nextInt();
						boolean isnumberingSystem = true;

						while (isnumberingSystem) {

							switch (numberingSystemChoie) {

							case 1: {// plain text ASCII
								isnumberingSystem = false;
								System.out.println(" please enter your cipher text : ");
								cipherText = input.next();
								///////////////////////////////
								System.out.println(" the cipher text is : " + cipherText);
								///////////////
								decryption.cipherTextConvertItToBinary(cipherText);// .plainTextConvertItToBinary(cipherText);
								decryption.setciphernText(setAgain);

//								for(int i=0;i<encryption.getMyList().size();i++) {
//									System.out.println(" in Binary is : "+encryption.getMyList().get(i));
//								}
								/////////
								// this body to encrypt
								decryption.implementInitialPermutation();
								///////
								///
								///
								for (int i = 0; i < decryption.getcipherTextAfterInitialPermutation().size(); i++) {
									System.out.println(" the cipher text after IP (Message after IP (64-bit)) : \n "
											+ decryption.getcipherTextAfterInitialPermutation().get(i));
								}
								////////////////////////

//							      for(int i=0;i<key.getList().size();i++) {
//							    	  System.out.println("blabalablaba "+key.getList().get(i));
//							    	  
//							      }

								decryption.dividecipherText(key.getArrayReversToDecryption());
								decryption.setciphernText(setAgain);
								///////////////////
								///
								System.out.println(" the cipher text in Hexa is : " + decryption.getPlainTextAsHexa());
								System.out.println(
										" the cipher text in ASCII code is : " + decryption.getPlainTextAsASCIIcode());

//								 for(int i=0;i<encryption.getPlainTextAfterInitialPermutation().size();i++) {
//							    	  System.out.println(" the plain text after IP (Message after IP (64-bit)) : \n "+encryption.getPlainTextAfterInitialPermutation().get(i));
//							      }

							}
								break;

							case 2: {// HEXA DEC
								isnumberingSystem = false;
								////////////////////
								System.out.println(" please enter your cipher Text in Hexa Decemail : ");
								cipherTextAsHexa = input.next();
								////////////////////////
								System.out.println(" the cipher text in hexa decmsil is  : " + cipherTextAsHexa);
								//////////////////
								// encryption.plainTextAsHexaToBinary(plainTextAsHexa);
								boolean iscipherTextAsHexaToBinary = decryption
										.cipherTextAsHexaToBinary(cipherTextAsHexa);

								while (iscipherTextAsHexaToBinary) {

									System.out.println(" in valid charactre of plain text enter again : ");
									cipherTextAsHexa = input.next();

									iscipherTextAsHexaToBinary = decryption.cipherTextAsHexaToBinary(cipherTextAsHexa);

								}
								///////////// to convert it to encrypet

								System.out.println("GOOD ENTERED ! ");
								decryption.cipherTextAsHexaToBinary(cipherTextAsHexa);

								for (int i = 0; i < decryption.getMyList().size(); i++) {
									System.out.println(
											" the plain text (hexa to binary ) : \n" + decryption.getMyList().get(i));

								}

								decryption.implementInitialPermutation();

								for (int i = 0; i < decryption.getcipherTextAfterInitialPermutation().size(); i++) {
									System.out.println(" the plain text after IP (Message after IP (64-bit)) : \n "
											+ decryption.getcipherTextAfterInitialPermutation().get(i));
								}

								decryption.dividecipherText(key.getArrayReversToDecryption());
								decryption.setciphernText(setAgain);
								System.out.println(" the cipherText in Hexa is : " + decryption.getPlainTextAsHexa());
								System.out.println(
										" the cipherText in ASCII code : " + decryption.getPlainTextAsASCIIcode());

							}
								break;

							default: {
								System.out
										.println(" this choice not vaild of entering numbering System enter again : ");
								numberingSystemChoie = input.nextInt();
							}

							}

						}

					}
						break;

					case 2: {// reading from file

						System.out.println(" latter -->");

					}
						break;

					default: {

						System.out.println(" This chice not valid please enter again (consol or file ) enter again \n");
						cipherChoice = input.nextInt();

					}

					}
				}

			}
				break;

			case 4: {
				System.out.println(" not yet ");
			}
			case 5: {
				System.out.println(" Good bye ");
			}
				break;

			default: {
				System.out.println(" wrong enter please enter again \n");
			}

			}

		} while (choice != 5);

	}

}
