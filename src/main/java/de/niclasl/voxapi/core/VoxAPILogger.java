package de.niclasl.voxapi.core;

import com.mojang.logging.LogUtils;
import org.slf4j.Logger;

public final class VoxAPILogger {

    private static final Logger LOGGER = LogUtils.getLogger();

    public static Logger getLogger() {
        return LOGGER;
    }

    public static void info(String message, Object... arguments) {
        LOGGER.info(message, arguments);
    }

    public static void warn(String message, Object... arguments) {
        LOGGER.warn(message, arguments);
    }

    public static void error(String message, Object... arguments) {
        LOGGER.error(message, arguments);
    }

    public static void debug(String message, Object... arguments) {
        LOGGER.debug(message, arguments);
    }
}