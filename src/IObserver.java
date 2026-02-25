public interface IObserver {
    void update(String stockSymbol, double oldPrice, double newPrice);
    String getName();
}