import java.util.ArrayList;

public class User {
    String username;
    double cash;
    Portfolio port;
    ArrayList<Transaction> history;

    public User(String n, double startMoney) {
        username = n;
        cash = startMoney;
        port = new Portfolio();
        history = new ArrayList<>();
    }

    public String getName() {
        return username;
    }

    public double getCash() {
        return cash;
    }

    public Portfolio getPort() {
        return port;
    }
    
    public String addCash(double amt) {
        if (amt > 0) {
            cash += amt;
            double rndAmt = Math.round(cash * 100.0) / 100.0;
            return "Added money. New balance: $" + rndAmt;
        }
        return "Bad amount.";
    }

    public String buyStock(Stock s, int q) {
        double cost = s.getPrice() * q;
        if (cash >= cost) {
            cash -= cost;
            port.addStock(s, q);
            history.add(new Transaction("BUY", s.getSymbol(), q, s.getPrice()));
            double rounded = Math.round(cost * 100.0) / 100.0;
            return "Bought " + q + " shares of " + s.getSymbol() + " for $" + rounded;
        } else {
            return "Not enough cash to buy " + q + " shares!";
        }
    }

    public String sellStock(Stock s, int q) {
        if (port.getSharesOwned(s) >= q) {
            double moneyMade = s.getPrice() * q;
            cash += moneyMade;
            port.removeStock(s, q);
            history.add(new Transaction("SELL", s.getSymbol(), q, s.getPrice()));
            double rounded = Math.round(moneyMade * 100.0) / 100.0;
            return "Sold " + q + " shares of " + s.getSymbol() + " for $" + rounded;
        } else {
            return "Can't sell " + q + ". You only have " + port.getSharesOwned(s);
        }
    }

    public String getHistoryString() {
        if (history.size() == 0) {
            return "No trades yet.\n";
        }
        String res = "Past Trades:\n";
        for(int i=0; i<history.size(); i++) {
            res += history.get(i).toString() + "\n";
        }
        return res;
    }
}
