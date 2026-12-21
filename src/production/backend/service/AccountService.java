package production.backend.service;

import production.backend.authentication.Authentication;
import production.backend.dto.LoginDto;
import production.backend.dto.SignupDto;

public class AccountService {

    Authentication authentication = new Authentication();

    private boolean isPresent() {
        return authentication.isPresent();
    }

    public boolean createAccount(SignupDto signupDto) {
        if (isPresent())
            return false;

        return authentication.createAccount(signupDto);
    }

    public boolean login(LoginDto loginDto) {
        if (isLoggedIn())
            return false;

        return authentication.login(loginDto);
    }

    private boolean isLoggedIn(){
        return authentication.isAuthenticated();
    }
}
