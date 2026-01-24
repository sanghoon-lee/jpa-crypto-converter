package sanghoon.study.demo.api.service.request;

import jakarta.validation.constraints.NotNull;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import sanghoon.study.demo.crypto.core.PhoneNumberHashService;
import sanghoon.study.demo.domain.Account;
import sanghoon.study.demo.domain.repository.AccountRepository;

@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class AccountGenerationRequest {
    @NotNull
    private String phoneNumber;
    @NotNull
    private String userName;
    @NotNull
    private Integer sex;
    @NotNull
    private Integer age;

    @Builder
    public AccountGenerationRequest(String phoneNumber,String userName,int sex,int age){
        this.phoneNumber = phoneNumber;
        this.userName = userName;
        this.sex = sex;
        this.age = age;
    }
}
