# JPA Crypto Converter

JPA `AttributeConverter`를 활용해  
**엔티티 컬럼을 자동으로 암·복호화**하는 공통 구조를 실험한 토이 프로젝트입니다.

단순한 예제 수준을 넘어,  
실무 환경에서도 그대로 적용할 수 있는 설계와 구조를 목표로 했습니다.

---

## ✨ 주요 특징

- JPA `AttributeConverter` 기반 컬럼 암호화
- 엔티티는 암호화 로직을 전혀 알 필요 없음
- AES-GCM(랜덤 IV) 기반 안전한 암호화
- 키 관리 로직 분리 (`KeyProvider`)
- 조회/중복 검증을 위한 **전화번호 해시 컬럼 분리**
- 실무에서 자주 겪는 제약과 설계 포인트를 코드로 정리

---

## 📌 이 프로젝트를 만든 이유

JPA를 사용하다 보면 개인정보 컬럼(전화번호, 이메일 등)을  
어디에서 암호화해야 할지 고민하게 됩니다.

- 서비스 로직에서 직접 암호화?
- 엔티티에 로직 포함?
- 공통 라이브러리로 분리?

이 프로젝트는 다음 질문에 대한 하나의 답을 정리한 기록입니다.

> **“엔티티는 평문만 다루고,  
> 저장/조회 시점에 자동으로 암·복호화할 수 없을까?”**

---

## 🧱 전체 구조

```
├─ api
│ ├─ controller
│ └─ service
│
├─ domain
│ ├─ entity
│ └─ repository
│
├─ crypto
│ ├─ converter
│ ├─ core
│ ├─ key
│ └─ exception
│
└─ config
```

### 역할 요약
- **api** : HTTP 요청 처리
- **domain** : JPA 엔티티 및 리포지토리
- **crypto** : 암호화 및 해시 처리
- **config** : 암호화 관련 설정 바인딩

---

## 🔐 암호화 방식

- 알고리즘: `AES/GCM/NoPadding`
- IV: 매 암호화 시 랜덤 생성 (12 bytes)
- 저장 포맷 예시:
Base64( IV || CipherText || AuthTag )

> IV는 암호문과 함께 저장되므로  
> 서버 재시작과 함께 IV가 변경되더라도 데이터는 정상적으로 복호화됩니다.

---

## 🔑 키 관리

- 암호화 키는 **소스 코드에 포함하지 않음**
- `KeyProvider` 인터페이스로 분리
- 현재는 `application.properties` 기반 구현

```properties
crypto.base64-key=BASE64_ENCODED_AES_KEY
crypto.hash-pepper=HASH_PEPPER

구조상 KMS, Vault 등으로 교체하기 쉽게 설계되어 있습니다.