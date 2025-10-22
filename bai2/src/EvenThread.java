
public class EvenThread extends Thread {
    @Override
    public void run() {
        try {
            for (int i = 2; i <= 10; i += 2) { // in số chẵn
                System.out.println("EvenThread: " + i);
                Thread.sleep(15); // nghỉ 15ms
            }
        } catch (InterruptedException e) {
            System.out.println("EvenThread bị gián đoạn");
        }
    }
}
