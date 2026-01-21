package sanghoon.study.demo.api.service.request;

import jakarta.validation.constraints.NotNull;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import sanghoon.study.demo.domain.Account;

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

    public Account toEntity(){
        return Account.builder()
                .phoneNumber(phoneNumber)
                .userName(userName)
                .sex(sex)
                .age(age)
                .build();
    }
}
