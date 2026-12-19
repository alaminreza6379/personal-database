package production.service;

import production.database.LatestData;

import java.util.Map;

public class LatestDataService {

    private final LatestData latestData = new LatestData();

    public void put(String key,String value) {
        latestData.put(key,value);
    }

    public Map<String,String> get() {
        return latestData.fetch();
    }

    public void backup() {
        latestData.backup();
    }

    public void delete(String key){
        latestData.delete(key);
    }
}
