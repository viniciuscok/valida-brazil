package com.github.viniciuscok.validabrazil;

public class CpfUtils {

    public static boolean isValidCPF(String cpf) {
        if (cpf == null || !cpf.matches("\\d{11}")) return false;

        // Elimina CPFs com todos dígitos iguais (ex: 11111111111)
        if (cpf.chars().distinct().count() == 1) return false;

        try {
            int dig1 = calcDigit(cpf.substring(0, 9), 10);
            int dig2 = calcDigit(cpf.substring(0, 9) + dig1, 11);
            return cpf.equals(cpf.substring(0, 9) + dig1 + dig2);
        } catch (Exception e) {
            return false;
        }
    }

    private static int calcDigit(String str, int weight) {
        int sum = 0;
        for (char ch : str.toCharArray()) {
            sum += (ch - '0') * weight--;
        }
        int mod = 11 - (sum % 11);
        return (mod > 9) ? 0 : mod;
    }
}

