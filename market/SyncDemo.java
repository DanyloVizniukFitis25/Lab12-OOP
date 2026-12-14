import java.util.List;
import java.util.stream.IntStream;

public class SyncDemo {
    public void run(int threadCount, int iterations) throws InterruptedException {
        Counter counter = new Counter();

        execute(threadCount, iterations, counter::incrementUnsafe);
        execute(threadCount, iterations, counter::incrementSafe);

        int expected = threadCount * iterations;
        System.out.println("Очікуване значення:  " + expected);
        System.out.println("Без синхронізації:   " + counter.getUnsafeCount());
        System.out.println("Із synchronized:     " + counter.getSafeCount());
    }

    private void execute(int threadCount, int iterations, Runnable action) throws InterruptedException {
        List<Thread> threads = IntStream.range(0, threadCount)
                .mapToObj(i -> new Thread(() -> {
                    for (int j = 0; j < iterations; j++) {
                        action.run();
                    }
                }))
                .toList();

        threads.forEach(Thread::start);

        for (Thread thread : threads) {
            thread.join();
        }
    }
}
