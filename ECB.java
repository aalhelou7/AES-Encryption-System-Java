package a;

/*
ECB Mode

Each block is encrypted independently.

No IV is required.
*/
import java.io.ByteArrayOutputStream;

public class ECB {
	public static byte[] encrypt(byte[] data, byte[][][] roundKeys, int rounds) {

		ByteArrayOutputStream out = new ByteArrayOutputStream();

		for (int i = 0; i < data.length; i += 16) {

			byte[] block = new byte[16];

			for (int j = 0; j < 16; j++) {

				if (i + j < data.length) {

					block[j] = data[i + j];

				}

				else {

					block[j] = 0;

				}

			}

			byte[][] state = Validation.bytesToState(block);

			state = AES.encrypt(state, roundKeys, rounds);

			out.writeBytes(Validation.stateToBytes(state));

		}

		return out.toByteArray();

	}

	public static byte[] decrypt(byte[] data, byte[][][] roundKeys, int rounds) {

		ByteArrayOutputStream out = new ByteArrayOutputStream();

		for (int i = 0; i < data.length; i += 16) {

			byte[] block = new byte[16];

			for (int j = 0; j < 16; j++) {

				if (i + j < data.length) {

					block[j] = data[i + j];

				}

				else {

					block[j] = 0;

				}

			}

			byte[][] state = Validation.bytesToState(block);

			state = AES.decrypt(state, roundKeys, rounds);

			out.writeBytes(Validation.stateToBytes(state));

		}

		return out.toByteArray();

	}

}
