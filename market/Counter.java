public class Counter {
    private volatile int unsafeCount;
    private int safeCount;

    public void incrementUnsafe() {
        int current = unsafeCount;
        Thread.yield();
        unsafeCount = current + 1;
    }

    public synchronized void incrementSafe() {
        safeCount++;
    }

    public int getUnsafeCount() {
        return unsafeCount;
    }

    public synchronized int getSafeCount() {
        return safeCount;
    }
}
