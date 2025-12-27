package tn.sesame.saveat.utils;

public final class EmailUtils {
    private EmailUtils() {}

    public static String buildResetLink(String baseUrl, String token) {
        if (baseUrl == null || token == null) {
            throw new IllegalArgumentException("Base URL and token must not be null");
        }

        return baseUrl.replaceAll("/+$", "") + "/reset-password?token=" + token;
    }

}

