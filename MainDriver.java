package a;

import java.util.Scanner;

public class MainDriver {

	static int currentAES = 128;

	static String currentMode = "ECB";

	static byte[] currentKey = null;

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		int choice;

		do {

			printMain();

			choice = Integer.parseInt(sc.nextLine());

			switch (choice) {

			case 1:

				aesSettings(sc);

				break;

			case 2:

				keyManagement(sc);

				break;

			case 3:

				showKeyExpansion();

				break;

			case 4:

				encryptionMenu(sc);

				break;

			case 5:

				decryptionMenu(sc);

				break;

			case 6:

				communicationMenu(sc);

				break;

			case 7:

				System.out.println("Program Closed");

				break;

			default:

				System.out.println("Invalid Choice");

			}

		} while (choice != 7);

		sc.close();

	}

	public static void printMain() {

		System.out.println();

		System.out.println("=========== AES PROJECT ===========");

		System.out.println("Current AES : AES-" + currentAES);

		System.out.println("Current Mode : " + currentMode);

		System.out.println("Current Key : " + (currentKey == null ? "Not Selected" : "Selected"));

		System.out.println();

		System.out.println("1. AES Settings");

		System.out.println("2. Key Management");

		System.out.println("3. Key Expansion");

		System.out.println("4. Encryption Operations");

		System.out.println("5. Decryption Operations");

		System.out.println("6. Communication Operations");

		System.out.println("7. Exit");

		System.out.print("Choose : ");

	}

	public static void aesSettings(Scanner sc) {

		int choice;

		do {

			System.out.println();

			System.out.println("===== AES SETTINGS =====");

			System.out.println("1. Select AES Size");

			System.out.println("2. Select Cipher Mode");

			System.out.println("3. Back");

			System.out.print("Choose : ");

			choice = Integer.parseInt(sc.nextLine());

			switch (choice) {

			case 1:

				currentAES = AES.chooseAES(sc);

				break;

			case 2:

				currentMode = chooseMode(sc);

				break;

			}

		} while (choice != 3);

	}

	public static void keyManagement(Scanner sc) {

		int choice;

		do {

			System.out.println();

			System.out.println("===== KEY MANAGEMENT =====");

			System.out.println("1. Select Key");

			System.out.println("2. Show Current Key");

			System.out.println("3. Back");

			System.out.print("Choose : ");

			choice = Integer.parseInt(sc.nextLine());

			switch (choice) {

			case 1:

				currentKey = InputManager.getKey(sc, currentAES);

				break;

			case 2:

				if (currentKey == null) {

					System.out.println("No Key Selected");

				}

				else {

					System.out.println(Validation.bytesToHex(currentKey));

				}

				break;

			}

		} while (choice != 3);

	}

	public static void showKeyExpansion() {

		if (currentKey == null) {

			System.out.println("Select Key First");

			return;

		}

		byte[][] words = KeyExpansion.generateWords(currentKey, currentAES);

		for (int i = 0; i < words.length; i++) {

			System.out.print("W" + i + " : ");

			for (int j = 0; j < 4; j++) {

				System.out.printf("%02X ", words[i][j]);

			}

			System.out.println();

		}

	}

	public static void encryptionMenu(Scanner sc) {

		int choice;

		do {

			System.out.println();

			System.out.println("===== ENCRYPTION =====");

			System.out.println("1. Encrypt Text");

			System.out.println("2. Encrypt File");

			System.out.println("3. Back");

			System.out.print("Choose : ");

			choice = Integer.parseInt(sc.nextLine());

			switch (choice) {

			case 1:

				encryptText(sc, currentAES, currentMode, currentKey);

				break;

			case 2:

				encryptFile(sc, currentAES, currentMode, currentKey);

				break;

			}

		} while (choice != 3);

	}

	public static void decryptionMenu(Scanner sc) {

		int choice;

		do {

			System.out.println();

			System.out.println("===== DECRYPTION =====");

			System.out.println("1. Decrypt Text");

			System.out.println("2. Decrypt File");

			System.out.println("3. Back");

			System.out.print("Choose : ");

			choice = Integer.parseInt(sc.nextLine());

			switch (choice) {

			case 1:

				decryptText(sc, currentAES, currentMode, currentKey);

				break;

			case 2:

				decryptFile(sc, currentAES, currentMode, currentKey);

				break;

			}

		} while (choice != 3);

	}

	public static void communicationMenu(Scanner sc) {

		int choice;

		do {

			System.out.println();

			System.out.println("===== COMMUNICATION =====");

			System.out.println("1. Send Ciphertext Via Email");

			System.out.println("2. Send AES Key/IV/Nonce Via Email");

			System.out.println("3. Send Encrypted File ");
			System.out.println("4. Back ");

			System.out.print("Choose : ");

			choice = Integer.parseInt(sc.nextLine());

			switch (choice) {

			case 1:

				sendCipherEmail(sc);

				break;

			case 2:

				sendSecurityEmail(sc);

				break;
			case 3:

				sendEncryptedFile(sc);

				break;

			}

		} while (choice != 3);

	}

	public static String chooseMode(Scanner sc) {

		System.out.println();

		System.out.println("1. ECB");

		System.out.println("2. CFB");

		System.out.println("3. OFB");

		System.out.print("Choose : ");

		int choice = Integer.parseInt(sc.nextLine());

		if (choice == 1)
			return "ECB";

		if (choice == 2)
			return "CFB";

		return "OFB";
	}

	public static void showKeyExpansion(byte[] key, int aesType) {

		if (key == null) {

			System.out.println("Select key first");

			return;

		}

		byte[][] words = KeyExpansion.generateWords(key, aesType);

		for (int i = 0; i < words.length; i++) {

			System.out.print("W" + i + " : ");

			for (int j = 0; j < 4; j++) {

				System.out.printf("%02X ", words[i][j]);

			}

			System.out.println();

		}

	}

	public static void encryptText(Scanner sc, int aesType, String mode, byte[] key) {

		if (key == null) {

			System.out.println("Select key first");

			return;

		}

		int rounds = aesType == 128 ? 10 : 12;

		byte[][] words =

				KeyExpansion.generateWords(key, aesType);

		byte[][][] roundKeys =

				KeyExpansion.convertToRoundKeys(words, aesType);

		System.out.println("1 Console Input");

		System.out.println("2 File Input");

		int input = Integer.parseInt(sc.nextLine());

		byte[] data;

		if (input == 1) {

			System.out.println("1 Plaintext");

			System.out.println("2 Hex");

			int type = Integer.parseInt(sc.nextLine());

			if (type == 1) {

				data = sc.nextLine().getBytes();

			}

			else {

				data = Validation.hexToBytes(sc.nextLine());

			}

		}

		else {

			System.out.print("File Name: ");

			data = FileManagement.readBinaryFiles(sc.nextLine());

		}

		byte[] result;

		if (mode.equals("ECB")) {

			result = ECB.encrypt(data, roundKeys, rounds);

		}

		else if (mode.equals("CFB")) {

			byte[] iv = InputManager.getIV(sc);

			result = CFB.encrypt(data, iv, roundKeys, rounds);

		}

		else {

			byte[] nonce = InputManager.generateNonce();

			result = OFB.encrypt(data, nonce, roundKeys, rounds);

		}

		System.out.println("1 Console");

		System.out.println("2 Save File");

		int output = Integer.parseInt(sc.nextLine());

		String text = Validation.bytesToHex(result);

		if (output == 1) {

			System.out.println(text);

		}

		else {

			System.out.print("File Name: ");

			FileManagement.writeText(sc.nextLine(), text);

		}

	}

	public static void decryptText(Scanner sc, int aesType, String mode, byte[] key) {

		if (key == null) {

			System.out.println("Select key first");

			return;

		}

		int rounds = aesType == 128 ? 10 : 12;

		byte[][] words = KeyExpansion.generateWords(key, aesType);

		byte[][][] roundKeys = KeyExpansion.convertToRoundKeys(words, aesType);

		System.out.println("1 Console");

		System.out.println("2 File");

		System.out.print("Choose Input: ");

		int input = Integer.parseInt(sc.nextLine());

		byte[] data;

		if (input == 1) {

			System.out.print("Ciphertext (Hex): ");

			data = Validation.hexToBytes(sc.nextLine());

		}

		else {

			System.out.print("File Name: ");

			String file = sc.nextLine();

			String cipher = FileManagement.readText(file).trim();

			data = Validation.hexToBytes(cipher);

		}

		byte[] result;

		if (mode.equals("ECB")) {

			result = ECB.decrypt(data, roundKeys, rounds);

		}

		else if (mode.equals("CFB")) {

			byte[] iv = InputManager.read16Bytes(sc, "IV");

			result = CFB.decrypt(data, iv, roundKeys, rounds);

		}

		else {

			byte[] nonce = InputManager.read16Bytes(sc, "Nonce");

			result = OFB.decrypt(data, nonce, roundKeys, rounds);

		}

		result = InputManager.removePadding(result);

		String text = new String(result);

		System.out.println();

		System.out.println("1 Console");

		System.out.println("2 Save File");

		System.out.print("Choose Output: ");

		int output = Integer.parseInt(sc.nextLine());

		if (output == 1) {

			System.out.println();

			System.out.println("Recovered Plaintext:");

			System.out.println(text);

		}

		else {

			System.out.print("File Name: ");

			String fileName = sc.nextLine();

			FileManagement.writeText(fileName, text);

			System.out.println("Saved Successfully");

		}

	}

	public static void sendEncryptedFile(Scanner sc) {

		System.out.print("Receiver: ");

		String receiver = sc.nextLine();

		System.out.print("Encrypted File: ");

		String file = sc.nextLine();

		EmailSender.sendFile(receiver, file);

	}

	public static void encryptFile(Scanner sc, int aesType, String mode, byte[] key) {

		if (key == null) {

			System.out.println("Select key first");

			return;

		}

		int rounds = aesType == 128 ? 10 : 12;

		byte[][] words = KeyExpansion.generateWords(key, aesType);

		byte[][][] roundKeys = KeyExpansion.convertToRoundKeys(words, aesType);

		System.out.print("Input File: ");

		String input = sc.nextLine();

		String output = input + ".aes";

		byte[] data = FileManagement.readBinaryFiles(input);

		byte[] result;

		if (mode.equals("ECB")) {

			result = ECB.encrypt(data, roundKeys, rounds);

		}

		else if (mode.equals("CFB")) {

			byte[] iv = InputManager.getIV(sc);

			result = CFB.encrypt(data, iv, roundKeys, rounds);

		}

		else {

			byte[] nonce = InputManager.generateNonce();

			result = OFB.encrypt(data, nonce, roundKeys, rounds);

		}

		FileManagement.writeBinaryFile(output, result);

		System.out.println("Saved: " + output);

	}

	public static void decryptFile(Scanner sc, int aesType, String mode, byte[] key) {

		if (key == null) {

			System.out.println("Select key first");

			return;

		}

		int rounds = aesType == 128 ? 10 : 12;

		byte[][] words =

				KeyExpansion.generateWords(key, aesType);

		byte[][][] roundKeys =

				KeyExpansion.convertToRoundKeys(words, aesType);

		System.out.print("Encrypted File: ");

		String input = sc.nextLine();

		System.out.print("Output File: ");

		String output = sc.nextLine();

		byte[] data = FileManagement.readBinaryFiles(input);

		byte[] result;

		if (mode.equals("ECB")) {

			result = ECB.decrypt(data, roundKeys, rounds);

		}

		else if (mode.equals("CFB")) {

			byte[] iv = InputManager.read16Bytes(sc, "IV");

			result = CFB.decrypt(data, iv, roundKeys, rounds);

		}

		else {

			byte[] nonce = InputManager.read16Bytes(sc, "Nonce");

			result = OFB.decrypt(data, nonce, roundKeys, rounds);

		}

		FileManagement.writeBinaryFile(output, result);

		System.out.println("Done");

		System.out.println("Done");

	}

	public static void sendCipherEmail(Scanner sc) {

		System.out.print("Receiver: ");

		String receiver = sc.nextLine();

		System.out.print("Ciphertext: ");

		String text = sc.nextLine();

		EmailSender.sendEmail(receiver, text);

	}

	public static void sendSecurityEmail(Scanner sc) {

		System.out.print("Receiver: ");

		String receiver = sc.nextLine();

		System.out.print("AES Key / IV / Nonce : ");

		String text = sc.nextLine();

		EmailSender.sendEmail(receiver, text);

	}

}