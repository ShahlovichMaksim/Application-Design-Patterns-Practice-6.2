public class Main {

    public static void main(String[] args) throws InterruptedException {

        StockExchange exchange = new StockExchange();

        exchange.addStock("AAPL", 180.00);
        exchange.addStock("TSLA", 250.00);
        exchange.addStock("GOOG", 130.00);

        Trader alice       = new Trader("Alice", 100.0);
        Trader bob         = new Trader("Bob", 200.0);
        TradingRobot robot = new TradingRobot("Alpha", 170.0, 200.0);
        EmailNotifier email = new EmailNotifier("admin@gmail.com", 5.0);

        System.out.println("\nПодписки:");
        exchange.subscribe(alice, "AAPL");
        exchange.subscribe(alice, "TSLA");
        exchange.subscribe(bob,   "AAPL");
        exchange.subscribe(robot, "AAPL");
        exchange.subscribe(email, "AAPL");
        exchange.subscribe(email, "TSLA");
        exchange.subscribe(email, "GOOG");

        System.out.println("\nСобытие 1: AAPL плохой финансовый отчёт");
        exchange.setPrice("AAPL", 165.00);

        System.out.println("\nСобытие 2: AAPL частичное восстановление");
        exchange.setPrice("AAPL", 172.00);

        System.out.println("\nСобытие 3: AAPL слух о крупной сделке");
        exchange.setPrice("AAPL", 205.00);

        System.out.println("\nСобытие 4: TSLA выход нового продукта");
        exchange.setPrice("TSLA", 275.00);

        System.out.println("\nBob отписывается от AAPL и подписывается на GOOG");
        exchange.unsubscribe(bob, "AAPL");
        exchange.subscribe(bob, "GOOG");

        System.out.println("\nСобытие 5: GOOG повышение дивидендов");
        exchange.setPrice("GOOG", 145.00);

        System.out.println("\nАсинхронные обновления:");
        exchange.setPriceAsync("AAPL", 198.00);
        exchange.setPriceAsync("TSLA", 260.00);
        exchange.setPriceAsync("GOOG", 148.00);

        Thread.sleep(500);

        exchange.printSubscriberReport();
        alice.printStats();

        exchange.shutdown();
    }
}