import java.util.Scanner;

class Guesser{
    
    int number;

    int guessingNumber(){
        System.out.println("Guessor! kindly guess the number between 1 to 10");
        Scanner sc = new Scanner(System.in);
        number = sc.nextInt();
        return number;
    }

}

class Player{
    int number;

    int guessingNumber(){
        System.out.println("Guessor! kindly guess the number between 1 to 10");
        Scanner sc = new Scanner(System.in);
        number = sc.nextInt();
        return number;
    }
}

class Umpire{
    int numFromGuessor;
    int numFromP1;
    int numFromP2;
    int numFromP3;

    void collectNumFromGuesser(){
        Guesser guesser = new Guesser();
        numFromGuessor = guesser.guessingNumber();
    }

    void collectNumFromPlayers(){
        Player p1 = new Player();
        Player p2 = new Player();
        Player p3 = new Player();

        numFromP1 = p1.guessingNumber();
        numFromP2 = p2.guessingNumber();
        numFromP3 = p3.guessingNumber();
    }

    void verify(){
        if (numFromGuessor==numFromP1) {
            System.out.println("Player 1 Won the Game");
        }
        else if (numFromGuessor==numFromP2) {
            System.out.println("Player 1 Won the Game");
        }
        else if (numFromGuessor==numFromP3) {
            System.out.println("Player 1 Won the Game");
        }
        else{
            System.out.println("Game Lost ! Try Again");
        }
    }
}

public class GuessGame {
    public static void main(String[] args) {
        System.out.println("Start the Game");
        Umpire u = new Umpire();
        u.collectNumFromGuesser();
        u.collectNumFromPlayers();
        u.verify();
    }
}
