public class Stock {
    String symbol;
    String compName;
    double currentPrice;

    public Stock(String sym, String name, double p) {
        this.symbol = sym;
        this.compName = name;
        this.currentPrice = p;
    }

    public String getSymbol() {
        return symbol;
    }

    public String getName() {
        return compName;
    }

    public double getPrice() {
        return currentPrice;
    }

    public void setPrice(double newPrice) {
        currentPrice = newPrice;
    }

    public String toString() {
        return compName + " (" + symbol + ") - $" + currentPrice;
    }
}
