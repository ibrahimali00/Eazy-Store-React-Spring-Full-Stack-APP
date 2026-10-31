package com.eazybytes.eazybytes.constansts;

public class ApplicationConstant {

    public static final String JWT_SECRET_KEY = "JWT_SECRET";
    public static final String JWT_SECRET_DEFAULT_VALUE = "V8mQ2xR7kL9pN4wT6yH1aF3dJ8sB5cZ0uE7iG2oK9rX4mP6v";
    public static final String JWT_HEADER = "Authorization";
    public static final String ORDER_STATUS_CREATED = "CREATED";
    public static final String ORDER_STATUS_CONFIRMED = "CONFIRMED";
    public static final String ORDER_STATUS_CANCELLED = "CANCELLED";

    public static final String OPEN_MESSAGE = "Open";
    public static final String CLOSED_MESSAGE = "Closed";

    private ApplicationConstant() {
        throw new AssertionError("Utility class cannot be instantiated.");
    }

}
