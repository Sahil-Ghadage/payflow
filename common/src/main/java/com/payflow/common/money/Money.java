package com.payflow.common.money;

import java.math.BigDecimal;
import java.math.RoundingMode;

public record Money(long paise) {

    public Money plus(Money other) {
        return new Money(Math.addExact(paise, other.paise()));
    }

    public Money minus(Money other) {
        return new Money(Math.subtractExact(this.paise(), other.paise()));
    }

    public boolean isGreaterThan(Money other) {
        return paise() > other.paise();
    }

    public boolean isNegative() {
        return this.paise < 0;
    }

    public Money percentage(int basisPoints) {
        long fee = BigDecimal.valueOf(paise)
                .multiply(BigDecimal.valueOf(basisPoints))
                .divide(BigDecimal.valueOf(10_000), 0, RoundingMode.HALF_UP)
                .longValueExact();
        return new Money(fee);
    }
}