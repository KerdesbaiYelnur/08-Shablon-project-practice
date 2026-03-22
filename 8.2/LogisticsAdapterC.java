public class LogisticsAdapterC implements IInternalDeliveryService {
    private ExternalLogisticsServiceC externalService;

    public LogisticsAdapterC(ExternalLogisticsServiceC service) {
        this.externalService = service;
    }

    @Override
    public void deliverOrder(String orderId) {
        externalService.initiateDelivery(orderId, 10.5);
    }

    @Override
    public String getDeliveryStatus(String orderId) {
        return externalService.queryDelivery(orderId);
    }

    @Override
    public double calculateDeliveryCost(String orderId) {
        return 1200.0;
    }
}