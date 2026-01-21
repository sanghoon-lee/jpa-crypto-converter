package sanghoon.study.demo.api.controller;

import lombok.RequiredArgsConstructor;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import sanghoon.study.demo.api.APIResponse;
import sanghoon.study.demo.api.service.AccountService;
import sanghoon.study.demo.api.service.request.AccountGenerationRequest;
import sanghoon.study.demo.api.service.response.AccountResponse;

@RequiredArgsConstructor
@RestController
@Slf4j
public class AccountController {
    private final AccountService accountService;

    @PostMapping("/api/v1/account")
    public APIResponse<AccountResponse> create(@Valid @RequestBody AccountGenerationRequest accountGenerationRequest){
        AccountResponse accountResponse = accountService.create(accountGenerationRequest);
        log.info(accountResponse.toString());
        return APIResponse.ok(accountResponse);
    }
}
