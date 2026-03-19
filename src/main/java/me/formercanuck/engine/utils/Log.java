package me.formercanuck.engine.utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Log {

    public static final Logger ENGINE = LogManager.getLogger("ENGINE");
    public static final Logger WINDOW = LogManager.getLogger("WINDOW");
    public static final Logger RENDER = LogManager.getLogger("RENDER");
    public static final Logger WORLD = LogManager.getLogger("WORLD");
    public static final Logger INPUT = LogManager.getLogger("INPUT");
}
