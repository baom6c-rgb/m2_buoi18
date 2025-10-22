
import java.util.Random;

public class Car implements Runnable {
    // Tên xe đua
    private String name;

    // Hàm khởi tạo
    public Car(String name) {
        this.name = name;
    }

    @Override
    public void run() {
        // Điểm xuất phát (0 km)
        int runDistance = 0;
        // Ghi nhận thời gian bắt đầu
        long startTime = System.currentTimeMillis();

        // Xe tiếp tục chạy cho đến khi đạt DISTANCE
        while (runDistance < Main.DISTANCE) {
            try {
                // Tốc độ ngẫu nhiên (từ 0 - 19)
                int speed = (new Random()).nextInt(20);

                // Cập nhật khoảng cách đã đi
                runDistance += speed;

                // Vẽ đường đua
                String log = "|";
                int percentTravel = (runDistance * 100) / Main.DISTANCE;
                for (int i = 0; i < 100; i += Main.STEP) {
                    if (percentTravel >= i + Main.STEP) {
                        log += "=";
                    } else if (percentTravel >= i && percentTravel < i + Main.STEP) {
                        log += "o";
                    } else {
                        log += "-";
                    }
                }
                log += "|";

                System.out.println("Car " + this.name + ": " + log + " " + Math.min(Main.DISTANCE, runDistance) + "KM");

                // Dừng 1 giây trước khi lặp tiếp
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println("Car " + this.name + " broken...");
                break;
            }
        }

        // Tính tổng thời gian hoàn thành
        long endTime = System.currentTimeMillis();
        System.out.println("Car " + this.name + " Finish in " + (endTime - startTime) / 1000 + "s");
    }
}
