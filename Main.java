//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        int health = 100;
        boolean track = false;
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        int coin = 0;

        boolean gameOver = false;
        Scanner scanner = new Scanner(System.in);
        System.out.printf("Tresure Hunt");
        System.out.println("Starting values Health :" + health);
        System.out.println("starting coins :" + coin);

        while (true) {
            System.out.println("-----Menus------");
            System.out.println("1.Fight");
            System.out.println("2.Search");
            System.out.println("3.Rest ");
            System.out.println("4.Check status");
            System.out.println("5.Quit");
            System.out.println("Enter the choice :");
            int choice = scanner.nextInt();
            if (choice == 1) {
                health -= 20;
                coin += 10;
                System.out.println("The updated value of health is : " + health);
                System.out.println("The updated value of coin is :" + coin);
            } else if (choice == 2) {
                health -= 10;
                coin += 20;
                System.out.println("The updated value of health is : " + health);
                System.out.println("The updated value of coin is :" + coin);
            } else if (choice == 3) {
                health += 15;
                coin -= 5;
                System.out.println("The updated value of health is : " + health);
                System.out.println("The updated value of coin is :" + coin);
            } else if (choice == 4) {
                System.out.println("The updated value of health is : " + health);
                System.out.println("The updated value of coin is :" + coin);
            } else if (choice == 5) {

                System.out.println("Goodbye the game over ");
                break;
            } else {
                System.out.println("Invalid choice");
                continue;
            }


            if (coin >= 100) {
                System.out.println("won the game");
                System.out.println("game over");
                gameOver = true;
            } else if (health == 0) {
                System.out.println("lost the game");
                System.out.println("game over");
                gameOver = true;
            }
        }

    }
}