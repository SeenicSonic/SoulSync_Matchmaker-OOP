//Custom exception thrown when a user exceeds the daily match request limit
package com.matchmaker.exception;
public class DailyLimitExceededException extends Exception {
    public DailyLimitExceededException(String message) { super(message); }
}