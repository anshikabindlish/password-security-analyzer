import java.util.ArrayList;

public class PasswordAnalyzer
{
    public PasswordResult analyze(String password) throws Exception
    {
        PasswordChecker checker = new PasswordChecker(password);

        boolean hasLength = checker.hasMinimumLength();
        boolean hasDigit = checker.hasDigit();
        boolean hasLower = checker.hasLower();
        boolean hasUpper = checker.hasUpper();
        boolean hasSpecial = checker.hasSpecial();

        boolean repeatedCharacters = checker.hasRepeatedCharacters();
        boolean sequentialCharacters = checker.hasSequentialCharacters();
        boolean commonPassword = checker.isCommonPassword();
        boolean simpleSequence = checker.isSimpleSequence();
        boolean predictablePattern = checker.hasPredictablePattern();

        int score = 0;
        int securityIssues = 0;

        ArrayList<String> issues = new ArrayList<>();

        if (password.length() >= 8 && password.length() <= 9)
        {
            score++;
        }
        else if (password.length() >= 10 && password.length() <= 11)
        {
            score += 2;
        }
        else if (password.length() >= 12)
        {
            score += 3;
        }
        if (hasDigit)
        {
            score++;
        }
        if (hasLower)
        {
            score++;
        }
        if (hasUpper)
        {
            score++;
        }
        if (hasSpecial)
        {
            score++;
        }

        if (repeatedCharacters)
        {
            securityIssues++;
            issues.add("Password contains repeated consecutive characters");
        }
        if (sequentialCharacters)
        {
            securityIssues++;
            issues.add("Password contains sequential characters");
        }
        if (commonPassword)
        {
            securityIssues++;
            issues.add("This password is commonly used and easy to guess");
        }
        if (simpleSequence)
        {
            securityIssues += 2;
            issues.add("Password is a simple predictable sequence");
        }
        if (predictablePattern)
        {
            securityIssues += 2;
            issues.add("Password follows a predictable letters-and-numbers pattern");
        }


        if (!hasLength)
        {
            issues.add("Password must have at least 8 characters");
        }

        if (!hasDigit)
        {
            issues.add("Password must have a number");
        }

        if (!hasLower)
        {
            issues.add("Password must have a lowercase character");
        }

        if (!hasUpper)
        {
            issues.add("Password must have an uppercase character");
        }

        if (!hasSpecial)
        {
            issues.add("Password must have a special character");
        }

        int finalScore = score - securityIssues;
        String strength = " ";

        if (finalScore >= 6)
        {
            strength = "Very Strong";
        }
        else if (finalScore == 5)
        {
            strength = "Strong";
        }
        else if (finalScore >= 3)
        {
            strength = "Moderate";
        }
        else if (finalScore >= 1)
        {
            strength = "Weak";
        }
        else
        {
            strength = "Very Weak";
        }

        PasswordResult result = new PasswordResult(finalScore, strength, issues);

        return result;
    }
}