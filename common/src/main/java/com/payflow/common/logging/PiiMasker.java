package com.payflow.common.logging;

/** Masks personal data before it is written to a log. */
public final class PiiMasker {

    /** For OTPs, passwords and tokens: nothing is shown, not even the length. */
    public static final String HIDDEN = "******";

    private PiiMasker() {
    }

    /** 123456789012 -> ********9012 */
    public static String accountNumber(String value) {
        if (value == null || value.length() <= 4) {
            return HIDDEN;
        }
        int hidden = value.length() - 4;
        return "*".repeat(hidden) + value.substring(hidden);
    }

    /** 9001234599 -> 900*****99 */
    public static String phone(String value) {
        if (value == null || value.length() < 10) {
            return HIDDEN;
        }
        return value.substring(0, 3)
                + "*".repeat(value.length() - 5)
                + value.substring(value.length() - 2);
    }

    /** rahul@gmail.com -> r***@gmail.com */
    public static String email(String value) {
        if (value == null || value.indexOf('@') < 1) {
            return HIDDEN;
        }
        return value.charAt(0) + "***" + value.substring(value.indexOf('@'));
    }
}
