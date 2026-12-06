package laba5;

public class Example3 {
    public static void main(String[] args) {
        NumberPair a =  new NumberPair();
        NumberPair b =  new NumberPair(7);
        NumberPair c =  new NumberPair(7, 9);

        System.out.println(a.first + " " + a.second);
        System.out.println(b.first + " " + b.second);
        System.out.println(c.first + " " + c.second);
    }
}
class NumberPair {
    int first;
    int second;

    NumberPair(){
        this(0, 0);
    }
    NumberPair(int first){
        this(first, 0);
    }
    NumberPair(int first, int second){
        this.first = first;
        this.second = second;
    }
}