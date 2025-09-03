package com.github.viniciuscok.validabrazil;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class CnpjUtilsTest {

    @Test
    public void shouldReturnTrueForValidCNPJ() {
        // Valid CNPJ from Receita Federal
        assertTrue(CnpjUtils.isValidCNPJ("33445566000199"));
    }

    @Test
    public void shouldReturnFalseForInvalidCNPJ() {
        // Invalid CNPJ (valid format but wrong check digits)
        assertFalse(CnpjUtils.isValidCNPJ("11222333000181"));
    }

    @Test
    public void shouldReturnFalseForCNPJWithAllSameDigits() {
        // All digits are the same
        assertFalse(CnpjUtils.isValidCNPJ("11111111111111"));
        assertFalse(CnpjUtils.isValidCNPJ("22222222222222"));
    }

    @Test
    public void shouldReturnFalseForNullCNPJ() {
        assertFalse(CnpjUtils.isValidCNPJ(null));
    }

    @Test
    public void shouldReturnFalseForEmptyCNPJ() {
        assertFalse(CnpjUtils.isValidCNPJ(""));
    }

    @Test
    public void shouldReturnFalseForCNPJWithWrongLength() {
        // Less than 14 digits
        assertFalse(CnpjUtils.isValidCNPJ("1234567890123"));
        // More than 14 digits
        assertFalse(CnpjUtils.isValidCNPJ("123456789012345"));
        // Non-numeric characters
        assertFalse(CnpjUtils.isValidCNPJ("12.345.678/0001-95"));
    }

    @Test
    public void shouldReturnTrueForOtherValidCNPJ() {
        // Another valid CNPJ
        assertTrue(CnpjUtils.isValidCNPJ("11444777000161"));
    }
}
