public class PasswordStrengthChecker {

    public static String checkStrength(String password){

        int score = 0;

        if(password.length() >= 8)
            score++;

        if(password.matches(".*[A-Z].*"))
            score++;

        if(password.matches(".*[0-9].*"))
            score++;

        if(password.matches(".*[!@#$%^&*].*"))
            score++;

        if(score <= 1)
            return "Weak";

        else if(score <= 3)
            return "Medium";

        else
            return "Strong";
    }
}
