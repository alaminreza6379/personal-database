package production.backend.service;

import production.backend.database.Databases;

import java.util.List;

public class DatabasesService {

    Databases databases = new Databases();

    public List<String> fetchDatabases() {
        return databases.fetchDatabases();
    }

    public List<String> fetchTables(String i) {

    }

}
