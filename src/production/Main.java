package production;

import production.authentication.Authentication;
import production.service.ManagementService;

import java.io.IOException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws IOException {

        authenticate();
        ManagementService service = new ManagementService();

    }

    private static void authenticate() {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Required authentication to recognise as the admin!    ");

        System.out.print("Enter your name please: ");
        String name = scanner.nextLine();

        System.out.println();

        System.out.println("Enter your password please: ");
        String password = scanner.nextLine();

        Authentication authentication = new Authentication();
        if (!authentication.isAuthenticated(name,password)) {
            System.out.println("You are not an authorized user");
            System.exit(1);
        }
        System.out.println("You are logged in, admin!");

    }
}
