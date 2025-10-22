public class LazyPrimeFactorization implements Runnable {

    @Override
    public void run() {
        int number = 2;
        while (number < 100) { // Giới hạn để dễ quan sát
            if (isPrime(number)) {
                System.out.println("LazyPrimeFactorization found: " + number);
            }
            number++;
        }
        System.out.println("LazyPrimeFactorization done!");
    }

    private boolean isPrime(int n) {
        if (n < 2) return false;
        for (int i = 2; i < n; i++) { // kiểm tra tới n-1 (rất chậm)
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }
}
