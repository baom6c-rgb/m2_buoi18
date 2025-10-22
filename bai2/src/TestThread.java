
public class TestThread {
    public static void main(String[] args) {
        OddThread oddThread = new OddThread();
        EvenThread evenThread = new EvenThread();

        // Cách 1: Cho chạy song song
        System.out.println("=== Cách 1: Chạy song song ===");
        oddThread.start();
        evenThread.start();
    }
}
