public class ParallelMonteCarloPi {
    private static final long ITERATIONS = 1_000_000_000L;

    public static void main(String[] args) throws InterruptedException {
        if (args.length != 1) {
            System.out.println("Usage: java ParallelMonteCarloPi <threads>");
            return;
        }

        int threadCount = Integer.parseInt(args[0]);
        long iterationsPerThread = ITERATIONS / threadCount;

        Worker[] workers = new Worker[threadCount];
        Thread[] threads = new Thread[threadCount];

        long startTime = System.nanoTime();

        for (int i = 0; i < threadCount; i++) {
            workers[i] = new Worker(iterationsPerThread);
            threads[i] = new Thread(workers[i]);
            threads[i].start();
        }

        long inside = 0;
        for (int i = 0; i < threadCount; i++) {
            threads[i].join();
            inside += workers[i].getInsideCount();
        }

        double pi = 4.0 * inside / ITERATIONS;

        long endTime = System.nanoTime();
        double durationMs = (endTime - startTime) / 1_000_000.0;

        System.out.printf("PI is %.5f%n", pi);
        System.out.println("THREADS " + threadCount);
        System.out.printf("ITERATIONS %,d%n", ITERATIONS);
        System.out.printf("TIME %.2fms%n", durationMs);
    }
}
