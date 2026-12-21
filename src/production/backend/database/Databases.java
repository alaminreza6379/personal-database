package production.backend.database;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public class Databases {

    private final Path path = Path.of("src","resources","secrets","databases.txt");

    private int numberOfDatabase;
    private HashSet<String> setOfDatabases;
    private List<String> listOfDatabases;
    private List<List<String>> listOfTables;
    private HashSet<HashSet<String>> setOfTables;


    public Databases() {
        backup();
    }

    private void backup() {
        List<String> secrets;

        try {
            secrets = Files.readAllLines(path);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        numberOfDatabase = Integer.parseInt(secrets.get(0));

        String temp;

        temp = secrets.get(1);
        for (int i=0;i<temp.length();i++){
            String s = "";
            while(!temp.substring(i,i+1).equals('=')) {
                s+=temp.substring(i,i+1);
                i++;
            }
            setOfDatabases.add(s);
            listOfDatabases.add(s);
        }

        temp = secrets.get(2);
        for (int i=0;i<temp.length();i++){

            List<String> list = new ArrayList<>();
            HashSet<String> set = new HashSet<>();

            while(!temp.substring(i,i+1).equals('=')) {
                String s="";
                while(!temp.substring(i,i+1).equals(':')){
                    s+=temp.substring(i,i+1);
                    i++;
                }
                list.add(s);
                set.add(s);
            }
            listOfTables.add(list);
            setOfTables.add(set);
        }
    }


    public List<String> fetchDatabases() {
        return listOfDatabases;
    }

    public List<String> fetchTables(String d) {
        return listOfTables.get(listOfDatabases.indexOf(d));
    }

    private boolean isDatabasePresent(String d) {
        return (listOfDatabases.indexOf(d)!=-1);
    }

    private boolean isTablesPresent(String d,String t){
        if (!isDatabasePresent(d))
            return false;
        return (listOfTables.listOfDatabases.indexOf(d))
    }
}
