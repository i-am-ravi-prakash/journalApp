package com.ravii.journalApp.utility;

import java.util.UUID;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Utilities {

    private static final Logger logger = LoggerFactory.getLogger(Utilities.class);

    public static long generateLongID(){
        long id = UUID.randomUUID().getLeastSignificantBits() & Long.MAX_VALUE;
        logger.debug("Generated Long ID: {}", id);
        return id;
    }

    public static boolean isEmpty(Object obj) {
        if (obj == null) {
            logger.info("Object is null, returning true for isEmpty check.");
            return true;
        }

        if (obj instanceof String str) {
            boolean result = str.trim().isEmpty();
            logger.debug("String isEmpty check: {}", result);
            return result;
        }

        if (obj instanceof java.util.Collection<?> collection) {
            boolean result = collection.isEmpty();
            logger.debug("Collection isEmpty check: {}", result);
            return result;
        }

        if (obj instanceof java.util.Map<?, ?> map) {
            boolean result = map.isEmpty();
            logger.debug("Map isEmpty check: {}", result);
            return result;
        }

        if (obj.getClass().isArray()) {
            boolean result = java.lang.reflect.Array.getLength(obj) == 0;
            logger.debug("Array isEmpty check: {}", result);
            return result;
        }

        if (obj instanceof java.util.Optional<?> optional) {
            boolean result = optional.isEmpty();
            logger.debug("Optional isEmpty check: {}", result);
            return result;
        }

        boolean result = obj.toString().trim().isEmpty();
        logger.debug("Object toString isEmpty check: {}", result);
        return result;
    }
}