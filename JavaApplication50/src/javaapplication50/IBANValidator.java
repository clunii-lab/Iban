/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication50;

/**
 *
 * @author jony
 */
/**
 * Valida números IBAN españoles según el estándar ISO 13616.
 * <p>
 * Un IBAN español tiene 24 caracteres: el código de país {@code ES}, dos
 * dígitos de control y 20 dígitos de la cuenta (entidad, oficina, dígitos
 * de control nacionales y número de cuenta). La validación comprueba el
 * formato, la longitud y los dígitos de control mediante el algoritmo
 * módulo 97. Esta clase no interactúa con el usuario; solo contiene la
 * lógica de validación.
 * </p>
 */
public class IBANValidator {

    /** Código de país de España. */
    private static final String PAIS = "ES";

    /** Longitud total de un IBAN español. */
    private static final int LONGITUD = 24;

    /** Último mensaje de error generado por {@link #validar(String)}. */
    private String ultimoError = "";

    /**
     * Elimina espacios y guiones y convierte el texto a mayúsculas.
     *
     * @param iban cadena introducida por el usuario (puede ser {@code null})
     * @return IBAN normalizado, o cadena vacía si la entrada es {@code null}
     */
    public String normalizar(String iban) {
        if (iban == null) {
            return "";
        }
        return iban.replaceAll("[\\s-]", "").toUpperCase();
    }

    /**
     * Comprueba si un IBAN español es válido. Si no lo es, el motivo queda
     * disponible en {@link #getUltimoError()}.
     *
     * @param ibanEntrada IBAN a validar, con o sin espacios
     * @return {@code true} si el formato, la longitud y los dígitos de
     *         control son correctos; {@code false} en caso contrario
     */
    public boolean validar(String ibanEntrada) {
        ultimoError = "";
        String iban = normalizar(ibanEntrada);

        if (iban.isEmpty()) {
            ultimoError = "El IBAN está vacío.";
            return false;
        }
        if (!iban.matches("[A-Z0-9]+")) {
            ultimoError = "Contiene caracteres no permitidos (solo letras y números).";
            return false;
        }
        if (!iban.startsWith(PAIS)) {
            ultimoError = "Un IBAN español debe empezar por \"ES\".";
            return false;
        }
        if (iban.length() != LONGITUD) {
            ultimoError = "Longitud incorrecta: se esperaban " + LONGITUD
                    + " caracteres y hay " + iban.length() + ".";
            return false;
        }
        if (!iban.substring(2).matches("[0-9]{22}")) {
            ultimoError = "Tras \"ES\" solo puede haber 22 dígitos (2 de control + 20 de cuenta).";
            return false;
        }
        if (!esChecksumCorrecto(iban)) {
            ultimoError = "Los dígitos de control no son correctos.";
            return false;
        }
        return true;
    }

    /**
     * Devuelve el motivo del último fallo de validación.
     *
     * @return mensaje de error, o cadena vacía si el último IBAN fue válido
     */
    public String getUltimoError() {
        return ultimoError;
    }

    /**
     * Aplica el algoritmo módulo 97: mueve los 4 primeros caracteres al
     * final, convierte las letras a números (E=14, S=28) y comprueba que
     * el resto de dividir entre 97 sea 1. El cálculo se hace dígito a
     * dígito para evitar desbordamientos.
     *
     * @param iban IBAN español normalizado y con formato ya comprobado
     * @return {@code true} si el resto del módulo 97 es 1
     */
    private boolean esChecksumCorrecto(String iban) {
        String reordenado = iban.substring(4) + iban.substring(0, 4);
        int resto = 0;
        for (char c : reordenado.toCharArray()) {
            String digitos = Integer.toString(Character.getNumericValue(c));
            for (char d : digitos.toCharArray()) {
                resto = (resto * 10 + (d - '0')) % 97;
            }
        }
        return resto == 1;
    }
}

