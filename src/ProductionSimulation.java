public class ProductionSimulation {
    public static void main(String[] args) {
        ProductionLine line = new ProductionLine();
        line.start();

        try {
            Thread.sleep(30000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        line.stop();
    }
}