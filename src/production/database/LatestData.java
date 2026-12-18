package production.database;

import production.service.LatestDataService;

import java.io.IOException;
import java.nio.file.Path;
import java.util.Map;

public class LatestData {

    private Map<String, String> map;
    LatestDataService service = new LatestDataService();

    public void put (String key,String value) throws IOException {
        if (map.containsKey(key)) {
            map.replace(key, value);

        }
        map.put(key,value);
        service.put(key,value);
    }

    public String get(String key) {
        if (map.containsKey(key))
            return map.get(key);
        return null;
    }

    public void delete(String key) {
        if (map.containsKey(key))
            map.remove(key);
    }

    public void backup(){

    }
}
