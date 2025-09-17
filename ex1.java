import java.util.Scanner;

public class ex1{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("digite 3 notas para saber a media:");
        double n1 = sc.nextDouble();
        double n2 = sc.nextDouble();
        double n3 = sc.nextDouble();

        double media = (n1+n2+n3)/3;

        if (media <= 3){
            System.out.printf("Reprovado, sua media é: %.2f", media);
        }
        if ((media <= 7) && (media >= 4)){
            System.out.printf("Vc pode fazer o Exame, sua media é: %.2f", media);
        }
        if ((media <= 10) && (media >= 8)){
            System.out.printf("Aprovado, sua media é: %.2f", media);
        }
    }
}