public class ExternalLogisticsServiceB {
    public void sendPackage(String packageInfo) {
        System.out.println("External B: отправка посылки " + packageInfo);
    }

    public String checkPackageStatus(String trackingCode) {
        return "External B: статус посылки " + trackingCode;
    }
}