package laba5;

import java.util.Scanner;

public class Example1 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        SD obj = new SD();

        System.out.print("Введите символ: ");
        char ch = in.next().charAt(0);

        obj.setS(ch);
        int code = obj.getCode();

        System.out.println("Полученный код: " + code);
        obj.printInfo();

        in.close();
    }
}

class SD {
    private char s;

    public void setS(char s) {
        this.s = s;
    }

    public int getCode() {
        return (int) s;
    }

    public void printInfo() {
        System.out.println("Символ: " + s);
        System.out.println("Код символа " + (int) s);
    }
}