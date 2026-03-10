package com.daniela.conversor;

import com.daniela.conversor.model.CurrencyConversionResponse;
import com.daniela.conversor.service.ExchangeRateService;
import com.daniela.conversor.util.EnvLoader;

import java.text.DecimalFormat;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {

    private static final DecimalFormat DF = new DecimalFormat("#,##0.00");

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ExchangeRateService exchangeRateService = new ExchangeRateService(EnvLoader.getApiKey());

        Map<Integer, String[]> options = new LinkedHashMap<>();
        options.put(1, new String[]{"USD", "MXN", "Dólar => Peso mexicano"});
        options.put(2, new String[]{"MXN", "USD", "Peso mexicano => Dólar"});
        options.put(3, new String[]{"USD", "EUR", "Dólar => Euro"});
        options.put(4, new String[]{"EUR", "USD", "Euro => Dólar"});
        options.put(5, new String[]{"USD", "GBP", "Dólar => Libra esterlina"});
        options.put(6, new String[]{"GBP", "USD", "Libra esterlina => Dólar"});
        options.put(7, new String[]{"USD", "JPY", "Dólar => Yen japonés"});
        options.put(8, new String[]{"JPY", "USD", "Yen japonés => Dólar"});
        options.put(9, new String[]{"USD", "KRW", "Dólar => Won surcoreano"});
        options.put(10, new String[]{"KRW", "USD", "Won surcoreano => Dólar"});
        options.put(11, new String[]{"EUR", "MXN", "Euro => Peso mexicano"});
        options.put(12, new String[]{"MXN", "EUR", "Peso mexicano => Euro"});

        int option;
        do {
            showMenu(options);
            option = readInt(scanner);

            if (option == 13) {
                System.out.println("Gracias por usar el conversor.");
                break;
            }

            String[] selected = options.get(option);
            if (selected == null) {
                System.out.println("Opción no válida. Intenta de nuevo.\n");
                continue;
            }

            System.out.print("Ingresa el monto a convertir: ");
            double amount = readDouble(scanner);

            try {
                CurrencyConversionResponse response = exchangeRateService.convert(selected[0], selected[1], amount);
                System.out.println();
                System.out.println("Conversión realizada correctamente");
                System.out.println("Par: " + response.getBaseCode() + " -> " + response.getTargetCode());
                System.out.println("Tasa: " + DF.format(response.getConversionRate()));
                System.out.println("Resultado: " + DF.format(response.getConversionResult()) + " " + response.getTargetCode());
                System.out.println();
            } catch (Exception e) {
                System.out.println("No fue posible realizar la conversión: " + e.getMessage());
                System.out.println();
            }
        } while (true);
    }

    private static void showMenu(Map<Integer, String[]> options) {
        System.out.println("****************************************************");
        System.out.println("Sea bienvenido/a al Conversor de Moneda =]");
        System.out.println();
        for (Map.Entry<Integer, String[]> entry : options.entrySet()) {
            System.out.printf("%d) %s%n", entry.getKey(), entry.getValue()[2]);
        }
        System.out.println("13) Salir");
        System.out.println("****************************************************");
        System.out.print("Elija una opción válida: ");
    }

    private static int readInt(Scanner scanner) {
        while (!scanner.hasNextInt()) {
            System.out.print("Ingresa un número entero válido: ");
            scanner.next();
        }
        int value = scanner.nextInt();
        scanner.nextLine();
        return value;
    }

    private static double readDouble(Scanner scanner) {
        while (!scanner.hasNextDouble()) {
            System.out.print("Ingresa un monto numérico válido: ");
            scanner.next();
        }
        double value = scanner.nextDouble();
        scanner.nextLine();
        return value;
    }
}
