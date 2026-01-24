package sanghoon.study.demo.crypto.core;

public final class PhoneNumberNormalizer {
    private PhoneNumberNormalizer() {}

    public static String normalize(String phoneNumber) {
        if (phoneNumber==null)
            return null;

        // 숫자만 남기기: 010-1234-5678, 010 1234 5678 -> 01012345678
        return phoneNumber.replaceAll("[^0-9]", "");
    }
}