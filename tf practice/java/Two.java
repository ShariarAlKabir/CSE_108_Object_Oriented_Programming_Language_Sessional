public class Two {
    public static void main(String[] args) {
        IntegerWrapper a = new IntegerWrapper(5);
        IntegerWrapper b = new IntegerWrapper(10);

        System.out.println("Before swapping:");
        System.out.println("a = " + a.getValue());
        System.out.println("b = " + b.getValue());

        // Call the swap method to exchange the values of a and b
        swap(a, b);

        System.out.println("After swapping:");
        System.out.println("a = " + a.getValue());
        System.out.println("b = " + b.getValue());
    }

    // Method to swap the values of two IntegerWrapper objects
    public static void swap(IntegerWrapper x, IntegerWrapper y) {
        int temp = x.getValue();
        x.setValue(y.getValue());
        y.setValue(temp);
    }
}

class IntegerWrapper {
    private int value;

    public IntegerWrapper(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }

    public void setValue(int value) {
        this.value = value;
    }
}