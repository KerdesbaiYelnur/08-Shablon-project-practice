public class ExternalLogisticsServiceC {
    public void initiateDelivery(String code, double weight) {
        System.out.println("External C: доставка " + code + " вес " + weight);
    }

    public String queryDelivery(String code) {
        return "External C: статус доставки " + code;
    }
}