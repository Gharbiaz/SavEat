package tn.sesame.saveat.services;

import org.springframework.stereotype.Service;

@Service
public class EmailServiceImpl implements EmailService {
    
    @Override
    public void sendPasswordResetEmail(String email, String token) {
        // Placeholder implementation for email sending
        // In production, integrate with a mail service (e.g., JavaMailSender, SendGrid, Mailgun)
        System.out.println("Sending reset password email to: " + email + " with token: " + token);
    }
    
    public void sendVerificationEmail(String email, String verificationCode) {
        // Placeholder implementation for email sending
        System.out.println("Sending verification email to: " + email + " with code: " + verificationCode);
    }
    
    public void sendWelcomeEmail(String email, String firstName) {
        // Placeholder implementation for welcome email
        System.out.println("Sending welcome email to: " + email + " for user: " + firstName);
    }
}
