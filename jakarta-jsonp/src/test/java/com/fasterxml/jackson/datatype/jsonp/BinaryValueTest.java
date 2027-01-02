package com.fasterxml.jackson.datatype.jsonp;

import jakarta.json.JsonArray;
import jakarta.json.JsonObject;

import org.junit.jupiter.api.Test;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.util.TokenBuffer;

import static org.junit.jupiter.api.Assertions.assertEquals;

// Binary content, as from CBOR or Smile, is added as Base64 text
public class BinaryValueTest extends TestBase
{
    private final ObjectMapper MAPPER = newMapper();

    private final byte[] BYTES = new byte[] { 1, 2, 3 };

    @Test
    public void testBinaryInArray() throws Exception
    {
        try (TokenBuffer buffer = new TokenBuffer(MAPPER, false)) {
            buffer.writeStartArray();
            buffer.writeBinary(BYTES);
            buffer.writeEndArray();
            JsonArray array = MAPPER.readValue(buffer.asParser(), JsonArray.class);
            assertEquals("AQID", array.getString(0));
        }
    }

    @Test
    public void testBinaryInObject() throws Exception
    {
        try (TokenBuffer buffer = new TokenBuffer(MAPPER, false)) {
            buffer.writeStartObject();
            buffer.writeBinaryField("data", BYTES);
            buffer.writeEndObject();
            JsonObject object = MAPPER.readValue(buffer.asParser(), JsonObject.class);
            assertEquals("AQID", object.getString("data"));
        }
    }
}
