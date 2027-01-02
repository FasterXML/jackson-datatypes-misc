package com.fasterxml.jackson.datatype.jodamoney;

import java.io.IOException;

import org.joda.money.CurrencyUnit;

import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.KeyDeserializer;

/**
 * Reads {@link CurrencyUnit} Map keys: currency codes, such as {@code EUR}.
 *
 * @since 2.24
 */
public class CurrencyUnitKeyDeserializer extends KeyDeserializer
{
    @Override
    public Object deserializeKey(String key, DeserializationContext ctxt)
        throws IOException
    {
        try {
            return CurrencyUnit.of(key);
        } catch (RuntimeException e) {
            return ctxt.handleWeirdKey(CurrencyUnit.class, key, "%s", e.getMessage());
        }
    }
}
