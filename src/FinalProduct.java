import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Semaphore;

class FinalProduct implements Runnable {
    private final int id;
    private final Semaphore semaphoreModule;
    private final Semaphore semaphoreC;
    private final BlockingQueue<ModuleAB> moduleQueue;
    private final BlockingQueue<PartC> queueC;
    private static int counter = 1;

    public FinalProduct(Semaphore sm, Semaphore sc,
                        BlockingQueue<ModuleAB> mq, BlockingQueue<PartC> qc) {
        this.id = counter++;
        this.semaphoreModule = sm;
        this.semaphoreC = sc;
        this.moduleQueue = mq;
        this.queueC = qc;
    }

    @Override
    public void run() {
        try {
            semaphoreModule.acquire();
            semaphoreC.acquire();

            ModuleAB module = moduleQueue.take();
            PartC c = queueC.take();

            Thread.sleep(1000);

            System.out.println("Изделие " + id + " собрано");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}