import java.util.ArrayList;

public class CurrencyConverter {

    private ArrayList<Currency> currencies = new ArrayList<>();

    public CurrencyConverter() {
        currencies.add(new Currency("USD", "US Dollar", 1.0));
        currencies.add(new Currency("EUR", "Euro", 0.95));
        currencies.add(new Currency("GBP", "British Pound", 0.79));
        currencies.add(new Currency("BDT", "Bangladeshi Taka", 120.0));
        currencies.add(new Currency("JPY", "Japanese Yen", 150.0));
    }

    public ArrayList<Currency> getCurrencies() {
        return currencies;
    }
}