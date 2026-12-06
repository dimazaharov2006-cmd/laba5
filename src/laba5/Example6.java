package laba5;

public class Example6 {
    public static void main(String[] args) {
        MinMax a = new MinMax(8, 3);
        a.printInfo();

        a.setValue(6);
        a.printInfo();

        a.setValue(11);
        a.printInfo();

        a.setValue(1,15);
        a.printInfo();

        MinMax b = new MinMax(-5);
        b.printInfo();
    }
}
class MinMax {
    private int min;
    private int max;

    public MinMax(int number){
        min = number;
        max = number;
    }
    public MinMax(int first, int second){
        this(first);
        setValue(second);
    }
    public void setValue(int number){
        if (number < min) {
            min = number;
        }
        if (number > max){
            max = number;
        }
    }
    public void setValue(int first, int second){
        setValue(first);
        setValue(second);
    }
    public void printInfo() {
        System.out.println("min = " + min + "; max = " + max);
    }
}