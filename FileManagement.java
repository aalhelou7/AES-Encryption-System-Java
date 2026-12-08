package a;

import java.io.*;
import java.util.*;

public class FileManagement implements Serializable {
	// Reads a text file and returns its content as a String
	public static String readText(String fileName) {
		StringBuilder data = new StringBuilder();
		try {
			File file = new File(fileName);
			if (!file.exists()) {

				System.out.println("File Not Found");

				return "";
			}
			Scanner sc = new Scanner(file);
			while (sc.hasNextLine()) {
				data.append(sc.nextLine()).append("\n");
			}
		} catch (Exception e) {
			System.out.println(" error " + e.getMessage());
		}
		return data.toString();
	}

	// Writes a String to a text file
	public static void writeText(String fileName, String text) {
		File file = new File(fileName);
		try {
			FileWriter p = new FileWriter(file);
			p.write(text);
			p.close();
			System.out.println("Text saved");

		} catch (Exception e) {
			System.out.println("error" + e.getMessage());
		}
	}

	// Reads all bytes from a binary file
	public static byte[] readBinaryFiles(String fileName) {
		try {
			File file = new File(fileName);
			if (!file.exists()) {

				System.out.println("File Not Found");

				return null;
			}
			FileInputStream fis = new FileInputStream(file);
			byte[] data = fis.readAllBytes();
			fis.close();
			return data;
		} catch (Exception e) {
			System.out.println("error" + e.getMessage());
			return null;
		}
	}

	// Writes a byte array to a binary file
	public static void writeBinaryFile(String fileName, byte[] data) {
		try {
			FileOutputStream fos = new FileOutputStream(fileName);
			fos.write(data);
			fos.close();
		} catch (Exception e) {
			System.out.println("error" + e.getMessage());
		}
	}

}
