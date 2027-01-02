package com.fasterxml.jackson.datatype.jodamoney;

import org.joda.money.Money;
import org.junit.jupiter.api.Test;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.exc.MismatchedInputException;
import com.fasterxml.jackson.databind.json.JsonMapper;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class InvalidMoneyInputTest extends ModuleTestBase
{
    private final ObjectMapper MAPPER = mapperWithModule();

    @Test
    public void tooManyDecimals() throws Exception
    {
        _verifyFailure(MAPPER, "{\"amount\":1.234,\"currency\":\"USD\"}",
                "Invalid `Money` amount 1.234 for currency USD");
    }

    @Test
    public void fractionOfMinorUnit() throws Exception
    {
        ObjectMapper mapper = JsonMapper.builder()
                .addModule(new JodaMoneyModule()
                        .withAmountRepresentation(AmountRepresentation.MINOR_CURRENCY_UNIT))
                .build();
        _verifyFailure(mapper, "{\"amount\":1.5,\"currency\":\"USD\"}",
                "Invalid `Money` amount 1.5 for currency USD");
    }

    @Test
    public void notAnObject() throws Exception
    {
        _verifyFailure(MAPPER, "\"USD 5\"", "from String value");
        _verifyFailure(MAPPER, "[1]", "from Array value");
    }

    private void _verifyFailure(ObjectMapper mapper, String json, String expected)
    {
        MismatchedInputException e = assertThrows(MismatchedInputException.class,
                () -> mapper.readValue(json, Money.class));
        assertTrue(e.getMessage().contains(expected), e.getMessage());
    }
}
