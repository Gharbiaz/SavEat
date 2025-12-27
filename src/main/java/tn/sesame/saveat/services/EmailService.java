package tn.sesame.saveat.services;

public interface EmailService {
    void sendPasswordResetEmail(String email, String token);
}
