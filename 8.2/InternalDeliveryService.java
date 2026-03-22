public class InternalDeliveryService implements IInternalDeliveryService {
    @Override
    public void deliverOrder(String orderId) {
        System.out.println("Внутренняя доставка заказа: " + orderId);
    }

    @Override
    public String getDeliveryStatus(String orderId) {
        return "Заказ " + orderId + " доставлен внутренней службой.";
    }

    @Override
    public double calculateDeliveryCost(String orderId) {
        return 500.0;
    }
}
