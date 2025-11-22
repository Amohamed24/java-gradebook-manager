import java.util.Scanner;

public class Main {

    static Scanner scanner = new Scanner(System.in);

    public static void main(String [] args){

        // 1. Student
        //
        //Has a name
        //
        //Has a list of subjects & grades
        //
        //Can compute their own average

        //2. Subject
        //
        //Has a name (Math, Science, History, etc.)
        //
        //Belongs to a specific student
        //
        //Has multiple grade entries (tests, homework, etc.)
        //
        //3. Gradebook
        //
        //Stores and manages ALL students
        //
        //Handles operations like add, remove, search, statistics


        System.out.println("Hello! Welcome to Gradebook Manager!");
        System.out.println("What's your name?: ");
        String name = scanner.nextLine();

        System.out.println("Hi " + name);

        // create loop
        while(true) {
            System.out.println("What would you like to do?: ");
            System.out.println("1) Add a student");
            System.out.println("2) View all students");
            System.out.println("(type 'q' to quit)");
            String input = scanner.nextLine();

            if(input.equalsIgnoreCase("q")) {
                System.out.println("You chose to quit. Goodbye!");
                break;
            }

            switch(input) {
                case 1 -> System.out.println("New student");
                case 2 -> System.out.println("All students");
                default -> System.out.println("Invalid");

            }

        }

        scanner.close();
    }
}

