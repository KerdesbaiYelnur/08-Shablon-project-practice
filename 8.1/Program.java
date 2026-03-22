public class Program {
    public static void main(String[] args) {
        IReport salesReport = new SalesReport();
        salesReport = new DateFilterDecorator(salesReport, "2024-01-01", "2024-12-31");
        salesReport = new SortingDecorator(salesReport, "Сумма продажи");
        salesReport = new SalesAmountFilterDecorator(salesReport, 10000);
        salesReport = new CsvExportDecorator(salesReport);

        System.out.println(salesReport.generate());

        System.out.println("\n---\n");

        IReport userReport = new UserReport();
        userReport = new UserFilterDecorator(userReport, "Активные пользователи");
        userReport = new PdfExportDecorator(userReport);

        System.out.println(userReport.generate());
    }
}
