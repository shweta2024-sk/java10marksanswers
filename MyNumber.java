package SMK;
class MyNumber {
    private int num;

    // Parameterized constructor
    MyNumber(int num) {
        this.num = num;
    }

    // Method to check even
    boolean isEven() {
        return (num % 2 == 0);
    }
}
