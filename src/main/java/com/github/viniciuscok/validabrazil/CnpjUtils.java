package com.github.viniciuscok.validabrazil;

public class CnpjUtils {

    public static boolean isValidCNPJ(String cnpj) {
        if (cnpj == null || !cnpj.matches("\\d{14}")) return false;

        // Elimina CNPJs com todos dígitos iguais (ex: 11111111111111)
        if (cnpj.chars().distinct().count() == 1) return false;

        try {
            int dig1 = calcDigit(cnpj.substring(0, 12), new int[]{5, 4, 3, 2, 9, 8, 7, 6, 5, 4, 3, 2});
            int dig2 = calcDigit(cnpj.substring(0, 12) + dig1, new int[]{6, 5, 4, 3, 2, 9, 8, 7, 6, 5, 4, 3, 2});
            return cnpj.equals(cnpj.substring(0, 12) + dig1 + dig2);
        } catch (Exception e) {
            return false;
        }
    }

    private static int calcDigit(String str, int[] weights) {
        int sum = 0;
        for (int i = 0; i < str.length(); i++) {
            sum += (str.charAt(i) - '0') * weights[i];
        }
        int mod = sum % 11;
        return (mod < 2) ? 0 : 11 - mod;
    }
}

