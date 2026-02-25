import java.util.*;
import java.util.concurrent.*;

public class StockExchange implements ISubject {

    private final Map<String, List<IObserver>> subscribers = new HashMap<>();
    private final Map<String, Double> stockPrices = new HashMap<>();
    private final ExecutorService executor = Executors.newCachedThreadPool();

    public void addStock(String symbol, double initialPrice) {
        stockPrices.put(symbol, initialPrice);
        subscribers.putIfAbsent(symbol, new ArrayList<>());
        System.out.println("[Биржа] Добавлена акция " + symbol + " по цене " + initialPrice + " $");
    }

    public void setPrice(String symbol, double newPrice) {
        if (!stockPrices.containsKey(symbol)) {
            System.out.println("[Биржа] Ошибка: акция не найдена " + symbol);
            return;
        }
        double oldPrice = stockPrices.get(symbol);
        stockPrices.put(symbol, newPrice);
        System.out.println("[Биржа] " + symbol + " цена изменилась: " + oldPrice + " -> " + newPrice + " $");
        notifyObservers(symbol, oldPrice, newPrice);
    }

    public void setPriceAsync(String symbol, double newPrice) {
        executor.submit(() -> setPrice(symbol, newPrice));
    }

    public double getPrice(String symbol) {
        return stockPrices.getOrDefault(symbol, 0.0);
    }

    @Override
    public void subscribe(IObserver observer, String stockSymbol) {
        subscribers.computeIfAbsent(stockSymbol, k -> new ArrayList<>());
        List<IObserver> list = subscribers.get(stockSymbol);
        if (!list.contains(observer)) {
            list.add(observer);
            System.out.println("[Биржа] " + observer.getName() + " подписался на " + stockSymbol);
        }
    }

    @Override
    public void unsubscribe(IObserver observer, String stockSymbol) {
        List<IObserver> list = subscribers.get(stockSymbol);
        if (list != null && list.remove(observer)) {
            System.out.println("[Биржа] " + observer.getName() + " отписался от " + stockSymbol);
        }
    }

    @Override
    public void notifyObservers(String stockSymbol, double oldPrice, double newPrice) {
        List<IObserver> list = subscribers.getOrDefault(stockSymbol, Collections.emptyList());
        for (IObserver o : new ArrayList<>(list)) {
            o.update(stockSymbol, oldPrice, newPrice);
        }
    }

    public void printSubscriberReport() {
        System.out.println("\nОтчёт по подписчикам:");
        for (Map.Entry<String, List<IObserver>> entry : subscribers.entrySet()) {
            System.out.println("  " + entry.getKey() + " (" + entry.getValue().size() + " подписчиков):");
            for (IObserver o : entry.getValue()) {
                System.out.println("    " + o.getName());
            }
        }
    }

    public void shutdown() {
        executor.shutdown();
    }
}