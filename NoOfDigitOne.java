class NoOfDigitOne {
    public int countDigitOne(int n) {
        long count = 0;

        for (long i = 1; i <= n; i *= 10) {
            long divider = i * 10;

            long before = n / divider;
            long current = (n / i) % 10;
            long after = n % i;

            count += before * i;

            if (current == 1) {
                count += after + 1;
            } else if (current > 1) {
                count += i;
            }
        }

        return (int) count;
    }
}