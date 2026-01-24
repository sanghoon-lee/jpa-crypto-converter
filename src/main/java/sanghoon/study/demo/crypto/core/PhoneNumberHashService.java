package sanghoon.study.demo.crypto.core;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

@Component
public class PhoneNumberHashService {

    private final String pepper;

    public PhoneNumberHashService(@Value("${crypto.hash-pepper}") String pepper) {
        this.pepper = pepper;
    }

    public String hashNormalizedPhoneNumber(String normalizedPhoneNumber) {
        if (normalizedPhoneNumber == null || normalizedPhoneNumber.isBlank()) {
            throw new IllegalArgumentException("phone number is empty");
        }

        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] digest = md.digest((pepper + normalizedPhoneNumber).getBytes(StandardCharsets.UTF_8));

            // hex string (64 chars)
            StringBuilder sb = new StringBuilder(digest.length * 2);
            for (byte b : digest) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (Exception e) {
            throw new RuntimeException("Failed to hash phone number", e);
        }
    }
}