package timus;
import java.util.Scanner;
public class task1510 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();

        Banknotes money = new Banknotes();

        for (int i = 0; i < n; i++){
            int bill = in.nextInt();
            money.add(bill);
        }

        System.out.println(money.getCandidate());
    }
}
class Banknotes {
    private int candidate;
    private int balance;

    public void add(int bill){
        if (balance == 0){
            candidate = bill;
            balance = 1;
        } else if (bill == candidate){
            balance++;
        }else{
            balance--;
        }
    }
    public int getCandidate() {
        return candidate;
    }
}
