
public class Main {
    public static int DISTANCE = 100; // Tổng quãng đường đua (km)
    public static int STEP = 2;       // Mỗi bước tương ứng với 2% đường đua

    public static void main(String[] args) {
        // Tạo 3 xe đua
        Car carA = new Car("A");
        Car carB = new Car("B");
        Car carC = new Car("C");

        // Mỗi xe chạy trên 1 luồng riêng
        Thread thread1 = new Thread(carA);
        Thread thread2 = new Thread(carB);
        Thread thread3 = new Thread(carC);

        System.out.println("🏁 Distance: " + DISTANCE + "KM");
        System.out.println("🚗 Cuộc đua bắt đầu!\n");

        // Khởi chạy 3 luồng (3 xe)
        thread1.start();
        thread2.start();
        thread3.start();
    }
}
