package sanghoon.study.demo.crypto.converter;

import jakarta.persistence.Converter;
import org.springframework.stereotype.Component;
import sanghoon.study.demo.crypto.core.CryptoEngine;

@Converter(autoApply=false) // 명시적으로 @Convert 어노테이션을 붙인 필드만 암호화
@Component
public class StringEncryptConverter extends BaseEncryptConverter<String>{
    public StringEncryptConverter(CryptoEngine cryptoEngine) {
        super(cryptoEngine);
    }

    @Override
    protected String convertToString(String attribute) {
        return attribute;
    }

    @Override
    protected String convertToAttribute(String decrypted) {
        return decrypted;
    }
}
