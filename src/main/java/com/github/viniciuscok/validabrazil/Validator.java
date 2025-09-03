package com.github.viniciuscok.validabrazil;

import java.util.regex.Pattern;

public class Validator {

    private static final Pattern CEP_PATTERN = Pattern.compile("\\d{5}-?\\d{3}");
    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$");
    private static final Pattern PHONE_PATTERN = Pattern.compile("^\\(?\\d{2}\\)?\\s?9?\\d{4}-?\\d{4}$");

    public static boolean isValidCPF(String cpf) {
        return CpfUtils.isValidCPF(cpf);
    }

    public static boolean isValidCNPJ(String cnpj) {
        return CnpjUtils.isValidCNPJ(cnpj);
    }

    public static boolean isValidCEP(String cep) {
        return cep != null && CEP_PATTERN.matcher(cep).matches();
    }

    public static boolean isValidEmail(String email) {
        return email != null && EMAIL_PATTERN.matcher(email).matches();
    }

    public static boolean isValidPhone(String phone) {
        return phone != null && PHONE_PATTERN.matcher(phone).matches();
    }
}
