public class NumberGenerator implements Runnable {

    @Override
    public void run() {
        try {
            for (int i = 1; i <= 10; i++) {
                // In ra số + hashCode của đối tượng hiện tại
                System.out.println(Thread.currentThread().getName()
                        + " - Number: " + i
                        + " - HashCode: " + this.hashCode());

                // Dừng 500 mili-giây giữa mỗi lần in
                Thread.sleep(500);
            }
        } catch (InterruptedException e) {
            System.out.println(Thread.currentThread().getName() + " interrupted.");
        }
    }
}
