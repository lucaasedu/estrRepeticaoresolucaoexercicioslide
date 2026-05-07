import java.util.Scanner;

public class Maiornum {
    public static void main(String[] args) {
        int num, cont = 1, maior = Integer.MIN_VALUE;
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite 5 números: ");

        while (cont <=5){
            num = sc.nextInt();
            if (num > maior){
                maior = num;
            }
            cont ++;
        }
        System.out.println("Maior número digitado: " + maior);
    }
}
