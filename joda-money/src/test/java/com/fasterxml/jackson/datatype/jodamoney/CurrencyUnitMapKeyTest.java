package com.fasterxml.jackson.datatype.jodamoney;

import java.util.Collections;
import java.util.Map;

import org.joda.money.CurrencyUnit;

import org.junit.jupiter.api.Test;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.exc.InvalidFormatException;
import com.fasterxml.jackson.databind.json.JsonMapper;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class CurrencyUnitMapKeyTest
{
    private final ObjectMapper MAPPER = JsonMapper.builder()
            .addModule(new JodaMoneyModule())
            .build();

    private final TypeReference<Map<CurrencyUnit, Integer>> TYPE =
            new TypeReference<Map<CurrencyUnit, Integer>>() { };

    @Test
    public void roundTrip() throws Exception
    {
        Map<CurrencyUnit, Integer> value = Collections.singletonMap(CurrencyUnit.of("EUR"), 1);
        String json = MAPPER.writerFor(TYPE).writeValueAsString(value);
        assertEquals("{\"EUR\":1}", json);
        assertEquals(value, MAPPER.readValue(json, TYPE));
    }

    @Test
    public void unknownCode()
    {
        assertThrows(InvalidFormatException.class,
                () -> MAPPER.readValue("{\"NOPE\":1}", TYPE));
    }
}
