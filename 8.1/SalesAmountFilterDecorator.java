public class SalesAmountFilterDecorator extends ReportDecorator {
    private double minAmount;

    public SalesAmountFilterDecorator(IReport report, double minAmount) {
        super(report);
        this.minAmount = minAmount;
    }

    @Override
    public String generate() {
        return super.generate() + "\nФильтрация по сумме продаж: больше " + minAmount;
    }
}
