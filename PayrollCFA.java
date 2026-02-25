//Alexander Morey
//09/21/2025
//CFA payroll breakdown

import java.util.Scanner;

public class PayrollCFA {
    public static void main(String[] args) {
        try (Scanner scnr = new Scanner(System.in)) {

            // 1. INPUT

            System.out.print("Enter employee's first name: ");
            String firstName = scnr.next();

            System.out.print("Enter employee's last name: ");
            String lastName = scnr.next();

            System.out.print("Enter employee's pay in CFA: ");
            int pay = scnr.nextInt();


            // 2. CALCULATIONS

            int remaining = pay;

            int myCFA10k = remaining / 10000;
            remaining = remaining % 10000;

            int myCFA5k = remaining / 5000;
            remaining = remaining % 5000;

            int myCFA1k = remaining / 1000;
            remaining = remaining % 1000;

            int myCFA500 = remaining / 500;
            remaining = remaining % 500;

            int myCFA100 = remaining / 100;
            remaining = remaining % 100;

            int myCFA50 = remaining / 50;
            remaining = remaining % 50;

            int myCFA25 = remaining / 25;
            remaining = remaining % 25;

            int myCFA10 = remaining / 10;
            remaining = remaining % 10;

            int myCFA5 = remaining / 5;
            remaining = remaining % 5;


            // 3. OUTPUT

            // Format name: "LastName, FirstName", truncated/padded to 15 chars
            String fullName = lastName + ", " + firstName;
            fullName = fullName.substring(0, Math.min(fullName.length(), 15));
            String formattedName = String.format("%-15s", fullName);

            System.out.println();
            System.out.println("Name            Pay     10k  5k  1k  500  100  50  25  10  5");
            System.out.println("=============== ====== ===  === ===  ===  ===  === === === ===");

            System.out.printf("%-15s %5d   %2d   %2d  %2d   %2d   %2d   %2d  %2d  %2d  %2d\n",
                    formattedName, pay,
                    myCFA10k, myCFA5k, myCFA1k, myCFA500,
                    myCFA100, myCFA50, myCFA25, myCFA10, myCFA5);
        }
    }
}
