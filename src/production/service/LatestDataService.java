package production.service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class LatestDataService {

    private final Path path = Path.of("src","resources","persistence.txt");
    private final FileService fileService = new FileService();

    public void put(String key,String value) {
        fileService.write(path,key+"-w00w-"+value+"\n");
    }

}
