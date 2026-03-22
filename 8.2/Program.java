public class Program {
    public static void main(String[] args) {
        IInternalDeliveryService service1 = DeliveryServiceFactory.getService("internal");
        service1.deliverOrder("101");
        System.out.println(service1.getDeliveryStatus("101"));
        System.out.println("Стоимость: " + service1.calculateDeliveryCost("101"));

        System.out.println("\n---\n");

        IInternalDeliveryService service2 = DeliveryServiceFactory.getService("a");
        service2.deliverOrder("202");
        System.out.println(service2.getDeliveryStatus("202"));
        System.out.println("Стоимость: " + service2.calculateDeliveryCost("202"));

        System.out.println("\n---\n");

        IInternalDeliveryService service3 = DeliveryServiceFactory.getService("b");
        service3.deliverOrder("303");
        System.out.println(service3.getDeliveryStatus("303"));
        System.out.println("Стоимость: " + service3.calculateDeliveryCost("303"));

        System.out.println("\n---\n");

        IInternalDeliveryService service4 = DeliveryServiceFactory.getService("c");
        service4.deliverOrder("404");
        System.out.println(service4.getDeliveryStatus("404"));
        System.out.println("Стоимость: " + service4.calculateDeliveryCost("404"));
    }
}
