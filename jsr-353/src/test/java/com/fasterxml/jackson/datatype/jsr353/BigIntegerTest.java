package com.fasterxml.jackson.datatype.jsr353;

import org.junit.jupiter.api.Test;

import javax.json.JsonValue;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.json.JsonMapper;

import static org.junit.jupiter.api.Assertions.assertEquals;

// Integers outside of `long` range must not be truncated
public class BigIntegerTest
{
    private final ObjectMapper MAPPER = JsonMapper.builder()
            .addModule(new JSR353Module())
            .build();

    @Test
    public void bigIntegerRoundTrip() throws Exception
    {
        String json = "[9223372036854775807,-9223372036854775808,9223372036854775808,"
                + "-9223372036854775809,123456789012345678901234567890]";
        assertEquals(json, MAPPER.writeValueAsString(MAPPER.readValue(json, JsonValue.class)));
    }
}
