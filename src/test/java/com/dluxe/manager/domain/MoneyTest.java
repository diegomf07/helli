package com.dluxe.manager.domain;

import com.dluxe.manager.domain.valueobject.Money;
import com.dluxe.manager.domain.valueobject.DomainException;
import java.math.BigDecimal;
import static com.dluxe.manager.TestSupport.assertEquals;
import static com.dluxe.manager.TestSupport.assertThrows;

public class MoneyTest {
    public void testAddsMoneyWithSameCurrency() {
        var left = Money.of("MXN", new BigDecimal("100.00"));
        var right = Money.of("MXN", new BigDecimal("250.50"));

        assertEquals("MXN 350.50", left.plus(right).toString());
    }

    public void testRejectsDifferentCurrencies() {
        var left = Money.of("MXN", new BigDecimal("100.00"));
        var right = Money.of("USD", new BigDecimal("1.00"));

        assertThrows(DomainException.class, () -> left.plus(right));
    }
}
