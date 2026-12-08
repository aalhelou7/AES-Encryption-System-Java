package a;

/*
OFB Mode

Generates a keystream using AES encryption.

Requires a nonce.

Encryption and decryption use the same process.
*/
import java.io.ByteArrayOutputStream;

public class OFB {
	public static byte[] encrypt(byte[] data, byte[] iv, byte[][][] roundKeys, int rounds) {

		ByteArrayOutputStream out = new ByteArrayOutputStream();

		byte[] feedback = iv.clone();

		for (int i = 0; i < data.length; i += 16) {

			byte[][] state = Validation.bytesToState(feedback);

			state = AES.encrypt(state, roundKeys, rounds);

			feedback = Validation.stateToBytes(state);

			byte[] cipher = new byte[16];

			for (int j = 0; j < 16 && i + j < data.length; j++) {

				cipher[j] = (byte) (data[i + j] ^ feedback[j]);

			}

			out.writeBytes(cipher);

		}

		return out.toByteArray();

	}

	public static byte[] decrypt(byte[] data, byte[] nonce, byte[][][] roundKeys, int rounds) {

		ByteArrayOutputStream out = new ByteArrayOutputStream();

		byte[] feedback = nonce.clone();

		for (int i = 0; i < data.length; i += 16) {

			byte[][] state = Validation.bytesToState(feedback);

			state = AES.encrypt(state, roundKeys, rounds);

			feedback = Validation.stateToBytes(state);

			byte[] plain = new byte[16];

			for (int j = 0; j < 16 && i + j < data.length; j++) {

				plain[j] = (byte) (data[i + j] ^ feedback[j]);

			}

			out.writeBytes(plain);

		}

		return out.toByteArray();

	}

}
