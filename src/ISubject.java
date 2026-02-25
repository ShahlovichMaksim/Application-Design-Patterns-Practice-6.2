public interface ISubject {
    void subscribe(IObserver observer, String stockSymbol);
    void unsubscribe(IObserver observer, String stockSymbol);
    void notifyObservers(String stockSymbol, double oldPrice, double newPrice);
}