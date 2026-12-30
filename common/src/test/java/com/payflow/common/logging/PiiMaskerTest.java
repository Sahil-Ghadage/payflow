package com.payflow.common.logging;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PiiMaskerTest {

    @Test
    void accountNumberShowsLastFour() {
        assertEquals("********9012", PiiMasker.accountNumber("123456789012"));
    }

    @Test
    void phoneShowsFirstThreeAndLastTwo() {
        assertEquals("900*****99", PiiMasker.phone("9001234599"));
    }

    @Test
    void emailShowsFirstLetterAndDomain() {
        assertEquals("s***@gmail.com", PiiMasker.email("sahil@gmail.com"));
    }

    @Test
    void unexpectedValuesAreFullyHidden() {
        assertEquals(PiiMasker.HIDDEN, PiiMasker.accountNumber("1234"));
        assertEquals(PiiMasker.HIDDEN, PiiMasker.phone(null));
        assertEquals(PiiMasker.HIDDEN, PiiMasker.email("not-an-email"));
    }
}
