import java.util.Random;
import java.util.Scanner;
class Number{
    public static void numberGuessingGame(){
        Random random  = new Random();
        Scanner sc = new Scanner(System.in);
        int number = random.nextInt(100) + 1;
        
        System.out.println("🎮--------------------------------------🎮:");
        System.out.println("      🎯🎯 NUMBER GUESSING GAME🎯🎯");
        System.out.println("🎮----------------------------------------🎮");

        System.out.println();
        System.out.println("😁I have a chosen a number between 1 - 100😁");
        System.out.println("💭can you guess it?💭");
        System.out.println();


        int guess = 0;

        while(guess != number){

            System.out.println("🔜Enter your guess as soon as possible🧐 🔜");
            guess = sc.nextInt();

            if(guess < number){
            System.out.println("🔽Too low! try a BIGGER NUMBER!🧐🫡");
            }

            else if (guess > number){
            System.out.println("🔼Too high! try a LOWER NUMBER!🧐🫡");
            }
            else{
            System.out.println();
            System.out.println("🎉CONGRATULATIONS !🎉");
            System.out.println("🏆You guessed the correct number🏆");
            System.out.println("🤩YOU ARE A GENIUS🤩");
            }
        }
        sc.close();

        
    }
    public static void main(String args[]){
        numberGuessingGame();
    }
}