import java.util.concurrent.*;

class PartA implements Runnable {
    private final int id;
    private final Semaphore semaphore;
    private final BlockingQueue<PartA> queue;
    private static int counter = 1;

    public PartA(Semaphore s, BlockingQueue<PartA> q) {
        this.id = counter++;
        this.semaphore = s;
        this.queue = q;
    }

    @Override
    public void run() {
        try {
            Thread.sleep(1000);
            queue.put(this);
            semaphore.release();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public int getId() { return id; }
}