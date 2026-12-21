package production.backend.database;

import java.nio.file.Path;
import java.util.HashSet;
import java.util.List;

public class Databases {

    private final Path path = Path.of("src","resources","secrets","databases.txt");

    private int numberOfDatabase;
    private HashSet<String> setOfDatabases;
    private List<String> listOFDatabases;
    private List<List<String>> nameOfTables;

    private void backup() {

    }


    public List<String> fetchDatabases() {
        backup();
        return listOFDatabases;
    }


}
