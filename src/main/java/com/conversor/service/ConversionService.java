package com.conversor.service;

import com.conversor.model.ExchangeRates;

import java.util.Map;

public class ConversionService {

    /**
     * Convierte amount desde fromCurrency a toCurrency usando las tasas provistas (conversion_rates),
     * donde las tasas están expresadas como "unidad de moneda X por 1 unidad de base" (ej: ARS por USD).
     *
     * Fórmula general: result = amount / rateFrom * rateTo
     */
    public double convertir(String fromCurrency, String toCurrency, double amount, ExchangeRates rates) {
        Map<String, Double> mapa = rates.getConversion_rates();

        if (!mapa.containsKey(fromCurrency) || !mapa.containsKey(toCurrency)) {
            throw new IllegalArgumentException("Código de moneda no soportado: " + fromCurrency + " o " + toCurrency);
        }

        double rateFrom = mapa.get(fromCurrency);
        double rateTo = mapa.get(toCurrency);

        // Si la tasa es 0 (defensivo)
        if (rateFrom == 0 || rateTo == 0) {
            throw new ArithmeticException("Tasa inválida (0) para convertir.");
        }

        return amount / rateFrom * rateTo;
    }
}
