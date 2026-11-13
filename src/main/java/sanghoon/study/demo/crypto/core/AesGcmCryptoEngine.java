package sanghoon.study.demo.crypto.core;

import org.springframework.stereotype.Component;
import sanghoon.study.demo.crypto.exception.CryptoException;
import sanghoon.study.demo.crypto.key.KeyProvider;

import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.util.Base64;

@Component
public class AesGcmCryptoEngine implements CryptoEngine{
    private static final String TRANSFORMATION = "AES/GCM/NoPadding";
    private static final int GCM_TAG_LENGTH_BITS = 128; // 16 bytes
    private static final int IV_LENGTH_BYTES = 12;       // GCM 권장 12 bytes

    private final KeyProvider keyProvider;
    private final SecureRandom secureRandom = new SecureRandom();

    public AesGcmCryptoEngine(KeyProvider keyProvider){
        this.keyProvider = keyProvider;
    }

    @Override
    public String encrypt(String plainText) {
        if(plainText==null)
            return null;

        try{
            byte[] keyBytes = decodeAndValidateKey(keyProvider.getBase64Key());

            byte[] iv = new byte[IV_LENGTH_BYTES];
            secureRandom.nextBytes(iv);

            Cipher cipher = Cipher.getInstance(TRANSFORMATION);
            SecretKeySpec keySpec = new SecretKeySpec(keyBytes, "AES");
            GCMParameterSpec gcmSpec = new GCMParameterSpec(GCM_TAG_LENGTH_BITS, iv);
            cipher.init(Cipher.ENCRYPT_MODE, keySpec, gcmSpec);

            byte[] cipherBytes = cipher.doFinal(plainText.getBytes(StandardCharsets.UTF_8));

            // 복호화에 필요한 IV를 암호문 및 인증 태그와 함께 저장
            byte[] out = new byte[iv.length + cipherBytes.length];
            System.arraycopy(iv, 0, out, 0, iv.length);
            System.arraycopy(cipherBytes, 0, out, iv.length, cipherBytes.length);

            // IV와 암호화 결과를 Base64로 인코딩하여 반환
            // 향후 키 교체를 지원하려면 키 버전 식별자를 추가할 수 있음
            return Base64.getEncoder().encodeToString(out);
        } catch(Exception e){
            throw new CryptoException("Failed to encrypt",e);
        }
    }

    @Override
    public String decrypt(String cipherText) {
        if (cipherText == null) return null;

        try {
            byte[] all = Base64.getDecoder().decode(cipherText);
            if (all.length <= IV_LENGTH_BYTES) {
                throw new CryptoException("Invalid ciphertext (too short)");
            }

            byte[] iv = new byte[IV_LENGTH_BYTES];
            byte[] enc = new byte[all.length - IV_LENGTH_BYTES];
            System.arraycopy(all, 0, iv, 0, IV_LENGTH_BYTES);
            System.arraycopy(all, IV_LENGTH_BYTES, enc, 0, enc.length);

            byte[] keyBytes = decodeAndValidateKey(keyProvider.getBase64Key());

            Cipher cipher = Cipher.getInstance(TRANSFORMATION);
            SecretKeySpec keySpec = new SecretKeySpec(keyBytes, "AES");
            GCMParameterSpec gcmSpec = new GCMParameterSpec(GCM_TAG_LENGTH_BITS, iv);
            cipher.init(Cipher.DECRYPT_MODE, keySpec, gcmSpec);

            byte[] plainBytes = cipher.doFinal(enc);
            return new String(plainBytes, StandardCharsets.UTF_8);
        } catch (CryptoException e) {
            throw e;
        } catch (Exception e) {
            throw new CryptoException("Failed to decrypt", e);
        }
    }

    private byte[] decodeAndValidateKey(String base64Key){
        if (base64Key == null || base64Key.isBlank()) {
            throw new CryptoException("AES key is missing (crypto.base64-key)");
        }

        byte[] keyBytes;
        try {
            keyBytes = Base64.getDecoder().decode(base64Key);
        } catch (IllegalArgumentException e) {
            throw new CryptoException("AES key must be Base64 string", e);
        }

        int len = keyBytes.length;
        if (len != 16 && len != 24 && len != 32) {
            throw new CryptoException("Invalid AES key length: " + len + " bytes (must be 16/24/32)");
        }
        return keyBytes;
    }
}
