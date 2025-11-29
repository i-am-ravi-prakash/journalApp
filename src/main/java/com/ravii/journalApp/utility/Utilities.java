package com.ravii.journalApp.utility;

import java.util.UUID;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Utilities {

    private static final Logger logger = Logger.getLogger(Utilities.class.getName());

    public static long generateLongID(){
        logger.log(Level.FINE, "Starting generateLongID method.");
        long id = UUID.randomUUID().getLeastSignificantBits() & Long.MAX_VALUE;
        logger.log(Level.INFO, "Generated Long ID: {0}", id);
        logger.log(Level.FINE, "Exiting generateLongID method.");
        return id;
    }

    public static boolean isEmpty(Object obj) {
        logger.log(Level.FINE, "Starting isEmpty method with object: {0}", obj);

        if (obj == null) {
            logger.log(Level.INFO, "Object is null, returning true for isEmpty check.");
            logger.log(Level.FINE, "Exiting isEmpty method.");
            return true;
        }

        if (obj instanceof String str) {
            boolean result = str.trim().isEmpty();
            logger.log(Level.INFO, "String isEmpty check: {0}", result);
            logger.log(Level.FINE, "Exiting isEmpty method.");
            return result;
        }

        if (obj instanceof java.util.Collection<?> collection) {
            boolean result = collection.isEmpty();
            logger.log(Level.INFO, "Collection isEmpty check: {0}", result);
            logger.log(Level.FINE, "Exiting isEmpty method.");
            return result;
        }

        if (obj instanceof java.util.Map<?, ?> map) {
            boolean result = map.isEmpty();
            logger.log(Level.INFO, "Map isEmpty check: {0}", result);
            logger.log(Level.FINE, "Exiting isEmpty method.");
            return result;
        }

        if (obj.getClass().isArray()) {
            boolean result = java.lang.reflect.Array.getLength(obj) == 0;
            logger.log(Level.INFO, "Array isEmpty check: {0}", result);
            logger.log(Level.FINE, "Exiting isEmpty method.");
            return result;
        }

        if (obj instanceof java.util.Optional<?> optional) {
            boolean result = optional.isEmpty();
            logger.log(Level.INFO, "Optional isEmpty check: {0}", result);
            logger.log(Level.FINE, "Exiting isEmpty method.");
            return result;
        }

        boolean result = obj.toString().trim().isEmpty();
        logger.log(Level.INFO, "Object toString isEmpty check: {0}", result);
        logger.log(Level.FINE, "Exiting isEmpty method.");
        return result;
    }
}