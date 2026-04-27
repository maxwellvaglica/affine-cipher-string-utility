package com.maxwellv.strings;

/**
 * Concrete implementation of {@link MyStringInterface}.
 *
 * <p>The class deliberately keeps no state beyond the current string and
 * pushes all validation into the operation that uses the value, so that
 * {@link #setString(String)} only rejects values that could not possibly be
 * meaningful inputs to any operation (null, empty, or all-symbols strings).</p>
 */
public class MyString implements MyStringInterface {

    private static final String DIGIT_NAMES_REGEX = ".*[0-9a-zA-Z].*";

    private static final String[] DIGIT_NAMES = {
            "Zero", "One", "Two", "Three", "Four",
            "Five", "Six", "Seven", "Eight", "Nine"
    };

    /** Size of the alphabet used by the Affine Cipher. */
    private static final int ALPHABET_SIZE = 62;

    private String currentString = null;

    @Override
    public String getString() {
        return currentString;
    }

    @Override
    public void setString(String string) {
        if (string == null) {
            throw new IllegalArgumentException("Argument cannot be null");
        }
        if (string.isEmpty()) {
            throw new IllegalArgumentException("String is empty");
        }
        if (!string.matches(DIGIT_NAMES_REGEX)) {
            throw new IllegalArgumentException("Input must contain at least one letter or digit");
        }
        currentString = string;
    }

    @Override
    public int countAlphabeticWords() {
        requireString();
        int total = 0;
        for (String token : currentString.split("\\W+")) {
            if (token.matches("[A-Za-z]+")) {
                total++;
            }
        }
        return total;
    }

    @Override
    public void convertDigitsToNamesInSubstring(int firstPosition, int finalPosition) {
        requireString();
        if (firstPosition < 1 || firstPosition > finalPosition) {
            throw new IllegalArgumentException(
                    "firstPosition and finalPosition are set incorrectly");
        }
        if (finalPosition > currentString.length()) {
            throw new MyIndexOutOfBoundsException("finalPosition is out of bounds");
        }

        final int firstIdx = firstPosition - 1;
        final int finalIdx = finalPosition - 1;

        StringBuilder out = new StringBuilder();
        for (int i = 0; i < currentString.length(); i++) {
            char c = currentString.charAt(i);
            if (i >= firstIdx && i <= finalIdx && Character.isDigit(c)) {
                out.append(DIGIT_NAMES[c - '0']);
            } else {
                out.append(c);
            }
        }
        currentString = out.toString();
    }

    @Override
    public String encrypt(int arg1, int arg2) {
        requireString();
        if (arg1 < 0 || arg1 > 61) {
            throw new IllegalArgumentException("arg1 must be in [0, 61]");
        }
        if (arg1 != 0 && arg1 % 2 == 0) {
            throw new IllegalArgumentException("arg1 must be co-prime to 62");
        }
        if (arg2 < 1 || arg2 >= ALPHABET_SIZE) {
            throw new IllegalArgumentException("arg2 must be in [1, 61]");
        }

        StringBuilder out = new StringBuilder(currentString.length());
        for (int i = 0; i < currentString.length(); i++) {
            char c = currentString.charAt(i);
            if (Character.isLetterOrDigit(c)) {
                int x = encode(c);
                int e = ((arg1 * x) + arg2) % ALPHABET_SIZE;
                out.append(decode(e));
            } else {
                out.append(c);
            }
        }
        return out.toString();
    }

    private void requireString() {
        if (currentString == null) {
            throw new NullPointerException("Current string has not been set");
        }
    }

    /**
     * Maps a character to its position in the 62-symbol alphabet:
     * {@code "a"=0, "A"=1, "b"=2, "B"=3, ..., "z"=50, "Z"=51, "0"=52, ..., "9"=61}.
     */
    private static int encode(char c) {
        if (c >= 'a' && c <= 'z') {
            return (c - 'a') * 2;
        }
        if (c >= 'A' && c <= 'Z') {
            return (c - 'A') * 2 + 1;
        }
        return c - '0' + 52;
    }

    /** Inverse of {@link #encode(char)} for the 62-symbol alphabet. */
    private static char decode(int e) {
        if (e < 52) {
            return (e % 2 == 0)
                    ? (char) ('a' + e / 2)
                    : (char) ('A' + e / 2);
        }
        return (char) ('0' + (e - 52));
    }
}
