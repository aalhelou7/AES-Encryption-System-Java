# AES Encryption System – Java

A Java-based encryption and decryption system implementing the Advanced Encryption Standard (AES). The project focuses on understanding the internal operations of AES and applying different encryption modes to text and files.

## Features

- **AES-128 and AES-192:** Supports two AES key sizes.
- **Key Expansion:** Generates the round keys required by the AES algorithm.
- **Multiple Encryption Modes:**
  - ECB (Electronic Codebook)
  - CFB (Cipher Feedback)
  - OFB (Output Feedback)
- **Text Encryption and Decryption:** Encrypts and decrypts text input.
- **File Encryption and Decryption:** Supports text and binary file processing.
- **Key Management:** Supports random key generation and key input through the console or a file.
- **IV and Nonce Management:** Handles the initialization values required by the supported modes.
- **Email Integration:** Uses Gmail SMTP to send ciphertext and encrypted files.

## Technologies Used

- Java
- Object-Oriented Programming (OOP)
- Cryptography
- Jakarta Mail API
- Gmail SMTP

## Project Structure

| Class | Description |
|---|---|
| `AES.java` | Core AES encryption and decryption operations |
| `KeyExpansion.java` | Generates AES round keys |
| `ECB.java` | Implements ECB mode |
| `CFB.java` | Implements CFB mode |
| `OFB.java` | Implements OFB mode |
| `Validation.java` | Handles input validation |
| `FileManagement.java` | Manages file reading and writing |
| `InputManager.java` | Handles user input |
| `EmailSender.java` | Handles email integration |
| `MainDriver.java` | Main application entry point |

## Supported AES Configurations

| Feature | Supported |
|---|---|
| AES-128 | Yes |
| AES-192 | Yes |
| AES-256 | No |
| ECB Mode | Yes |
| CFB Mode | Yes |
| OFB Mode | Yes |
| Text Encryption | Yes |
| File Encryption | Yes |

## How to Run

1. Clone the repository:

   ```bash
   git clone https://github.com/aalhelou7/AES-Encryption-System-Java.git
   ```

2. Open the project in your preferred Java IDE.

3. Make sure the required dependencies are configured, especially Jakarta Mail API if you want to use the email functionality.

4. Configure the email settings before using the email feature.

5. Run `MainDriver.java`.

## Security Notes

- Keep email credentials and application passwords private.
- Never upload real passwords, API keys, or other sensitive information to GitHub.
- ECB, CFB, and OFB are confidentiality modes and do not provide authentication or integrity protection.

## Project Purpose

This project was developed to gain practical experience with symmetric-key cryptography, AES internals, encryption modes, key management, and file encryption using Java.

---

**Author:** Abdalrahman Alhelou

**Field:** Cybersecurity

**University:** Birzeit University
