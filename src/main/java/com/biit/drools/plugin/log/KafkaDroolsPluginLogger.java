package com.biit.drools.plugin.log;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class KafkaDroolsPluginLogger {
  private static final Logger logger = LoggerFactory.getLogger(KafkaDroolsPluginLogger.class);
  
  private static void info(String message) {
    logger.info(message);
  }
  
  public static void info(String className, String message) {
    info(className + ": " + message);
  }
  
  private static void warning(String message) {
    logger.warn(message);
  }
  
  public static void warning(String className, String message) {
    warning(className + ": " + message);
  }
  
  private static void debug(String message) {
    if (isDebugEnabled())
      logger.debug(message); 
  }
  
  public static void debug(String className, String message) {
    debug(className + ": " + message);
  }
  
  private static void severe(String message) {
    logger.error(message);
  }
  
  public static void severe(String className, String message) {
    severe(className + ": " + message);
  }
  
  public static void entering(String className, String method) {
    debug(className, "ENTRY (" + method + ")");
  }
  
  public static void exiting(String className, String method) {
    debug(className, "RETURN (" + method + ")");
  }
  
  public static void errorMessage(String className, Throwable throwable) {
    String error = stackTraceToString(throwable);
    severe(className, error);
  }
  
  public static String stackTraceToString(Throwable e) {
    StringBuilder sb = new StringBuilder();
    for (StackTraceElement element : e.getStackTrace()) {
      sb.append(element.toString());
      sb.append("\n");
    } 
    return sb.toString();
  }
  
  public static boolean isDebugEnabled() {
    return logger.isDebugEnabled();
  }
}
