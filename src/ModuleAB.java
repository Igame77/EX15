import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Semaphore;

class ModuleAB implements Runnable {
    private final int id;
    private final Semaphore semaphoreA;
    private final Semaphore semaphoreB;
    private final BlockingQueue<PartA> queueA;
    private final BlockingQueue<PartB> queueB;
    private final BlockingQueue<ModuleAB> moduleQueue;
    private static int counter = 1;

    public ModuleAB(Semaphore sa, Semaphore sb,
                    BlockingQueue<PartA> qa, BlockingQueue<PartB> qb,
                    BlockingQueue<ModuleAB> mq) {
        this.id = counter++;
        this.semaphoreA = sa;
        this.semaphoreB = sb;
        this.queueA = qa;
        this.queueB = qb;
        this.moduleQueue = mq;
    }

    @Override
    public void run() {
        try {
            semaphoreA.acquire();
            semaphoreB.acquire();

            PartA a = queueA.take();
            PartB b = queueB.take();

            Thread.sleep(500);

            moduleQueue.put(this);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public int getId() { return id; }
}