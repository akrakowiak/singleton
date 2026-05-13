public class SingletonTest {
    public static void main(String[] args) {
        long startTime = System.nanoTime();

        for (int i = 0; i < 1000000; i++) {
            Singleton instance = Singleton.getInstance();
        }

        long endTime = System.nanoTime();
        long duration = (endTime - startTime) / 1000000; // Milliseconds

        System.out.println("Czas dzialania: " + duration + " ms");
    }
}
