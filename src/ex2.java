import java.util.Scanner;

public class ex2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int valor, cont = 0, resultado;
        int resposta = 1;


        while (resposta == 1){
            System.out.println("Digite um número");
            valor = sc.nextInt();
            cont = 0;

            while (cont <= 10) {
                resultado = valor * cont;
                System.out.println(valor + " X " + cont + " = " + resultado);
                cont++;
            }
            System.out.println("você deseja vizualizar uma nova tabuada? (1 para ver outra e 0 para finalizar)");
            resultado = sc.nextInt();
        }
    }
}
