public class LogisticsAdapterA implements IInternalDeliveryService {
    private ExternalLogisticsServiceA externalService;

    public LogisticsAdapterA(ExternalLogisticsServiceA service) {
        this.externalService = service;
    }

    @Override
    public void deliverOrder(String orderId) {
        try {
            externalService.shipItem(Integer.parseInt(orderId));
        } catch (Exception e) {
            System.err.println("Ошибка доставки через A: " + e.getMessage());
        }
    }

    @Override
    public String getDeliveryStatus(String orderId) {
        return externalService.trackShipment(Integer.parseInt(orderId));
    }

    @Override
    public double calculateDeliveryCost(String orderId) {
        return 1000.0;
    }
}