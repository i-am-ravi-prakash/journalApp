package com.ravii.journalApp.utility;

import java.util.UUID;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Utilities {

    public static long generateLongID(){
        return UUID.randomUUID().getLeastSignificantBits() & Long.MAX_VALUE;
    }

    public static boolean isEmpty(Object obj) {
        if (obj == null) {
            return true;
        }

        if (obj instanceof String str) {
            return str.trim().isEmpty();
        }

        if (obj instanceof java.util.Collection<?> collection) {
            return collection.isEmpty();
        }

        if (obj instanceof java.util.Map<?, ?> map) {
            return map.isEmpty();
        }

        if (obj.getClass().isArray()) {
            return java.lang.reflect.Array.getLength(obj) == 0;
        }

        if (obj instanceof java.util.Optional<?> optional) {
            return optional.isEmpty();
        }

        return obj.toString().trim().isEmpty();
    }

    public static String getCurrentDateTime() {
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return now.format(formatter);
    }
}