package atestforexam4;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, "UTF-8");
        RegistrationValidator validator = new RegistrationValidator();

        System.out.println("--- Registration ---");

        System.out.print("1. Name: ");
        String name = scanner.nextLine();

        System.out.print("2. Surname: ");
        String surname = scanner.nextLine();

        System.out.print("3. E-mail: ");
        String email = scanner.nextLine();

        System.out.print("4. Password: ");
        String pass = scanner.nextLine();

        System.out.print("5. Confirm Password: ");
        String passConfirm = scanner.nextLine();

        boolean isValid = validator.validate(name, surname, email, pass, passConfirm);

        if (isValid) {
            System.out.println("\n✅ SUCCESS: All rules satisfied, registration completed.");
        }else {
            System.out.println("\n❌ ERROR: The information you entered does not meet the rules!"); }
        scanner.close();
    }
}