import java.util.Scanner;
import java.util.Random;

public class jokenpo{


public static void pedra(){

 System.out.print("\033\143");
    
    Random random = new Random();
    int inimigoPedra = random.nextInt(4);

     switch (inimigoPedra) {
        case 1:
            System.out.println("O adversário escolheu pedregulho!");
            System.out.println("Deu empate!");
            break;

        case 2:
            System.out.println("O inimigo escolheu um tesoura mixuruca!");
            System.out.println("Você gannhou!");
            break;
            
        case 3:
            System.out.println("O inimigo escolheu papel folha dupla!");
            System.out.println("Você perdeu!");

            break;
    
    }
}
    
public static void tesoura(){

 System.out.print("\033\143");

    Random random = new Random();
    int inimigoTesoura = random.nextInt(3) + 1;

    switch (inimigoTesoura) {
        case 1:
            System.out.println("O inimigo escolheu pedra!");
            System.out.println("Deu empate! hehe tenta dnv.");
            break;

        case 2:
            System.out.println("O inimigo escolheu uma tesouraaassaaaaa!");
            System.out.println("Você gannhou! Que merda...");
             break;

            
        case 3:
            System.out.println("O inimigo escolheu papel!");
            System.out.println("Tu perdeu bocó!");
            break;

    }
       
}

public static void papel (){

     System.out.print("\033\143");

   Random random = new Random();
    int inimigoPapel = random.nextInt(3) + 1;

    switch (inimigoPapel) {
        case 1:
            System.out.println("O inimigo escolheu pedra!");
            System.out.println("Você ganhou! Vamo porra krl vsfd tmj mlk");
            break;

        case 2:
            System.out.println("O inimigo escolheu tesoura!");
            System.out.println("Você perdeu, otário do krl!");
            break;
            
        case 3:
            System.out.println("O inimigo escolheu papel toalha!");
            System.out.println(" Empatou, meu patrão");
            break;

        }
       
}

public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    System.out.println("Escolha sua arma para o duelo:");
    System.out.println("1) Pedra");
    System.out.println("2) Tesoura");
    System.out.println("3) Papel");

    int arma = scanner.nextInt();

    switch (arma) {
        case 1:
            pedra();
            break;

        case 2:
            tesoura();
            break;

        case 3:
            papel();
            break;

        default:
            System.out.println("Digite a opção como número ou escolhe uma válida por favor valeu.");
        
        }
    scanner.close();
}
}