package timus;
import java.util.Scanner;
public class task1785 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        System.out.println(describe(n));
    }
    public static String describe(int n) {
        if (n <= 4) {
            return "few";
        }else if (n <= 9){
            return "several";
        } else if (n <= 19){
            return "pack";
        }else if (n <= 49){
            return "lots";
        }else if (n <= 99){
            return "horde";
        }else if (n <= 249){
            return "throng";
        }else if (n <= 499){
            return "swarm";
        }else if (n <= 999){
            return "zounds";
        }else {
            return "legion";
        }
    }
}
