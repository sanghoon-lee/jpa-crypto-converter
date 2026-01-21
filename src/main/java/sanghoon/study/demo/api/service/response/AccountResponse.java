package sanghoon.study.demo.api.service.response;

import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import sanghoon.study.demo.domain.Account;

@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class AccountResponse {
    private Long id;
    private String phoneNumber;
    private String userName;
    private int sex;
    private int age;

    @Builder
    private AccountResponse(Long id, String phoneNumber, String userName, int sex, int age){
        this.id = id;
        this.phoneNumber = phoneNumber;
        this.userName = userName;
        this.sex = sex;
        this.age = age;
    }

    public static AccountResponse of(Account account){
        return AccountResponse.builder()
                .id(account.getId())
                .phoneNumber(account.getPhoneNumber())
                .userName(account.getUserName())
                .sex(account.getSex())
                .age(account.getAge())
                .build();
    }
}
