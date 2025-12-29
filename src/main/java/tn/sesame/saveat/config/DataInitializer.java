package tn.sesame.saveat.config;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.security.crypto.password.PasswordEncoder;
import tn.sesame.saveat.entity.User;
import tn.sesame.saveat.entity.UserRole;
import tn.sesame.saveat.repository.UserRepository;

import java.util.Date;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        if (!userRepository.existsByEmail("admin@saveat.com")) {
            User admin = new User();
            admin.setName("Super Admin");
            admin.setEmail("admin@saveat.com");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setRole(UserRole.ADMIN);
            admin.setCreatedAt(new Date());
            admin.setEnabled(true);
            admin.setPhone("00000000");
            admin.setAddress("Admin HQ");

            userRepository.save(admin);
            System.out.println("Admin user created: admin@saveat.com / admin123");
        }
    }
}
