package com.maxwellv.strings;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;
import org.junit.jupiter.api.Timeout.ThreadMode;

import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@Timeout(value = 1, unit = TimeUnit.SECONDS, threadMode = ThreadMode.SEPARATE_THREAD)
public class MyStringTest {

    private MyStringInterface myString;

    @BeforeEach
    public void setUp() {
        myString = new MyString();
    }

    @AfterEach
    public void tearDown() {
        myString = null;
    }

    // ---------- countAlphabeticWords ----------

    @Test
    public void countAlphabeticWords_runsAreSeparatedByDigits() {
        myString.setString("My numbers are 11, 96, and thirteen");
        assertEquals(5, myString.countAlphabeticWords());
    }

    @Test
    public void countAlphabeticWords_specialCharactersActAsBoundaries() {
        myString.setString("where#is everyone at?");
        assertEquals(4, myString.countAlphabeticWords());
    }

    @Test
    public void countAlphabeticWords_pureSentence() {
        myString.setString("This is a great showcase project.");
        assertEquals(6, myString.countAlphabeticWords());
    }

    @Test
    public void countAlphabeticWords_noAlphabeticContentReturnsZero() {
        myString.setString("####1122233#");
        assertEquals(0, myString.countAlphabeticWords());
    }

    // ---------- setString ----------

    @Test
    public void setString_rejectsEmpty() {
        assertThrows(IllegalArgumentException.class, () -> myString.setString(""));
    }

    @Test
    public void setString_rejectsAllSymbols() {
        assertThrows(IllegalArgumentException.class, () -> myString.setString("####"));
    }

    @Test
    public void setString_rejectsNull() {
        assertThrows(IllegalArgumentException.class, () -> myString.setString(null));
    }

    // ---------- encrypt ----------

    @Test
    public void encrypt_mixedCaseAndDigits() {
        myString.setString("Cat & 5 DogS");
        assertEquals("oBD & u tJAb", myString.encrypt(5, 3));
    }

    @Test
    public void encrypt_passesNonAlphanumericThrough() {
        myString.setString("####112222####");
        assertEquals("####kkMMMM####", myString.encrypt(5, 3));
    }

    @Test
    public void encrypt_rejectsNonCoprimeFirstParam() {
        myString.setString("hello");
        assertThrows(IllegalArgumentException.class, () -> myString.encrypt(2, 10));
    }

    @Test
    public void encrypt_singleCharacter() {
        myString.setString("o");
        assertEquals("J", myString.encrypt(5, 3));
    }

    @Test
    public void encrypt_digitsOnly() {
        myString.setString("99");
        assertEquals("88", myString.encrypt(5, 3));
    }

    @Test
    public void encrypt_alternateParameters() {
        myString.setString("does & this & encrypt & work");
        assertEquals("NPQ3 & 9Z53 & QMKYOS9 & IPYD", myString.encrypt(3, 9));
    }

    @Test
    public void encrypt_throwsBeforeSetString() {
        assertThrows(NullPointerException.class, () -> myString.encrypt(5, 3));
    }

    // ---------- convertDigitsToNamesInSubstring ----------

    @Test
    public void convertDigitsToNames_replacesOnlyInRange() {
        myString.setString("I'd b3tt3r put s0me d161ts in this 5tr1n6, right?");
        myString.convertDigitsToNamesInSubstring(17, 23);
        assertEquals(
                "I'd b3tt3r put sZerome dOneSix1ts in this 5tr1n6, right?",
                myString.getString());
    }

    @Test
    public void convertDigitsToNames_documentationExample() {
        myString.setString("abc416d");
        myString.convertDigitsToNamesInSubstring(2, 7);
        assertEquals("abcFourOneSixd", myString.getString());
    }

    @Test
    public void convertDigitsToNames_noDigitsInRange() {
        myString.setString("normal string");
        myString.convertDigitsToNamesInSubstring(1, 5);
        assertEquals("normal string", myString.getString());
    }

    @Test
    public void convertDigitsToNames_allDigitsInRange() {
        myString.setString("8837728839");
        myString.convertDigitsToNamesInSubstring(3, 6);
        assertEquals("88ThreeSevenSevenTwo8839", myString.getString());
    }

    @Test
    public void convertDigitsToNames_startsAtSpecialCharacter() {
        myString.setString("27 testing#23 sdp");
        myString.convertDigitsToNamesInSubstring(11, 13);
        assertEquals("27 testing#TwoThree sdp", myString.getString());
    }

    @Test
    public void convertDigitsToNames_outOfBoundsFinalThrows() {
        myString.setString("abc");
        assertThrows(MyIndexOutOfBoundsException.class,
                () -> myString.convertDigitsToNamesInSubstring(1, 10));
    }

    @Test
    public void convertDigitsToNames_invertedRangeThrows() {
        myString.setString("abc123");
        assertThrows(IllegalArgumentException.class,
                () -> myString.convertDigitsToNamesInSubstring(5, 2));
    }
}
