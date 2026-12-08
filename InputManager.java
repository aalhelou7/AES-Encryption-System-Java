package a;

import java.util.Random;
import java.util.Scanner;

public class InputManager {

	// Read plaintext data from keyboard
	public static String readDataFromConsole(Scanner sc) {

		System.out.print("Enter Data: ");
		return sc.nextLine();
	}

	// Reads data from a text file
	public static String readDataFromFile(String fileName) {

		return FileManagement.readText(fileName);
	}

	// Reads a AES key string from console input
	public static String readKeyFromConsole(Scanner sc) {

		System.out.print("Enter AES Key: ");
		return sc.nextLine();
	}

	// Reads a AES key from a text file
	public static String readKeyFromFile(String fileName) {

		return FileManagement.readText(fileName).trim();
	}

	// Let user choose the source of plaintext data
	public static int chooseDataSource(Scanner sc) {

		System.out.println("1. Read From Console");
		System.out.println("2. Read From File");
		System.out.print("Choose: ");

		return Integer.parseInt(sc.nextLine());
	}

	// Let user choose the source of the AES key
	public static int chooseKeySource(Scanner sc) {

		System.out.println("1. Read Key From Console");
		System.out.println("2. Read Key From File");
		System.out.print("Choose: ");

		return Integer.parseInt(sc.nextLine());
	}

	// Get plaintext either from console or file
	public static String getData(Scanner sc) {

		int source = chooseDataSource(sc);

		if (source == 1) {

			return readDataFromConsole(sc);

		} else {

			System.out.print("File Name: ");
			String fileName = sc.nextLine();

			return readDataFromFile(fileName);
		}
	}

	// Get key either from console or file
	public static String getKey(Scanner sc) {

		int source = chooseKeySource(sc);

		if (source == 1) {

			return readKeyFromConsole(sc);

		} else {

			System.out.print("Key File Name: ");
			String fileName = sc.nextLine();

			return readKeyFromFile(fileName);
		}
	}

	// Convert normal text into hexadecimal representation
	public static String convertTextToHex(String text) {

		StringBuilder hex = new StringBuilder();

		for (char c : text.toCharArray()) {

			hex.append(String.format("%02X", (int) c));
		}

		return hex.toString();
	}

	// Let user specify whether the key is plaintext or hexadecimal
	public static int chooseKeyType(Scanner sc) {

		System.out.println("1. Plain Text Key");
		System.out.println("2. Hex Key");
		System.out.print("Choose Key Type: ");

		return Integer.parseInt(sc.nextLine());

	}

	// Read key and return it in hexadecimal format
	public static String getKeyHex(Scanner sc) {

		int source = chooseKeySource(sc);

		int type = chooseKeyType(sc);

		String key;

		if (source == 1) {

			key = readKeyFromConsole(sc);

		} else {

			System.out.print("Key File Name: ");
			String fileName = sc.nextLine();

			key = readKeyFromFile(fileName);
		}

		if (type == 1) {

			return convertTextToHex(key);

		} else {

			return key;
		}
	}

	public static byte[] getKey(Scanner sc, int aesType) {

		System.out.println("1 Random Key");

		System.out.println("2 Console Key");

		System.out.println("3 File Key");

		int source = Integer.parseInt(sc.nextLine());

		String key = "";

		if (source == 1) {

			key = generateRandomKey(aesType);

			System.out.println("Generated Key:");

			System.out.println(key);

			return Validation.hexToBytes(key);

		}

		System.out.println("1 Plain Text");

		System.out.println("2 Hex");

		int type = Integer.parseInt(sc.nextLine());

		if (source == 2) {

			System.out.print("Enter Key: ");

			key = sc.nextLine();

		}

		else {

			System.out.print("File Name: ");

			String file = sc.nextLine();

			key = FileManagement.readText(file).trim();

		}

		if (type == 1) {

			byte[] bytes = key.getBytes();

			if (bytes.length != aesType / 8) {

				System.out.println("Invalid Key");

				return null;

			}

			return bytes;

		}

		else {

			int hexLength = aesType / 4;

			if (key.length() != hexLength) {

				System.out.println("Invalid Hex Key");

				return null;

			}
			if (!Validation.isHex(key)) {

				System.out.println("Invalid Hex Input");

				return null;
			}

			return Validation.hexToBytes(key);

		}

	}

	public static byte[] read16Bytes(Scanner sc, String name) {

		while (true) {

			System.out.print("Enter " + name + ": ");

			String text = sc.nextLine();

			byte[] source = text.getBytes();

			if (source.length > 16) {

				System.out.println(name + " must be 16 bytes or less.");

				continue;

			}

			byte[] result = new byte[16];

			for (int i = 0; i < source.length; i++) {

				result[i] = source[i];

			}

			return result;

		}

	}

	public static byte[] getIV(Scanner sc) {

		byte[] iv = new byte[16];

		System.out.println("1 Manual IV");

		System.out.println("2 IV From File");

		System.out.println("3 Random IV");

		int choice = Integer.parseInt(sc.nextLine());

		if (choice == 1) {

			iv = read16Bytes(sc, "IV");

		}

		else if (choice == 2) {

			System.out.print("IV File: ");

			String file = sc.nextLine();

			String text = FileManagement.readText(file).trim();

			byte[] source = text.getBytes();

			for (int i = 0; i < 16; i++) {

				if (i < source.length) {

					iv[i] = source[i];

				}

				else {

					iv[i] = 0;

				}

			}

		}

		else {

			Random random = new Random();

			random.nextBytes(iv);

		}

		System.out.println("IV Used:");

		System.out.println(Validation.bytesToHex(iv));

		return iv;

	}

	public static byte[] generateNonce() {

		byte[] nonce = new byte[16];

		Random random = new Random();

		random.nextBytes(nonce);

		System.out.println("Generated Nonce:");

		System.out.println(Validation.bytesToHex(nonce));

		return nonce;

	}

	public static byte[] removePadding(byte[] data) {

		int end = data.length;

		while (end > 0 && data[end - 1] == 0) {

			end--;

		}

		byte[] result = new byte[end];

		for (int i = 0; i < end; i++) {

			result[i] = data[i];

		}

		return result;

	}

	public static String generateRandomKey(int aesType) {

		Random sr = new Random();

		byte[] key = new byte[aesType / 8];

		sr.nextBytes(key);

		return Validation.bytesToHex(key);

	}
}