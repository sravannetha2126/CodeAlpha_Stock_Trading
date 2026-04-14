import java.util.Date;

public class Transaction {
    String type; 
    String ticker;
    int qty;
    double price;
    Date time;

    public Transaction(String t, String s, int q, double p) {
        type = t;
        ticker = s;
        qty = q;
        price = p;
        time = new Date(); 
    }

    public String toString() {
        double p = Math.round(price * 100.0) / 100.0;
        return "[" + time.toString() + "] " + type + " " + qty + " of " + ticker + " @ $" + p;
    }
}
