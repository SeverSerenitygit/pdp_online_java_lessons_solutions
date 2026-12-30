package Lesson6;

import java.math.BigDecimal;
import java.util.Locale;

public class ExchangeCurrency {
    public static String usdToCurrency(BigDecimal amount, String currency) {
        BigDecimal result;
        String currencyLC = currency.toLowerCase();
        BigDecimal eur = new BigDecimal("0.95");
        BigDecimal uzs = new BigDecimal("12000");

        if (currencyLC.equals("uzs")) {
            result = amount.multiply(uzs);
            return """
                    USD to UZS conversion
                    given %s in UZS: %s
                    """.formatted(amount, result);

        } else if (currencyLC.equals("eur")) {
            result = amount.multiply(eur);
                return """
                        USD to EUR conversion
                        given %s in EUR: %s
                        """.formatted(amount, result);
        } else {
            return """
                    Unknown currency!
                    Please provide one of the options to exchange:
                    USD -> UZS
                    USD -> EUR
                    """;
        }
    }

    public static void main(String[] args) {
        BigDecimal amount = BigDecimal.valueOf(75);
        String result = ExchangeCurrency.usdToCurrency(amount, "uzs");
        System.out.println(result);
    }
}
