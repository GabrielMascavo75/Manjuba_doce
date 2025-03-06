import java.util.Scanner;

public class Ex25Desafio {
    public static void main(String[] args) {
        Scanner triangulo = new Scanner(System.in);
        System.out.println("Informe 1° segmento do triângulo: ");
        int primei = triangulo.nextInt();
        System.out.println("Informe o 2° segmento do triângulo: ");
        int segun = triangulo.nextInt();
        System.out.println("Informe o 3° segmento do triângulo: ");
        int terce = triangulo.nextInt();

        if((primei + segun > terce) && (primei + terce > segun) && (segun + terce > primei)){
          System.out.println("É um triângulo.");
        } else{
            System.out.println("Não é um triângulo.");
        }
    }
}
