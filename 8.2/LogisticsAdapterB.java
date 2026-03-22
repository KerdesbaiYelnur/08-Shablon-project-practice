public class LogisticsAdapterB implements IInternalDeliveryService {
    private ExternalLogisticsServiceB externalService;

    public LogisticsAdapterB(ExternalLogisticsServiceB service) {
        this.externalService = service;
    }

    @Override
    public void deliverOrder(String orderId) {
        externalService.sendPackage("Package for order " + orderId);
    }

    @Override
    public String getDeliveryStatus(String orderId) {
        return externalService.checkPackageStatus(orderId);
    }

    @Override
    public double calculateDeliveryCost(String orderId) {
        return 750.0;
    }
}