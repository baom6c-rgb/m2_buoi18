
public class Main {
    public static void main(String[] args) {
        // Tạo một đối tượng Count — sẽ tự động khởi chạy luồng
        Count count = new Count();

        try {
            // Trong khi luồng con vẫn còn chạy, luồng chính vẫn "theo dõi"
            while (count.getMyThread().isAlive()) {
                System.out.println("Main thread will be alive till the child thread is live");
                Thread.sleep(1500);
            }
        } catch (InterruptedException e) {
            System.out.println("Main thread interrupted");
        }

        System.out.println("Main thread run is over");
    }
}
