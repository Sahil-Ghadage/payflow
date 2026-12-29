package com.payflow.common.money;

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
}