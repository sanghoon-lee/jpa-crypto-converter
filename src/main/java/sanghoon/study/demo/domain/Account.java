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
@Table(
        uniqueConstraints = {
                @UniqueConstraint(name="uk_account_phonenumber_hash", columnNames="phoneNumberHash")
        },
        indexes = {
                @Index(name="idx_account_phonenumber_hash", columnList="phoneNumberHash")
        }
)

public class Account extends BaseEntity{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // 저장시 암호화, 조회시 복호화
    @Convert(converter = StringEncryptConverter.class)
    @Column(nullable = false, length = 512) // 암호문 길이 감안 (여유있게)
    private String phoneNumber;

    @Column(nullable = false, length = 64)
    private String phoneNumberHash;

    private String userName;
    private int sex;
    private int age;

    @Builder
    public Account(String phoneNumber,String phoneNumberHash,String userName,int sex,int age){
        this.phoneNumber = phoneNumber;
        this.phoneNumberHash = phoneNumberHash;
        this.userName = userName;
        this.sex = sex;
        this.age = age;
    }
}
