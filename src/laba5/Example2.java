package laba5;

public class Example2 {
    public static void main(String[] args) {
        SymbolRange obj = new SymbolRange('A', 'D');
        String result = obj.showSymbols();
        System.out.println("Метод вернул: " + result);
    }
}

class SymbolRange {
    private char first;
    private char last;

    public SymbolRange(char a, char b) {
        first = a;
        last = b;
    }

    public String showSymbols() {
        String result = "";

        for (int i = first; i <= last; i++) {
            result = result + (char) i + " ";
        }

        System.out.println("Символы: " + result);
        return result;
    }
}