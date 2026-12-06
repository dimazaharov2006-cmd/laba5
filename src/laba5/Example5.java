package laba5;

public class Example5 {
    public static void main(String[] args) {
        LimitedNumber a = new LimitedNumber();
        LimitedNumber b = new LimitedNumber(150);

        System.out.println(a.getValue());
        System.out.println(b.getValue());

        b.setValue(45);
        System.out.println(b.getValue());

        b.setValue();
        System.out.println(b.getValue());
    }
}
class LimitedNumber {
    private int value;

    public LimitedNumber() {
        setValue();
    }

    public LimitedNumber(int number) {
        setValue(number);
    }

    public void setValue() {
        setValue(0);
    }

    public void setValue(int number) {
        if (number > 100) {
            value = 100;
        } else {
            value = number;
        }
    }

    public int getValue() {
        return value;
    }
}
