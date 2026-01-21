package sanghoon.study.demo.domain;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import sanghoon.study.demo.crypto.converter.StringEncryptConverter;

@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Entity
public class Account extends BaseEntity{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // 저장시 암호화, 조회시 복호화
    @Convert(converter = StringEncryptConverter.class)
    private String phoneNumber;

    private String userName;
    private int sex;
    private int age;

    @Builder
    public Account(String phoneNumber,String userName,int sex,int age){
        this.phoneNumber = phoneNumber;
        this.userName = userName;
        this.sex = sex;
        this.age = age;
    }
}
