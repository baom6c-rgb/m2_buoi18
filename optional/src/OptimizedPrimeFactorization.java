public class OptimizedPrimeFactorization implements Runnable {

    @Override
    public void run() {
        int number = 2;
        while (number < 100) { // Giới hạn để dễ quan sát
            if (isPrime(number)) {
                System.out.println("OptimizedPrimeFactorization found: " + number);
            }
            number++;
        }
        System.out.println("OptimizedPrimeFactorization done!");
    }

    private boolean isPrime(int n) {
        if (n < 2) return false;
        for (int i = 2; i <= Math.sqrt(n); i++) { // chỉ kiểm tra đến căn bậc 2
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }
}
