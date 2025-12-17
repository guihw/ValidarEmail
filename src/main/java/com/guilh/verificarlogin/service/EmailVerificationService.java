package com.guilh.verificarlogin.service;

import com.guilh.verificarlogin.model.TokenModel;
import io.mailtrap.client.MailtrapClient;
import io.mailtrap.config.MailtrapConfig;
import io.mailtrap.factory.MailtrapClientFactory;
import io.mailtrap.model.request.emails.Address;
import io.mailtrap.model.request.emails.MailtrapMail;
import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmailVerificationService {
    private final JavaMailSender mailSender;

    public EmailVerificationService(JavaMailSender mailSender){
        this.mailSender = mailSender;
    }

    @Value("${API_TOKEN}")
    private String TOKEN;
    private static final String SENDER_EMAIL = "sandbox.api.mailtrap.io";

    public void sendEmail(String sendToEmail, TokenModel token){
        String verificationURL = "http://localhost:8080/api/auth/verify?token="+token.getHashedToken();
        String content = """
                Hi, there!
                Verify your email in the link %s
                """.formatted(verificationURL);

        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom("guilhermess2005g@gmail.com");
        message.setTo(sendToEmail);
        message.setSubject("Account Verification");
        message.setText(content);
        mailSender.send(message);



        /*final MailtrapConfig config = new MailtrapConfig.Builder()
                .token(TOKEN)
                .build();

        final MailtrapClient client = MailtrapClientFactory.createMailtrapClient(config);

        final MailtrapMail mail = MailtrapMail.builder()
                .from(new Address(SENDER_EMAIL))
                .to(List.of(new Address(sendToEmail)))
                .subject("Account Verification")
                .text(content)
                .build();

        // Send an email using Mailtrap Sending API
        try {
            System.out.println(client.send(mail));
        } catch (Exception e) {
            System.out.println("Caught exception : " + e);
        }*/
    }
}
