package sanghoon.study.demo.api.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sanghoon.study.demo.crypto.core.PhoneNumberHashService;
import sanghoon.study.demo.crypto.core.PhoneNumberNormalizer;
import sanghoon.study.demo.domain.repository.AccountRepository;
import sanghoon.study.demo.api.service.request.AccountGenerationRequest;
import sanghoon.study.demo.api.service.response.AccountResponse;
import sanghoon.study.demo.domain.Account;

@Service
@RequiredArgsConstructor
public class AccountService {
    private final AccountRepository accountRepository;
    private final PhoneNumberHashService phoneNumberHashService;

    @Transactional
    public AccountResponse create(AccountGenerationRequest request){
        String normalizedPhoneNumber = PhoneNumberNormalizer.normalize(request.getPhoneNumber());
        String hashNormalizedPhoneNumber = phoneNumberHashService.hashNormalizedPhoneNumber(normalizedPhoneNumber);

        if (accountRepository.existsByPhoneNumberHash(hashNormalizedPhoneNumber)) {
            throw new IllegalArgumentException("Already exists account for given phone number");
        }

        Account account = Account.builder()
                .phoneNumber(normalizedPhoneNumber)
                .phoneNumberHash(hashNormalizedPhoneNumber)
                .userName(request.getUserName())
                .sex(request.getSex())
                .age(request.getAge())
                .build();

        Account savedAccount = accountRepository.save(account);
        return AccountResponse.of(savedAccount);
    }

    @Transactional(readOnly = true)
    public AccountResponse findByPhoneNumber(String phoneNumber) {
        String normalizedPhoneNumber = PhoneNumberNormalizer.normalize(phoneNumber);
        String hashNormalizedPhoneNumber = phoneNumberHashService.hashNormalizedPhoneNumber(normalizedPhoneNumber);

        Account account = accountRepository.findByPhoneNumberHash(hashNormalizedPhoneNumber)
                .orElse(null);

        if (account == null) {
            return null;
        }

        return AccountResponse.of(account);
    }
}
