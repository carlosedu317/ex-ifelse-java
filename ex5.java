import java.util.Scanner;

public class ex5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("digite dois numeros:");
        double n1 = sc.nextDouble();
        double n2 = sc.nextDouble();
        System.out.println("MENU");
        System.out.println("SOMAR (S)");
        System.out.println("RAIZ QUADRADA (R)");
        char menu = sc.next().toUpperCase().charAt(0);

        double raiz = Math.sqrt(n1);
        double raiz2 = Math.sqrt(n2);

        switch (menu){
            case 'S':
                System.out.printf("A soma dos dois numeros é: %.2f", n1+n2);
                break;
            case 'R':
                System.out.printf("A raiz quadrada dos numeros é %.2f e %.2f", raiz, raiz2);
        }

    }
}
