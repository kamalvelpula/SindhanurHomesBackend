
package SindhanurHomesBackend.service;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class PasswordHashGenerator2 {

    public static void main(String[] args) {

        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

        String password = "TestUser@2026";

        System.out.println("Test User BCrypt Hash: " + encoder.encode(password));
    }
}
