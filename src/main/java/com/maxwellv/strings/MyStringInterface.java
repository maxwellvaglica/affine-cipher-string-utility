package com.maxwellv.strings;

/**
 * A small string-manipulation library exposing a few non-trivial operations:
 *
 * <ul>
 *   <li>counting maximal runs of alphabetic characters,</li>
 *   <li>encrypting an alphanumeric string with an Affine Cipher over a
 *       62-symbol alphabet (lowercase letters, uppercase letters, and
 *       decimal digits), and</li>
 *   <li>spelling out the digits in a bounded substring (e.g. {@code "5"}
 *       becomes {@code "Five"}) without touching the surrounding text.</li>
 * </ul>
 *
 * <p>The interface contract — argument validation, exception types, and
 * exact behaviour at the boundaries — is documented per-method below.</p>
 */
public interface MyStringInterface {

    /**
     * Returns the current string, or {@code null} if {@link #setString(String)}
     * has not been called yet.
     */
    String getString();

    /**
     * Sets the value of the current string.
     *
     * @param string the value to store; must be non-empty and contain at
     *               least one letter or digit
     * @throws IllegalArgumentException if {@code string} is empty or contains
     *                                  no alphanumeric characters
     */
    void setString(String string);

    /**
     * Returns the number of alphabetic words in the current string, where an
     * <em>alphabetic word</em> is defined as a contiguous run of alphabetic
     * characters {@code [a-zA-Z]}.
     *
     * <p>Examples:
     * <ul>
     *   <li>{@code "My numbers are 11, 96, and thirteen"} → 5</li>
     *   <li>{@code "i#love 2 pr00gram."} → 4</li>
     * </ul>
     *
     * @return the number of contiguous alphabetic segments in the current string
     * @throws NullPointerException if the current string is null
     */
    int countAlphabeticWords();

    /**
     * Returns the encrypted version of the current string using an Affine Cipher.
     *
     * <p>Each character in the alphabet is assigned a numeric value between 0
     * and 61 based on its position:
     * {@code "a"=0, "A"=1, "b"=2, "B"=3, ..., "z"=50, "Z"=51, "0"=52, "1"=53, ..., "9"=61}.
     * The encoded value is computed as {@code E(x) = (a*x + b) mod 62} and
     * mapped back to the same 62-symbol alphabet. Non-alphanumeric characters
     * are passed through unchanged.</p>
     *
     * <p>Example: {@code "Cat & 5 DogS"} with {@code arg1=5, arg2=3} becomes
     * {@code "oBD & u tJAb"}.</p>
     *
     * @param arg1 the first encryption parameter; must be coprime to 62
     *             (any odd integer in {@code [0, 61]} except 31)
     * @param arg2 the second encryption parameter; must be in {@code [1, 61]}
     * @return the encrypted string
     * @throws NullPointerException     if the current string is null
     * @throws IllegalArgumentException if {@code arg1} or {@code arg2} is out of range
     */
    String encrypt(int arg1, int arg2);

    /**
     * In-place: replace each digit between {@code firstPosition} and
     * {@code finalPosition} (1-indexed, inclusive) with its English name
     * ({@code 0 → "Zero"}, {@code 1 → "One"}, …, {@code 9 → "Nine"}).
     * Characters outside the range — and non-digit characters inside the
     * range — are unchanged.
     *
     * <p>Examples:
     * <ul>
     *   <li>{@code "abc416d"} with positions {@code (2, 7)} becomes
     *       {@code "abcFourOneSixd"}</li>
     *   <li>{@code "I'd b3tt3r put s0me d161ts in this 5tr1n6, right?"} with
     *       {@code (17, 23)} becomes
     *       {@code "I'd b3tt3r put sZerome dOneSix1ts in this 5tr1n6, right?"}</li>
     * </ul>
     *
     * @param firstPosition position of the first character to consider (1-indexed)
     * @param finalPosition position of the last character to consider (1-indexed)
     * @throws NullPointerException        if the current string is null
     * @throws IllegalArgumentException    if {@code firstPosition < 1} or
     *                                     {@code firstPosition > finalPosition}
     * @throws MyIndexOutOfBoundsException if {@code finalPosition} is greater than
     *                                     the length of the current string
     */
    void convertDigitsToNamesInSubstring(int firstPosition, int finalPosition);
}
