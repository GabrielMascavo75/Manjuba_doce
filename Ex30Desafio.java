import java.util.Scanner;

public class Ex30Desafio {
    public static void main(String[] args) {
        Scanner tipo_trian = new Scanner(System.in);
        System.out.println("Informe o 1° segmento do triângulo: ");
        int seg_1 = tipo_trian.nextInt();
        System.out.println("Informe o 2° segmento do triângulo: ");
        int seg_2 = tipo_trian.nextInt();
        System.out.println("Informe o 3° segmento do triângulo: ");
        int seg_3 = tipo_trian.nextInt();

        if((seg_1 + seg_2 > seg_3) && (seg_1 + seg_3 > seg_2) && (seg_2 + seg_3 > seg_2)){
            if(seg_1 == seg_2 && seg_1== seg_3){
                System.out.println("É um triângulo equilâtero");
            } if(seg_1 == seg_2 && seg_1 != seg_3 || seg_2 == seg_3 && seg_2 != seg_1){
                System.out.println("É um triângulo isósceles");
            } if(seg_1 != seg_2 && seg_1!= seg_3 && seg_2 != seg_3 ){
                System.out.println("É um trângulo escaleno");
            }

        } else {
            System.out.println("Não é um triângulo");
        }
    }
}
