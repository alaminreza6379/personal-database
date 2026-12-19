package production.database;

import production.service.LatestFileService;

import java.util.HashMap;
import java.util.Map;

public class LatestData {

    private Map<String, String> map = new HashMap<>();
    LatestFileService latestFileService = new LatestFileService();

    public void put (String key,String value) {
        if (map.containsKey(key)) {
            map.replace(key, value);
            return;
        }
        map.put(key,value);
        latestFileService.write(key+"="+value+"\n");
    }

    public Map<String,String> fetch() {
        return map;
    }

    public String get(String key) {
        if (map.containsKey(key))
            return map.get(key);
        return null;
    }

    public void delete(String key) {
        if (map.containsKey(key)) {
            latestFileService.write(":"+key+"="+map.get(key));
            map.remove(key);
        }
    }

    public void backup(){
        map = latestFileService.fetch();
    }
}
