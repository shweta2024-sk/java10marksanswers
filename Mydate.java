package SMK;

class MyDate {
    int dd, mm, yy;

    // Parameterized constructor
    MyDate(int dd, int mm, int yy) {
        this.dd = dd;   // 'this' refers to current object
        this.mm = mm;
        this.yy = yy;
    }

    // Method to display date
    void display() {
        System.out.println("Date: " + dd + "-" + mm + "-" + yy);
    }
}

