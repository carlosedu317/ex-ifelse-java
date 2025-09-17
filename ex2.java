import java.util.Scanner;

public class ex2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("digite dois numeros:");
        double n1 = sc.nextDouble();
        double n2 = sc.nextDouble();

        if(n1 > n2){
            System.out.println("maior numero é " + n1);
        }else {
            System.out.println("maior numero é " + n2);
        }

    }
}
