package sanghoon.study.demo.api.controller;

import lombok.RequiredArgsConstructor;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;
import sanghoon.study.demo.api.APIResponse;
import sanghoon.study.demo.api.service.AccountService;
import sanghoon.study.demo.api.service.request.AccountGenerationRequest;
import sanghoon.study.demo.api.service.response.AccountResponse;
import sanghoon.study.demo.crypto.core.CryptoEngine;

@RequiredArgsConstructor
@RestController
@Slf4j
public class AccountController {
    private final AccountService accountService;
    private final CryptoEngine cryptoEngine;

    @PostMapping("/api/v1/account")
    public APIResponse<AccountResponse> create(@Valid @RequestBody AccountGenerationRequest accountGenerationRequest){
        return APIResponse.ok(accountService.create(accountGenerationRequest));
    }

    @GetMapping("/api/v1/account")
    public APIResponse<AccountResponse>  find(@RequestParam(value = "phoneNumber") String phoneNumber){
        return APIResponse.ok(accountService.findByPhoneNumber(phoneNumber));
    }
}
