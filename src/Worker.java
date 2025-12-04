import java.util.concurrent.ThreadLocalRandom;

public class Worker implements Runnable {
    private long iterations;
    private long insideCount = 0;

    public Worker(long iterations) {
        this.iterations = iterations;
    }

    @Override
    public void run() {
        ThreadLocalRandom random = ThreadLocalRandom.current();

        long localInside = 0;
        for (long i = 0; i < iterations; i++) {
            double x = random.nextDouble();
            double y = random.nextDouble();

            if (x * x + y * y <= 1.0) {
                localInside++;
            }
        }

        insideCount = localInside;
    }

    public long getInsideCount() {
        return insideCount;
    }
}
