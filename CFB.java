package a;

/*
CFB Mode

Operates as a stream cipher.

Requires a 16-byte IV.

Previous ciphertext is used as feedback.
*/
import java.io.ByteArrayOutputStream;

public class CFB {
	public static byte[] encrypt(byte[] data, byte[] iv, byte[][][] roundKeys, int rounds) {

		ByteArrayOutputStream out = new ByteArrayOutputStream();

		byte[] feedback = iv.clone();

		for (int i = 0; i < data.length; i += 16) {

			byte[][] state = Validation.bytesToState(feedback);

			state = AES.encrypt(state, roundKeys, rounds);

			byte[] aesBlock = Validation.stateToBytes(state);

			byte[] cipher = new byte[16];

			for (int j = 0; j < 16 && i + j < data.length; j++) {

				cipher[j] = (byte) (data[i + j] ^ aesBlock[j]);

			}

			feedback = cipher.clone();

			out.writeBytes(cipher);

		}

		return out.toByteArray();

	}

	public static byte[] decrypt(byte[] data, byte[] iv, byte[][][] roundKeys, int rounds) {

		ByteArrayOutputStream out = new ByteArrayOutputStream();

		byte[] feedback = iv.clone();

		for (int i = 0; i < data.length; i += 16) {

			byte[][] state = Validation.bytesToState(feedback);

			state = AES.encrypt(state, roundKeys, rounds);

			byte[] aesBlock = Validation.stateToBytes(state);

			byte[] plain = new byte[16];

			byte[] currentCipher = new byte[16];

			for (int j = 0; j < 16 && i + j < data.length; j++) {

				currentCipher[j] = data[i + j];

				plain[j] = (byte) (data[i + j] ^ aesBlock[j]);

			}

			feedback = currentCipher.clone();

			out.writeBytes(plain);

		}

		return out.toByteArray();

	}

}
