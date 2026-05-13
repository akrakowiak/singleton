import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class SingletonInheritanceTest {

    public static void main(String[] args) {
        testSameInstance();
        testSameInstanceWithChild();
        testMultithreading();
        testPerformance();
    }

    public static void testSameInstance() {
        System.out.println("Test: Sprawdzanie tej samej instancji...");
        SingletonInheritance instance1 = SingletonInheritance.getInstance();
        SingletonInheritance instance2 = SingletonInheritance.getInstance();

        if (instance1 == instance2) {
            System.out.println("Test passed: Instancje są identyczne.");
        } else {
            System.out.println("Test failed: Instancje są różne!");
        }
    }

    public static void testSameInstanceWithChild() {
        System.out.println("Test: Sprawdzanie tej samej instancji dla podklasy...");
        SingletonInheritance parentInstance = SingletonInheritance.getInstance();
        SingletonInheritance childInstance = ChildSingleton.getInstance();

        if (parentInstance == childInstance) {
            System.out.println("Test passed: Podklasa zwraca tę samą instancję.");
        } else {
            System.out.println("Test failed: Podklasa zwraca inną instancję!");
        }
    }

    public static void testMultithreading() {
        System.out.println("Test: Sprawdzanie Singletona w środowisku wielowątkowym...");
        ExecutorService executor = Executors.newFixedThreadPool(10);
        final SingletonInheritance[] instances = new SingletonInheritance[10];

        for (int i = 0; i < 10; i++) {
            final int index = i;
            executor.submit(() -> instances[index] = SingletonInheritance.getInstance());
        }

        executor.shutdown();
        try {
            executor.awaitTermination(1, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        boolean allSame = true;
        for (int i = 1; i < instances.length; i++) {
            if (instances[0] != instances[i]) {
                allSame = false;
                break;
            }
        }

        if (allSame) {
            System.out.println("Test passed: Wszystkie instancje w wielu wątkach są identyczne.");
        } else {
            System.out.println("Test failed: Wykryto różne instancje w środowisku wielowątkowym!");
        }
    }

    public static void testPerformance() {
        System.out.println("Test: Sprawdzanie wydajności...");

        long startTime = System.nanoTime();
        for (int i = 0; i < 1_000_000; i++) {
            SingletonInheritance.getInstance();
        }
        long endTime = System.nanoTime();

        long durationMs = (endTime - startTime) / 1_000_000;
        System.out.println("Test zakończony: Czas uzyskania 1 000 000 instancji: " + durationMillis(startTime) + " ms");
    }

    private static long durationMillis(long startTime) {
        return (System.nanoTime() - startTime) / 1_000_000;
    }
}
