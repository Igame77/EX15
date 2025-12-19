import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Semaphore;

class PartB implements Runnable {
    private final int id;
    private final Semaphore semaphore;
    private final BlockingQueue<PartB> queue;
    private static int counter = 1;

    public PartB(Semaphore s, BlockingQueue<PartB> q) {
        this.id = counter++;
        this.semaphore = s;
        this.queue = q;
    }

    @Override
    public void run() {
        try {
            Thread.sleep(2000);
            queue.put(this);
            semaphore.release();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public int getId() { return id; }
}