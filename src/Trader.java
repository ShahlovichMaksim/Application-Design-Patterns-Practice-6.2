import java.util.HashMap;
import java.util.Map;

public class Trader implements IObserver {

    private final String name;
    private double priceThreshold;
    private final Map<String, Integer> notificationCount = new HashMap<>();

    public Trader(String name, double priceThreshold) {
        this.name = name;
        this.priceThreshold = priceThreshold;
    }

    @Override
    public void update(String stockSymbol, double oldPrice, double newPrice) {
        if (newPrice < priceThreshold) {
            System.out.println("[" + name + "] " + stockSymbol + ": цена " + newPrice + " ниже порога " + priceThreshold + ", пропущено");
            return;
        }
        notificationCount.merge(stockSymbol, 1, Integer::sum);
        String direction = newPrice >= oldPrice ? "выросла" : "упала";
        System.out.println("[" + name + "] " + stockSymbol + " " + direction + ": " + oldPrice + " до " + newPrice + " $");
    }

    @Override
    public String getName() {
        return "Трейдер " + name;
    }

    public void setThreshold(double priceThreshold) {
        this.priceThreshold = priceThreshold;
    }

    public void printStats() {
        System.out.println("[" + name + "] Статистика уведомлений: " + notificationCount);
    }
}