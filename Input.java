import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Input {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = input.nextLine();
        System.out.print("Enter your age: ");
        int age = input.nextInt(); 
        System.out.println("Are you Thai people? (y/n): ");
        char answer = input.next().charAt(0);
        boolean isThaiNationality ;
        if(answer == 'y'){
            isThaiNationality = true;
        } else if(answer == 'n'){
            isThaiNationality = false;
        }
        System.out.print("Are you male? (y/n): ");
        char answer2 = input.next().charAt(0);
        boolean isMale ;
        if(answer2 == 'y'){
            isMale = true;
        } else{
            isMale = false;
        }

        System.out.println("Your name is " + name); 
        System.out.println("Enter your age: " +age);

        LocalDate date = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        String formattedDate = date.format(formatter);

        System.out.println("Today Date: " + formattedDate);

        if (age >= 18) {
            System.out.println("You can vote.");
        } else {
            System.out.println("You can't vote.");
        }

        input.close();
    }
}