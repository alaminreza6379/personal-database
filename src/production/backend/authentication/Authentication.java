package production.backend.authentication;

import production.backend.dto.LoginDto;
import production.backend.dto.SignupDto;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.List;

public class Authentication {

    private final Path path = Path.of("src","resources","secrets","secret.txt");
    private List<String> secrets;

    private String name;


    public Authentication(){
       fetch();
    }

    public boolean createAccount(SignupDto signupDto){
        if (!isPresent())
            return false;

        name = signupDto.name();

        String entry = "name="+name+"\nuser="+ signupDto.user() +"\npassword="+ signupDto.password();

        try {
            Files.writeString(path,entry, StandardOpenOption.CREATE,StandardOpenOption.APPEND);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        return true;
    }

    public boolean login(LoginDto loginDto) {
        if (isAuthenticated())
            return false;

        String name = secrets.get(0).substring(5);
        SignupDto signupDto = new SignupDto(name,secrets.get(1).substring(54),secrets.get(2).substring(9));


        if (!loginDto.user().equals(signupDto.user()))
            return false;
        if (!loginDto.password().equals(signupDto.password()))
            return false;

        this.name = name;
        return true;
    }

    private void fetch() {
        try {secrets = Files.readAllLines(path);}
        catch (IOException e) {throw new RuntimeException(e);}
    }

    public boolean isPresent() {

        if (secrets.size()==0)
            return false;
        return true;

    }

    public boolean isAuthenticated(){
        if (name!=null)
            return true;
        return false;
    }

}
