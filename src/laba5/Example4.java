package laba5;
import java.math.BigDecimal;
public class Example4 {
    public static void main(String[] args) {
        SymbolNumber a = new SymbolNumber(12, 'A');
        SymbolNumber b = new SymbolNumber(65.1267);

        a.printInfo();
        b.printInfo();

    }
}

class SymbolNumber {
    private char symbol;
    private int number;

    public SymbolNumber (int number, char symbol){
        this.number = number;
        this.symbol = symbol;
    }
    public SymbolNumber(double value){
        BigDecimal decimal = BigDecimal.valueOf(value);

        int code = decimal.intValue();
        this.symbol = (char) code;

        BigDecimal fraction = decimal.remainder(BigDecimal.ONE);
        this.number = fraction.movePointRight(2).intValue();
    }
    public void printInfo() {
        System.out.println("Символ: " + symbol + ", число: " + number);
    }
}

