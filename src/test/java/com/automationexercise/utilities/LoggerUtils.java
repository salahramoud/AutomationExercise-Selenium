package com.automationexercise.utilities;


import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class LoggerUtils {

    public static Logger getLogger(Class<?> clazz) {
        return LogManager.getLogger(clazz);
    }

    public static void info(Logger logger, String message) {
        logger.info(message);
    }

    public static void error(Logger logger, String message) {
        logger.error(message);
    }

    public static void warn(Logger logger, String message) {
        logger.warn(message);
    }
}