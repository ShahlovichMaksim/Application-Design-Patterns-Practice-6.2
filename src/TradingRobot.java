public class TradingRobot implements IObserver {

    private final String name;
    private final double buyThreshold;
    private final double sellThreshold;
    private int holdings = 0;

    public TradingRobot(String name, double buyThreshold, double sellThreshold) {
        this.name = name;
        this.buyThreshold = buyThreshold;
        this.sellThreshold = sellThreshold;
    }

    @Override
    public void update(String stockSymbol, double oldPrice, double newPrice) {
        if (newPrice <= buyThreshold) {
            holdings += 10;
            System.out.println("[Робот " + name + "] ПОКУПКА " + stockSymbol + " x10 по " + newPrice + " $, в портфеле: " + holdings + " шт.");
        } else if (newPrice >= sellThreshold && holdings > 0) {
            int sold = holdings;
            double profit = (newPrice - buyThreshold) * sold;
            holdings = 0;
            System.out.println("[Робот " + name + "] ПРОДАЖА " + stockSymbol + " x" + sold + " по " + newPrice + " $, прибыль: " + profit + " $");
        } else {
            System.out.println("[Робот " + name + "] " + stockSymbol + ": " + newPrice + " $ условие не выполнено, держим");
        }
    }

    @Override
    public String getName() {
        return "Робот " + name;
    }

    public int getHoldings() {
        return holdings;
    }
}