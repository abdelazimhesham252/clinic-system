package com.clinic.clinic_system;



import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;


public final class AppLogger {

    private AppLogger() {
        // private constructor to prevent instantiation
    }

    /**
     * Returns a logger for the given class.
     * Usage: private static final Logger logger = AppLogger.getLogger(YourClass.class);
     */
    public static Logger getLogger(Class<?> clazz) {
        return LogManager.getLogger(clazz);
    }
}
