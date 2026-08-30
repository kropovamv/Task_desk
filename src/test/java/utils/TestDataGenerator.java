package utils;

import java.util.UUID;

// Генератор данных
public class TestDataGenerator {

    private static final String EMAIL_DOMAIN = "@test.com";
    private static final String DEFAULT_PASSWORD = "Test@123";
    private static final String DEFAULT_NAME = "TestUser";

    public static String generateUniqueEmail() {
        return "user_" + UUID.randomUUID().toString().substring(0, 8) + EMAIL_DOMAIN;
    }

    public static String generateUniqueAdTitle() {
        return "Ad_" + System.currentTimeMillis();
    }

    public static String generateUniqueAdDescription() {
        return "Description for ad " + System.currentTimeMillis();
    }

    public static String generatePhoneNumber() {
        return "+7" + (int) (Math.random() * 9000000000L + 1000000000L);
    }

    public static String getDefaultPassword() {
        return DEFAULT_PASSWORD;
    }

    public static String getDefaultName() {
        return DEFAULT_NAME + "_" + UUID.randomUUID().toString().substring(0, 4);
    }

    public static String generatePrice() {
        return String.valueOf((int) (Math.random() * 10000 + 100));
    }
}