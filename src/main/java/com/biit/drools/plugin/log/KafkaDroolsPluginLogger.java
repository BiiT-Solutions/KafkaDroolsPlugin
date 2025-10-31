package com.biit.drools.plugin.log;

/*-
 * #%L
 * Kafka Drools Plugin
 * %%
 * Copyright (C) 2022 - 2025 BiiT Sourcing Solutions S.L.
 * %%
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU Affero General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU Affero General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>.
 * #L%
 */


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
