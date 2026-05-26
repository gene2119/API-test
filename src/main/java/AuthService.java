public class AuthService {

    public boolean isValidEmail(String email) {
        return email != null && !email.isEmpty() && email.contains("@");
    }

    public boolean isValidEmail2(String email) {
        return email != null && !email.isEmpty() && email.contains("@")&&
                email.indexOf("@") >0 &&email.indexOf("@") < email.length()-1;
    }

    public boolean login(String email, String password) {
        return email != null
                && password != null
                && email.contains("@")
                && password.length() >= 8;
    }

    boolean isValidUsername(String username){
        return  username != null
                &&!username.isEmpty()
                &&username.length()>=3
                &&username.length()<=8
                &&!username.isBlank();

    }
}

