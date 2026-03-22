public class DeliveryServiceFactory {
    public static IInternalDeliveryService getService(String type) {
        switch (type.toLowerCase()) {
            case "internal":
                return new InternalDeliveryService();
            case "a":
                return new LogisticsAdapterA(new ExternalLogisticsServiceA());
            case "b":
                return new LogisticsAdapterB(new ExternalLogisticsServiceB());
            case "c":
                return new LogisticsAdapterC(new ExternalLogisticsServiceC());
            default:
                throw new IllegalArgumentException("Неизвестный тип службы доставки: " + type);
        }
    }
}
