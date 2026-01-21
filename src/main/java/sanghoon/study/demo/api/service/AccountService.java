package sanghoon.study.demo.api.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import sanghoon.study.demo.domain.repository.AccountRepository;
import sanghoon.study.demo.api.service.request.AccountGenerationRequest;
import sanghoon.study.demo.api.service.response.AccountResponse;
import sanghoon.study.demo.domain.Account;

@Service
@RequiredArgsConstructor
public class AccountService {
    private final AccountRepository accountRepository;

    public AccountResponse create(AccountGenerationRequest request){
        Account account = request.toEntity();
        Account savedAccount = accountRepository.save(account);
        return AccountResponse.of(savedAccount);
    }

    //public AccountResponse searchPhoneNumber()
}
