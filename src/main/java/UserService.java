public class UserService {

    public boolean isValidAge(int age) {
        return age >= 18 && age <= 60;

    }
    public boolean isValidPassword(String password) {
        return password.length() >= 8 && password.length() <= 20;
    }

    public int calculateDiscount(int amount) {
        if (amount < 1000) return 0;
        if (amount <= 5000) return 5;
        return 10;
    }

    public boolean register(String email, String password) {
        return email.contains("@") && password.length() >= 8;
    }



}

