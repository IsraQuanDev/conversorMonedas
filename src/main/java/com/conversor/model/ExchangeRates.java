package com.conversor.model;

import java.util.Map;

public class ExchangeRates {
    private String result; // sometimes API returns a status field, opcional
    private String base_code;
    private Map<String, Double> conversion_rates;

    public String getBase_code() {
        return base_code;
    }

    public Map<String, Double> getConversion_rates() {
        return conversion_rates;
    }
}
