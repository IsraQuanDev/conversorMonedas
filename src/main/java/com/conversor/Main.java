package com.conversor;

import com.conversor.model.ExchangeRates;
import com.conversor.service.ConversionService;
import com.conversor.service.ExchangeRateService;
import com.conversor.util.JsonParserUtil;

import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ExchangeRateService apiService = new ExchangeRateService();
        ConversionService conversionService = new ConversionService();

        System.out.println("💱 Bienvenido al Conversor de Monedas 💱");

        try {
            // Traemos las tasas usando USD como base (puedes cambiarla)
            String json = apiService.getRates("USD");
            ExchangeRates rates = JsonParserUtil.parseRates(json);

            boolean continuar = true;
            while (continuar) {
                System.out.println("\nElige la opción:");
                System.out.println("1) USD -> ARS (Peso argentino)");
                System.out.println("2) USD -> BRL (Real brasileño)");
                System.out.println("3) USD -> CLP (Peso chileno)");
                System.out.println("4) USD -> COP (Peso colombiano)");
                System.out.println("5) USD -> BOB (Boliviano)");
                System.out.println("6) Convertir entre monedas personalizadas");
                System.out.println("7) Salir");
                System.out.print("Opción: ");
                int opcion = -1;
                try {
                    opcion = Integer.parseInt(scanner.nextLine().trim());
                } catch (NumberFormatException ignored) {}

                if (opcion == 7) {
                    continuar = false;
                    System.out.println("Gracias por usar el conversor. ¡Hasta pronto!");
                    break;
                }

                try {
                    switch (opcion) {
                        case 1 -> convertir(scanner, conversionService, rates, "USD", "ARS");
                        case 2 -> convertir(scanner, conversionService, rates, "USD", "BRL");
                        case 3 -> convertir(scanner, conversionService, rates, "USD", "CLP");
                        case 4 -> convertir(scanner, conversionService, rates, "USD", "COP");
                        case 5 -> convertir(scanner, conversionService, rates, "USD", "BOB");
                        case 6 -> {
                            System.out.print("Moneda origen (ej: USD): ");
                            String from = scanner.nextLine().trim().toUpperCase();
                            System.out.print("Moneda destino (ej: ARS): ");
                            String to = scanner.nextLine().trim().toUpperCase();
                            convertir(scanner, conversionService, rates, from, to);
                        }
                        default -> System.out.println("Opción inválida. Intenta otra vez.");
                    }
                } catch (Exception e) {
                    System.out.println("Error durante la conversión: " + e.getMessage());
                }
            }

        } catch (IOException | InterruptedException e) {
            System.out.println("Error al obtener tasas de cambio: " + e.getMessage());
        } catch (IllegalStateException e) {
            System.out.println("Falta configurar API Key: " + e.getMessage());
            System.out.println("Configura EXCHANGE_API_KEY en variables de entorno o en Run Configuration (VM options).");
        }
    }

    private static void convertir(Scanner scanner, ConversionService conversionService, com.conversor.model.ExchangeRates rates,
                                  String from, String to) {
        System.out.print("Ingrese cantidad en " + from + ": ");
        double cantidad;
        try {
            cantidad = Double.parseDouble(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Cantidad inválida.");
            return;
        }
        double resultado = conversionService.convertir(from, to, cantidad, rates);
        System.out.printf("%.4f %s = %.4f %s%n", cantidad, from, resultado, to);
    }
}
