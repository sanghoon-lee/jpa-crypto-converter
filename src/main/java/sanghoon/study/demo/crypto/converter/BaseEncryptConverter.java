package sanghoon.study.demo.crypto.converter;

import jakarta.persistence.AttributeConverter;
import lombok.RequiredArgsConstructor;
import sanghoon.study.demo.crypto.core.CryptoEngine;
import sanghoon.study.demo.crypto.exception.CryptoException;

@RequiredArgsConstructor
public abstract class BaseEncryptConverter<T> implements AttributeConverter<String, String> {
    protected final CryptoEngine cryptoEngine;

    @Override
    public String convertToDatabaseColumn(String attribute) {
        if (attribute == null) {
            return null;
        }

        try {
            return cryptoEngine.encrypt(convertToString(attribute));
        } catch (Exception e) {
            throw new CryptoException("Failed to encrypt attribute", e);
        }
    }

    @Override
    public String convertToEntityAttribute(String dbData) {
        if (dbData == null) {
            return null;
        }

        try {
            String decrypted = cryptoEngine.decrypt(dbData);
            return convertToAttribute(decrypted);
        } catch (Exception e) {
            throw new CryptoException("Failed to decrypt attribute", e);
        }
    }

    protected abstract String convertToString(String attribute);

    protected abstract String convertToAttribute(String decrypted);
}

