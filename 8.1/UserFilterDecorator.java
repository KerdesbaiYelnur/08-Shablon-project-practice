public class UserFilterDecorator extends ReportDecorator {
    private String criteria;

    public UserFilterDecorator(IReport report, String criteria) {
        super(report);
        this.criteria = criteria;
    }

    @Override
    public String generate() {
        return super.generate() + "\nФильтрация пользователей по критерию: " + criteria;
    }
}
