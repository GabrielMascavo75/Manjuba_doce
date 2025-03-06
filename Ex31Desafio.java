import java.util.Scanner;
import java.util.Random;

public class Ex31Desafio {
    public static void main (String[] args) {
        Scanner jokenpo = new Scanner(System.in);
        Random jogo = new Random();
        System.out.println("Escolha entre papel(1), pedra(2), tesoura(3).");
        int num_player = jokenpo.nextInt();
        int computer = jogo.nextInt(3) + 1;

        switch(computer){
            case 1:
                System.out.println("papel");
                break;
            case 2:
                System.out.println("pedra");
                break;
            case 3:
                System.out.println("tesoura");
                break;
        }

        if(num_player == computer) {
            System.out.println("Empate.");
        }
        else if((num_player - computer) == -1 || (num_player - computer) == 2){
            System.out.println("Você venceu.");
        }
        else{
            System.out.println("Você perdeu.");
        }
    }
}
