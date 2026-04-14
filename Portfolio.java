import java.util.HashMap;

public class Portfolio {
    HashMap<Stock, Integer> myStocks;

    public Portfolio() {
        myStocks = new HashMap<>();
    }

    public void addStock(Stock s, int amount) {
        if(myStocks.containsKey(s)) {
            myStocks.put(s, myStocks.get(s) + amount);
        } else {
            myStocks.put(s, amount);
        }
    }

    public void removeStock(Stock s, int amount) {
        int current = 0;
        if(myStocks.containsKey(s)) {
            current = myStocks.get(s);
        }
        
        if (current >= amount) {
            myStocks.put(s, current - amount);
            if (myStocks.get(s) == 0) {
                myStocks.remove(s);
            }
        }
    }

    public int getSharesOwned(Stock s) {
        if(myStocks.containsKey(s)) return myStocks.get(s);
        return 0;
    }

    public double getTotalValue() {
        double sum = 0;
        for (Stock stock : myStocks.keySet()) {
            sum += stock.getPrice() * myStocks.get(stock);
        }
        return sum;
    }

    public String getPortfolioString() {
        if (myStocks.isEmpty()) {
            return "You don't own any stocks right now.\n";
        }
        String res = "--- Your Portfolio ---\n";
        for (Stock stock : myStocks.keySet()) {
            int amount = myStocks.get(stock);
            double val = amount * stock.getPrice();
            double rounded = Math.round(val * 100.0) / 100.0;
            res += "- " + stock.getSymbol() + ": " + amount + " shares (worth $" + rounded + ")\n";
        }
        double totalRound = Math.round(getTotalValue() * 100.0) / 100.0;
        res += "Total value: $" + totalRound + "\n";
        return res;
    }
}
