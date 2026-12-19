package production.service;

import java.util.Map;
import java.util.Scanner;

public class ManagementService {

    private final Scanner scanner ;
    private final LatestDataService service;


    public ManagementService(){
        service = new LatestDataService();
        service.backup();

        scanner = new Scanner(System.in);

        while (true) {
            System.out.println("TIPS FOR ENTERING DATA: \n" +
                    "-----------------------------------------------\n" +
                    "Enter the number--> \n" +
                    "0 -- to terminate\n" +
                    "(1) --  for entry\n" +
                    "(2)  -- for fetching\n" +
                    "(3) -- for deleting\n"+
                    "---------------------------------------------------\n" +
                    "Don't enter '=' or ':' >> This will lead to inappropriate dtaa conflict....!"
            );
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

        Map<String,String> map = service.get();

        map.forEach((key, value) -> {
            System.out.println(key + " = " + value);
        });

    }

    private void option3() {
        System.out.println("Enter the key to delete: ");
        String key = scanner.nextLine();

        service.delete(key);
    }
}
