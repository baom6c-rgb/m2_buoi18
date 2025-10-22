
public class Count implements Runnable {
    private Thread myThread;

    // Constructor khởi tạo và tự động start thread
    public Count() {
        myThread = new Thread(this, "My runnable thread");
        System.out.println("My thread created: " + myThread);
        myThread.start(); // Bắt đầu luồng
    }

    // Phương thức trả về đối tượng Thread
    public Thread getMyThread() {
        return myThread;
    }

    // Nội dung thực thi của luồng
    @Override
    public void run() {
        try {
            for (int i = 0; i < 10; i++) {
                System.out.println("Printing the count " + i);
                Thread.sleep(1000); // Dừng 1 giây giữa mỗi lần đếm
            }
        } catch (InterruptedException e) {
            System.out.println("My thread interrupted");
        }
        System.out.println("My thread run is over");
    }
}
