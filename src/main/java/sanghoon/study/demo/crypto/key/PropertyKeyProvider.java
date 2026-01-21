package sanghoon.study.demo.crypto.key;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import sanghoon.study.demo.config.CryptoProperties;

@Component
@RequiredArgsConstructor
public class PropertyKeyProvider implements KeyProvider{
    private final CryptoProperties cryptoProperties;

    @Override
    public String getBase64Key() {
        return cryptoProperties.getBase64Key();
    }
}
