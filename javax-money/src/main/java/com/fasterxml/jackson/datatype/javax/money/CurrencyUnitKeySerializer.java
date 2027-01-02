package com.fasterxml.jackson.datatype.javax.money;

import java.io.IOException;

import javax.money.CurrencyUnit;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.ser.std.StdSerializer;

/**
 * Writes {@link CurrencyUnit} Map keys as currency codes: {@code toString()} of an
 * implementation need not give the code.
 */
final class CurrencyUnitKeySerializer extends StdSerializer<CurrencyUnit> {
    private static final long serialVersionUID = 1L;

    CurrencyUnitKeySerializer() {
        super(CurrencyUnit.class);
    }

    @Override
    public void serialize(final CurrencyUnit value, final JsonGenerator generator,
            final SerializerProvider serializers) throws IOException {
        generator.writeFieldName(value.getCurrencyCode());
    }
}
