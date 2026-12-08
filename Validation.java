package a;

public class Validation {
	// checks if input contains hexadecimel characters
	public static boolean isHex(String input) {
		return input.matches("[0-9A-Fa-f]+");
	}

	// convert hexadecimal String into binary String
	public static String hexToBinary(String hex) {
		StringBuilder binary = new StringBuilder();
		for (int i = 0; i < hex.length(); i++) {
			char c = hex.charAt(i);
			// convert character into number
			int value = Integer.parseInt(String.valueOf(c), 16);
			// convert number into binary
			String b = Integer.toBinaryString(value);
			// if b less than 4 bits we should add 0(padding)
			while (b.length() < 4) {
				b = "0" + b;
			}
			binary.append(b);
		}
		return binary.toString();
	}

	// print bits
	public static void printBits(int[] bits) {
		for (int i = 0; i < bits.length; i++) {
			System.out.print(bits[i]);
		}
		System.out.println();
	}

	// convert decimal to binary bits
	public static int[] decimalToBits(int value, int size) {
		int[] bits = new int[size];
		for (int i = size - 1; i >= 0; i--) {
			bits[i] = value % 2;
			value = value / 2;
		}
		return bits;
	}

	// convert binary bits to hexadecimal
	public static String bitsToHex(int[] bits) {
		StringBuilder hex = new StringBuilder();
		for (int i = 0; i < bits.length; i += 4) {
			int value = bits[i] * 8 + bits[i + 1] * 4 + bits[i + 2] * 2 + bits[i + 3];
			hex.append(Integer.toHexString(value).toUpperCase());
		}
		return hex.toString();
	}

	// convert hexadecimal to bits
	public static int[] hexToBits(String hex) {
		int[] bits = new int[hex.length() * 4];
		int index = 0;
		for (int i = 0; i < hex.length(); i++) {
			int value = Character.digit(hex.charAt(i), 16);
			int[] fourBits = decimalToBits(value, 4);
			for (int j = 0; j < 4; j++) {
				bits[index++] = fourBits[j];
			}
		}
		return bits;
	}

	public static byte[][] bytesToState(byte[] block) {

		byte[][] state = new byte[4][4];

		int index = 0;

		for (int c = 0; c < 4; c++) {

			for (int r = 0; r < 4; r++) {

				state[r][c] = block[index++];

			}

		}

		return state;

	}

	public static byte[] stateToBytes(byte[][] state) {

		byte[] block = new byte[16];

		int index = 0;

		for (int c = 0; c < 4; c++) {

			for (int r = 0; r < 4; r++) {

				block[index++] = state[r][c];

			}

		}

		return block;

	}

	public static String stateToHex(byte[][] state) {

		StringBuilder sb = new StringBuilder();

		for (int c = 0; c < 4; c++) {

			for (int r = 0; r < 4; r++) {

				sb.append(String.format("%02X", state[r][c] & 0xFF));

			}

		}

		return sb.toString();
	}

	public static byte[][] hexToState(String hex) {

		byte[][] state = new byte[4][4];

		int index = 0;

		for (int c = 0; c < 4; c++) {

			for (int r = 0; r < 4; r++) {

				String part = hex.substring(index, index + 2);

				state[r][c] = (byte) Integer.parseInt(part, 16);

				index += 2;

			}

		}

		return state;

	}

	public static byte[] textKeyToBytes(String key, int aesType) {

		int size;

		if (aesType == 128) {

			size = 16;

		}

		else {

			size = 24;

		}

		byte[] result = new byte[size];

		byte[] source = key.getBytes();

		for (int i = 0; i < size; i++) {

			if (i < source.length) {

				result[i] = source[i];

			}

			else {

				result[i] = 0;

			}

		}

		return result;

	}

	public static String bytesToHex(byte[] data) {

		StringBuilder sb = new StringBuilder();

		for (byte b : data) {

			sb.append(String.format("%02X", b & 0xFF));

		}

		return sb.toString();

	}

	public static byte[] hexToBytes(String hex) {

		byte[] data = new byte[hex.length() / 2];

		int index = 0;

		for (int i = 0; i < hex.length(); i += 2) {

			data[index++] =

					(byte) Integer.parseInt(

							hex.substring(i, i + 2)

							, 16);

		}

		return data;

	}

}