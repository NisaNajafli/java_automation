package utils;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public final class TestData {

    private TestData() {
    }

    public static Map<String, Object> newUserPayload() {
        Map<String, Object> user = new HashMap<>();
        user.put("name", "QA Auto User");
        user.put("email", "qa.auto." + UUID.randomUUID().toString().substring(0, 8) + "@test.az");
        user.put("role", "user");
        return user;
    }
}
