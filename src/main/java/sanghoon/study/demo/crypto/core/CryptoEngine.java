package sanghoon.study.demo.crypto.core;

public interface CryptoEngine {
    String encrypt(String plainText);
    String decrypt(String cipherText);
}
