package a;

import java.util.*;
import jakarta.mail.*;
import jakarta.mail.internet.*;

public class EmailSender {
	private static final String EMAIL = "";
	private static final String APP_PASSWORD = "";

	// Sends ciphertext as an email body to the given receiver via Gmail SMTP
	public static void sendEmail(String receiver, String cipherText) {
		try {
			Properties props = new Properties();
			props.put("mail.smtp.auth", "true");
			props.put("mail.smtp.starttls.enable", "true");
			props.put("mail.smtp.host", "smtp.gmail.com");
			props.put("mail.smtp.port", "587");
			Session session = Session.getInstance(props, new Authenticator() {
				@Override
				protected PasswordAuthentication getPasswordAuthentication() {

					return new PasswordAuthentication(EMAIL, APP_PASSWORD);
				}
			});
			Message message = new MimeMessage(session);

			message.setFrom(new InternetAddress(EMAIL));
			message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(receiver));
			message.setSubject("AES Cipher Text");
			message.setText(cipherText);
			Transport.send(message);
			System.out.println("Email Sent Successfully!");
		} catch (Exception e) {
			System.out.println("error" + e.getMessage());
		}
	}

	// Sends an encrypted file as an email attachment to the given receiver
	public static void sendFile(String receiver, String filePath) {

		try {

			Properties props = new Properties();

			props.put("mail.smtp.auth", "true");
			props.put("mail.smtp.starttls.enable", "true");
			props.put("mail.smtp.host", "smtp.gmail.com");
			props.put("mail.smtp.port", "587");

			Session session = Session.getInstance(props, new Authenticator() {

				protected PasswordAuthentication getPasswordAuthentication() {

					return new PasswordAuthentication(EMAIL, APP_PASSWORD);
				}
			});

			MimeMessage message = new MimeMessage(session);

			message.setFrom(new InternetAddress(EMAIL));
			message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(receiver));
			message.setSubject("Encrypted AES File");

			MimeBodyPart textPart = new MimeBodyPart();
			textPart.setText("Encrypted file attached.");

			MimeBodyPart filePart = new MimeBodyPart();
			filePart.attachFile(filePath);
			Multipart multipart = new MimeMultipart();

			multipart.addBodyPart(textPart);
			multipart.addBodyPart(filePart);

			message.setContent(multipart);

			Transport.send(message);

			System.out.println("Encrypted file sent successfully.");

		} catch (Exception e) {

			System.out.println("Error: " + e.getMessage());
		}
	}

	public static void sendSecurityData(Scanner sc) {

		System.out.print("Receiver: ");

		String receiver = sc.nextLine();

		System.out.print("Data: ");

		String data = sc.nextLine();

		EmailSender.sendEmail(receiver, data);

	}

}
