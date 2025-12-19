import java.util.concurrent.*;

class ProductionLine {
    private final ExecutorService executor;
    private final Semaphore semaphoreA;
    private final Semaphore semaphoreB;
    private final Semaphore semaphoreC;
    private final Semaphore semaphoreModule;
    private final BlockingQueue<PartA> queueA;
    private final BlockingQueue<PartB> queueB;
    private final BlockingQueue<PartC> queueC;
    private final BlockingQueue<ModuleAB> moduleQueue;
    private volatile boolean running;

    public ProductionLine() {
        executor = Executors.newFixedThreadPool(10);
        semaphoreA = new Semaphore(0);
        semaphoreB = new Semaphore(0);
        semaphoreC = new Semaphore(0);
        semaphoreModule = new Semaphore(0);
        queueA = new LinkedBlockingQueue<>();
        queueB = new LinkedBlockingQueue<>();
        queueC = new LinkedBlockingQueue<>();
        moduleQueue = new LinkedBlockingQueue<>();
        running = true;
    }

    public void start() {
        startPartAProduction();
        startPartBProduction();
        startPartCProduction();
        startModuleAssembly();
        startFinalAssembly();
    }

    private void startPartAProduction() {
        new Thread(() -> {
            while (running) {
                executor.submit(new PartA(semaphoreA, queueA));
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    break;
                }
            }
        }).start();
    }

    private void startPartBProduction() {
        new Thread(() -> {
            while (running) {
                executor.submit(new PartB(semaphoreB, queueB));
                try {
                    Thread.sleep(2000);
                } catch (InterruptedException e) {
                    break;
                }
            }
        }).start();
    }

    private void startPartCProduction() {
        new Thread(() -> {
            while (running) {
                executor.submit(new PartC(semaphoreC, queueC));
                try {
                    Thread.sleep(3000);
                } catch (InterruptedException e) {
                    break;
                }
            }
        }).start();
    }

    private void startModuleAssembly() {
        new Thread(() -> {
            while (running) {
                executor.submit(new ModuleAB(semaphoreA, semaphoreB, queueA, queueB, moduleQueue));
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    break;
                }
            }
        }).start();
    }

    private void startFinalAssembly() {
        new Thread(() -> {
            while (running) {
                executor.submit(new FinalProduct(semaphoreModule, semaphoreC, moduleQueue, queueC));
                try {
                    Thread.sleep(3000);
                } catch (InterruptedException e) {
                    break;
                }
            }
        }).start();
    }

    public void stop() {
        running = false;
        executor.shutdown();
        try {
            executor.awaitTermination(5, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            executor.shutdownNow();
        }
    }
}