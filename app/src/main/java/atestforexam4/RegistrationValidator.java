package atestforexam4;

import java.util.regex.Pattern;

public class RegistrationValidator {
    public boolean validate(String name, String surname, String email, String pass, String passConfirm) {
      
      
        if (name.isEmpty() || surname.isEmpty() || email.isEmpty() || pass.isEmpty()) return false;
        if (!Pattern.matches("^[a-zA-Z]{1,10}$", name)) return false;
        if (!Pattern.matches("^[a-zA-Z]{1,10}$", surname)) return false;

        if (!email.contains("@")) return false;

        if (pass.length() < 6 || pass.length() > 16) return false;

        
        return pass.equals(passConfirm);
    }
}