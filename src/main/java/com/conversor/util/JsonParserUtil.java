package com.conversor.util;

import com.conversor.model.ExchangeRates;
import com.google.gson.Gson;

public class JsonParserUtil {
    private static final Gson gson = new Gson();

    public static ExchangeRates parseRates(String json) {
        return gson.fromJson(json, ExchangeRates.class);
    }
}
