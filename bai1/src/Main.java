
public class Main {
    public static void main(String[] args) {
        // Tạo hai đối tượng Runnable
        NumberGenerator generator1 = new NumberGenerator();
        NumberGenerator generator2 = new NumberGenerator();

        // Tạo hai Thread và truyền vào 2 đối tượng trên
        Thread thread1 = new Thread(generator1);
        Thread thread2 = new Thread(generator2);

        // Đặt tên cho các thread để dễ phân biệt
        thread1.setName("Thread-1");
        thread2.setName("Thread-2");

        // Thiết lập độ ưu tiên (priority)
        thread1.setPriority(Thread.MAX_PRIORITY); // Ưu tiên cao nhất (10)
        thread2.setPriority(Thread.MIN_PRIORITY); // Ưu tiên thấp nhất (1)

        // Bắt đầu chạy hai thread
        thread1.start();
        thread2.start();
    }
}
