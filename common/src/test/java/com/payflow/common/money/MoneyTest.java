package com.payflow.common.money;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MoneyTest {

    @Test
    void plusAddsAmounts() {
        assertEquals(new Money(1500), new Money(1000).plus(new Money(500)));
        assertEquals(new Money(1000), new Money(1000).plus(new Money(0)));
    }

    @Test
    void plusFailsOnOverflow() {
        assertThrows(ArithmeticException.class,
                () -> new Money(Long.MAX_VALUE).plus(new Money(1)));
    }

    @Test
    void minusSubtractsAmounts() {
        assertEquals(new Money(500), new Money(1000).minus(new Money(500)));
        assertEquals(new Money(1000), new Money(1000).minus(new Money(0)));
    }

    @Test
    void minusFailsOnOverflow() {
        assertThrows(ArithmeticException.class,
                () -> new Money(Long.MIN_VALUE).minus(new Money(1)));
    }

    @Test
    void isGreaterThanIsFalseForEqualAmounts() {
        assertTrue(new Money(800).isGreaterThan(new Money(500)));
        assertFalse(new Money(800).isGreaterThan(new Money(800)));
    }

    @Test
    void isNegativeIsFalseForZero() {
        assertTrue(new Money(-500).isNegative());
        assertFalse(new Money(0).isNegative());
    }

    @Test
    void percentageRoundsHalfUp() {
        assertEquals(new Money(20), new Money(1000).percentage(200)); // exactly 20
        assertEquals(new Money(20), new Money(1024).percentage(200)); // 20.48 goes down
        assertEquals(new Money(21), new Money(1025).percentage(200)); // 20.50 goes up
        assertEquals(new Money(21), new Money(1033).percentage(200)); // 20.66 goes up
    }
}
