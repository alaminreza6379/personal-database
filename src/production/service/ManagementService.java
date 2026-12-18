package production.service;

import java.io.IOException;
import java.util.Scanner;

public class ManagementService {

    private Scanner scanner ;
    private final LatestDataService service;


    public ManagementService(){
        service = new LatestDataService();
        scanner = new Scanner(System.in);

        while (true) {
            System.out.println("Enter --> (0) to terminate\n(1) for entry\n(2) for fetching\n(3) for deleting ");
            int option = scanner.nextInt();
            scanner.nextLine();

            if (option==0) {
                scanner.close();
                System.exit(0);
            }
            if (option==1)
                option1();
            else if (option==2)
                option2();
            else if (option==3)
                option3();

        }
    }

    private void option1() {

        System.out.println("enter key: ");
        String key = scanner.nextLine();

        System.out.println("enter value: ");
        String value = scanner.nextLine();

        service.put(key,value);

    }

    private void option2(){

    }

    private void option3() {

    }
}
