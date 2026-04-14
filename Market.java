import java.util.ArrayList;
import java.util.Random;

public class Market {
    ArrayList<Stock> stocks;
    Random rnd;

    public Market() {
        stocks = new ArrayList<>();
        rnd = new Random();
        
        // setup some initial stocks
        stocks.add(new Stock("AAPL", "Apple", 150.0));
        stocks.add(new Stock("GOOGL", "Regex Corp", 2800.0));
        stocks.add(new Stock("AMZN", "Amazon", 3400.0));
        stocks.add(new Stock("TSLA", "Tesla", 700.0));
        stocks.add(new Stock("MSFT", "MicroHard", 300.0));
    }

    public String getMarketString() {
        String res = "== Stock Market ==\n";
        for (int i = 0; i < stocks.size(); i++) {
            double rndPrice = Math.round(stocks.get(i).getPrice() * 100.0) / 100.0;
            res += (i + 1) + ") " + stocks.get(i).getName() + " ["+ stocks.get(i).getSymbol() +"] : $" + rndPrice + "\n";
        }
        res += "==================\n";
        return res; // return string to UI
    }

    public Stock getStockByIndex(int i) {
        if (i >= 0 && i < stocks.size()) {
            return stocks.get(i);
        }
        return null;
    }

    // moves prices up or down a bit
    public String simulateTime() {
        for (int i = 0; i < stocks.size(); i++) {
            Stock s = stocks.get(i);
            double change = (rnd.nextDouble() * 0.1) - 0.05; // -5% to +5%
            double updated = s.getPrice() * (1 + change);
            if(updated < 1.0) {
                updated = 1.0; 
            }
            s.setPrice(updated); 
        }
        return "Time passed... Market changed!";
    }
}
