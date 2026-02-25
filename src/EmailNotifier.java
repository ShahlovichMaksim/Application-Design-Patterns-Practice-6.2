public class EmailNotifier implements IObserver {

    private final String email;
    private final double alertPercent; // минимальный % изменения для уведомления

    public EmailNotifier(String email, double alertPercent) {
        this.email = email;
        this.alertPercent = alertPercent;
    }

    @Override
    public void update(String stockSymbol, double oldPrice, double newPrice) {
        double changePercent = Math.abs((newPrice - oldPrice) / oldPrice * 100);
        if (changePercent >= alertPercent) {
            System.out.printf("  Email - %s ОПОВЕЩЕНИЕ: %s изменилась на %.1f%% (%.2f → %.2f $)%n",
                    email, stockSymbol, changePercent, oldPrice, newPrice);
        }
        // иначе — изменение незначительное, письмо не отправляем
    }

    @Override
    public String getName() { return "Email:" + email; }
}