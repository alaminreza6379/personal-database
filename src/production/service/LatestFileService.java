package production.service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LatestFileService {
    private final Path path = Path.of("src","resources","persistence.txt");

    public void write(String text) {
        try {
            Files.writeString(
                    path,
                    text,
                    StandardOpenOption.CREATE,
                    StandardOpenOption.APPEND
            );
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public Map<String, String> fetch() {

        Map<String,String> map = new HashMap<>();

        List<String> contents;

        try {
            contents = Files.readAllLines(path);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        for (String s : contents) {
            int breakPoint = s.indexOf("=");
            if (s.charAt(0)==':') {
                String key = s.substring(1,breakPoint);
                if (map.containsKey(key))
                    map.remove(key);
                continue;
            }
            map.put(s.substring(0,breakPoint),s.substring(breakPoint+1));
        }

        return map;
    }

    public void find(Path path,String target) {

    }

}
