import java.util.Scanner;

public class ex3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("digite 3 numeros:");
        double n1 = sc.nextDouble();
        double n2 = sc.nextDouble();
        double n3 = sc.nextDouble();

        if (n1 < n2 && n1 < n3 ){
            System.out.printf("a sequecia crescente é %.1f, %.1f, %.1f",n1, n2, n3);
        }
        if (n2 < n1 && n2 < n3){
            System.out.printf("a sequencia crescente é %.1f, %.1f, %.1f", n2, n1, n3);
        }
        if (n3 < n1 && n3 < n2){
            System.out.printf("a sequencia crescente é %.1f, %.1f, %.1f", n3, n1, n2);

        }
    }
}
