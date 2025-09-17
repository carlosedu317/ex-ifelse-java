import java.util.Scanner;

public class ex7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("qual quantidade media de venda:");
        double qtd_media = sc.nextDouble();
        System.out.println("qual preço atual:");
        double preco = sc.nextDouble();

        if (qtd_media <= 500 && preco <= 30.00){
            System.out.printf("o produto recebe um aumento de %.2f", preco*0.10);
        }
        if ((qtd_media > 500) &&(qtd_media <= 1200) && (preco >= 30.00 && preco < 80.00)){
            System.out.printf("o produto recebe um aumento de %.2f", preco*0.15);
        }
        if (qtd_media > 1200 && preco > 80.00){
            System.out.printf("o produto recebe uma diminuçao de %.2f", preco*0.20);

        }
    }
}
