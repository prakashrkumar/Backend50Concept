package com.backendConcept.BackendConcept.config;

import java.util.Base64;
import java.util.HashMap;
import java.util.Map;

import org.springframework.data.domain.KeysetScrollPosition;
import org.springframework.data.domain.ScrollPosition;

public class ScrollPositionCode {

    // Encode ScrollPosition to Base64 string
    public static String encode(ScrollPosition position) {
        if (position == null || position.isInitial()) {
            return null;
        }
        if (position instanceof KeysetScrollPosition keysetScrollPosition) {
            Map<String, Object> keys = keysetScrollPosition.getKeys();
            // Create a simple representation: key1=value1,key2=value2
            StringBuilder sb = new StringBuilder();
            keys.forEach((key, value) -> {
                if (sb.length() > 0) {
                    sb.append(",");
                }
                sb.append(key).append("=").append(value);
            });
            return Base64.getEncoder().encodeToString(sb.toString().getBytes());
        }
        return null;
    }

    public static ScrollPosition decode(String encodedPosition) {
        if (encodedPosition == null || encodedPosition.isBlank()) {
            return ScrollPosition.keyset();
        }
        try {
            String decoded = new String(Base64.getDecoder().decode(encodedPosition));
            String[] pairs = decoded.split(",");
            Map<String, Object> keys = new HashMap<>();
            for (String pair : pairs) {
                String[] keyValue = pair.split("=");
                if (keyValue.length == 2) {
                    String key = keyValue[0];
                    String value = keyValue[1];
                    // try to parse as Long first, then as String
                    try {
                        keys.put(key, Long.parseLong(value));
                    } catch (NumberFormatException e) {
                        keys.put(key, value);
                    }
                }
            }
            return ScrollPosition.forward(keys);
        } catch (Exception e) {
            return ScrollPosition.keyset();
        }
    }
}
