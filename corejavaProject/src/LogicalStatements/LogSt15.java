package LogicalStatements;

import java.util.Scanner;

public class LogSt15 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Employee Experience (in years): ");
        int experience = sc.nextInt();

        if (experience >= 5) {

            System.out.print("Enter Performance Rating (Excellent/Good/Average): ");
            String rating = sc.next();

            if (rating.equalsIgnoreCase("Excellent")) {

                System.out.println("Promotion Approved");
                System.out.println("Salary Hike: 20%");

            } else {

                if (rating.equalsIgnoreCase("Good")) {

                    System.out.println("Promotion Approved");
                    System.out.println("Salary Hike: 10%");

                } else {

                    if (rating.equalsIgnoreCase("Average")) {

                        System.out.println("No Promotion");
                        System.out.println("No Salary Hike");

                    } else {

                        System.out.println("Invalid Performance Rating");
                    }
                }
            }

        } else {

            System.out.println("Employee is not eligible for promotion.");
            System.out.println("Minimum 5 years of experience is required.");
        }

        sc.close();
    }
}