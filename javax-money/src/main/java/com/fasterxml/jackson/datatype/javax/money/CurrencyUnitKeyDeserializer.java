package com.fasterxml.jackson.datatype.javax.money;

import java.io.IOException;

import javax.money.CurrencyUnit;
import javax.money.Monetary;
import javax.money.UnknownCurrencyException;

import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.KeyDeserializer;

/**
 * Reads {@link CurrencyUnit} Map keys: currency codes, such as {@code EUR}.
 */
final class CurrencyUnitKeyDeserializer extends KeyDeserializer {
    @Override
    public Object deserializeKey(final String key, final DeserializationContext context)
            throws IOException {
        try {
            return Monetary.getCurrency(key);
        } catch (UnknownCurrencyException e) {
            return context.handleWeirdKey(CurrencyUnit.class, key, "not a valid currency code");
        }
    }
}
