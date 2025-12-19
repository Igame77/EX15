import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Semaphore;

class PartC implements Runnable {
    private final int id;
    private final Semaphore semaphore;
    private final BlockingQueue<PartC> queue;
    private static int counter = 1;

    public PartC(Semaphore s, BlockingQueue<PartC> q) {
        this.id = counter++;
        this.semaphore = s;
        this.queue = q;
    }

    @Override
    public void run() {
        try {
            Thread.sleep(3000);
            queue.put(this);
            semaphore.release();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public int getId() { return id; }
}