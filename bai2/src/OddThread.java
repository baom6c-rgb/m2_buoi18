

public class OddThread extends Thread {
    @Override
    public void run() {
        try {
            for (int i = 1; i <= 10; i += 2) { // in số lẻ
                System.out.println("OddThread: " + i);
                Thread.sleep(10); // nghỉ 10ms
            }
        } catch (InterruptedException e) {
            System.out.println("OddThread bị gián đoạn");
        }
    }
}
