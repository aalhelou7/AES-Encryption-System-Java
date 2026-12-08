package a;

public class KeyExpansion {
	public static final int[] RCON = {

			0x01, 0x02, 0x04, 0x08, 0x10, 0x20, 0x40, 0x80, 0x1B, 0x36, 0x6C, 0xD8

	};
	// Rotate word one byte to the left

	public static byte[] rotWord(byte[] word) {

		byte temp = word[0];

		word[0] = word[1];

		word[1] = word[2];

		word[2] = word[3];

		word[3] = temp;

		return word;

	}
	// Apply S-Box substitution on a word

	public static byte[] subWord(byte[] word) {

		for (int i = 0; i < 4; i++) {

			int value = word[i] & 0xff;

			int row = value >> 4;

			int col = value & 0x0f;

			word[i] = (byte) AES.SBOX[row][col];

		}

		return word;

	}

	public static byte[] xorWords(byte[] w1, byte[] w2) {

		byte[] result = new byte[4];

		for (int i = 0; i < 4; i++) {

			result[i] = (byte) (w1[i] ^ w2[i]);

		}

		return result;

	}

	public static byte[] g(byte[] word, int round) {

		word = rotWord(word);

		word = subWord(word);

		word[0] = (byte) (word[0] ^ RCON[round]);

		return word;

	}
	// Generate expanded words from original AES key

	public static byte[][] generateWords(byte[] key, int aesType) {

		int Nk;
		int totalWords;

		if (aesType == 128) {

			Nk = 4;

			totalWords = 44;

		}

		else if (aesType == 192) {

			Nk = 6;

			totalWords = 52;

		}

		else {

			throw new IllegalArgumentException("Only AES-128 or AES-192");

		}

		byte[][] words = new byte[totalWords][4];

// Load original key

		for (int i = 0; i < Nk; i++) {

			for (int j = 0; j < 4; j++) {

				words[i][j] = key[i * 4 + j];

			}

		}

// Generate remaining words

		for (int i = Nk; i < totalWords; i++) {

			byte[] temp = words[i - 1].clone();

			if (i % Nk == 0) {

				temp = g(temp, (i / Nk) - 1);

			}

			words[i] = xorWords(words[i - Nk], temp);

		}

		return words;

	}
	// Convert expanded words into round keys

	public static byte[][][] convertToRoundKeys(byte[][] words, int aesType) {

		int rounds;

		if (aesType == 128) {

			rounds = 10;

		}

		else if (aesType == 192) {

			rounds = 12;

		}

		else {

			throw new IllegalArgumentException();

		}

		byte[][][] roundKeys = new byte[rounds + 1][4][4];

		int index = 0;

		for (int r = 0; r <= rounds; r++) {

			for (int c = 0; c < 4; c++) {

				for (int row = 0; row < 4; row++) {

					roundKeys[r][row][c] = words[index][row];

				}

				index++;

			}

		}

		return roundKeys;
	}

}
