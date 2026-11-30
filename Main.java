import java.util.Scanner;
import java.util.Random;

public class Main{
    public static void main(String[] args){
        
        Random random = new Random();
        int randomNumber = random.nextInt(26);
        int userGuess = -1;
        
        Scanner input = new Scanner(System.in);
        
        while (randomNumber != userGuess){
            System.out.print("Enter your guess: ");
            
            userGuess = input.nextInt();
            
            if (userGuess == randomNumber){
                System.out.printf("You guessed correctly!\n%d was the answer", randomNumber);
                break;
            } else {
                System.out.println("Wrong answer, try again.");
            }
        }
        input.close();
    }
}