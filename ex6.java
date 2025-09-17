import java.util.Scanner;

public class ex6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite o salario:");
        double salario = sc.nextDouble();
        System.out.println("MENU");
        System.out.println("BONIFICAÇAO 'B'");
        System.out.println("AUXILIO ESCOLA 'A'");
        char menu = sc.next().toUpperCase().charAt(0);

        switch (menu){
            case 'B':
                if (salario <= 500){
                System.out.printf("sua bonificaçao é de %.2f", salario*0.5);
                }
                if ((salario >= 501) && (salario <=1200 )){
                    System.out.printf("sua bonificaçao é de %.2f", salario*0.12);
                }
                if (salario > 1200){
                    System.out.printf("sem bonificaçao");
                }
                break;
            case 'A':
                if (salario <= 600){
                    System.out.printf("vc recebe auxilio de 150 reais, seu salario é %.2f", salario+150);
                }
                if (salario > 600){
                    System.out.printf("vc recebe auxiolio de 100 reais, seu salario é %.2f", salario+100);
                }
        }
    }
}
