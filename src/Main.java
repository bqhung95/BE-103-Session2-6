void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n;
    do {
        System.out.print("Nhập số nguyên dương n: ");
        n = Integer.parseInt(sc.nextLine());

        if (n <= 0) {
            System.err.println("Nhập số không hợp lệ. Nhập lại");
        }
    } while (n <= 0);

    System.out.print("Các số Amstrong là: ");
    for (int i = 0; i <= n; i++) {
        int sum = 0, temp = i, k = 0;
        int tempCount = i;
        while (tempCount > 0) {
            k++;
            tempCount /= 10;
        }
        while (temp > 0) {
            int digit = temp % 10;
            sum += (int) Math.pow(digit, k);
            temp /= 10;
        }
        if (sum == i) System.out.print(i + " ");
    }
}
