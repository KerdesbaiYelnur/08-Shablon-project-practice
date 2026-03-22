public class ExternalLogisticsServiceA {
    public void shipItem(int itemId) {
        System.out.println("External A: отправка товара " + itemId);
    }

    public String trackShipment(int shipmentId) {
        return "External A: статус отправки " + shipmentId;
    }
}