package javabasics;

import java.util.Scanner;
import java.util.Random;

public class Demo22 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

Scanner scanner = new Scanner (System.in);
Random random = new Random();
 System.out.println("enter your move");
		System.out.println("1. rock");
		System.out.println("2. paper");
		System.out.println("3. scissors");
		System.out.print("Enter your choice (1/2/3): ");
		int userMoveNumber = scanner.nextInt();
		scanner.nextLine();
		String userMove;
		switch (userMoveNumber) {
		case 1 :
			userMove = "rock" ;
			break;
		
		case 2 :
			userMove = "paper";
			break;
			
		case 3 :
			userMove ="scissors";
			break;
			
			default:
				userMove ="invalid";
		break;
		
		
		}
		
		int computerMoveNumber = random.nextInt(3);
		String computerMove;
		switch (computerMoveNumber) {
		case 0:
            computerMove = "rock";
            break;
        case 1:
            computerMove = "paper";
            break;
        case 2:
            computerMove = "scissors";
            break;
        default:
            computerMove = "invalid";
            break;
		}
		
		System.out.println("Computer's move: " + computerMove);
		
		if (userMove.equals(computerMove)) {
            System.out.println("It's a tie!");
        } else if ((userMove.equals("rock") && computerMove.equals("scissors")) ||
                   (userMove.equals("paper") && computerMove.equals("rock")) ||
                   (userMove.equals("scissors") && computerMove.equals("paper"))) {
            System.out.println("You win!");
        } else {
            System.out.println("Computer wins!");
        }
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
