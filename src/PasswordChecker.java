import java.io.File;
import java.util.Scanner;

public class PasswordChecker 
{
    private String password;

    public PasswordChecker(String password)
    {
        this.password = password;
    }

    public boolean hasMinimumLength()
    {
        return password.length() >= 8;
    }

    public boolean hasDigit()
    {
        for (int i = 0; i < password.length(); i++)
        {
            if (Character.isDigit(password.charAt(i)))
            {
                return true;
            }
        }
        return false;
    }

    public boolean hasLower()
    {
        for (int i = 0; i < password.length(); i++)
        {
            if (Character.isLowerCase(password.charAt(i)))
            {
                return true;
            }
        }
        return false;
    }

    public boolean hasUpper()
    {
        for (int i = 0; i < password.length(); i++)
        {
            if (Character.isUpperCase(password.charAt(i)))
            {
                return true;
            }
        }
        return false;
    }

    String special = "!@#$%^&*_-+?";

    public boolean hasSpecial()
    {
        for (int i = 0; i < password.length(); i++)
        {
            if (special.indexOf(password.charAt(i)) != -1)
            {
                return true;
            }
        }
        return false;
    }

    public boolean hasRepeatedCharacters()
    {
        for (int i = 1; i < password.length(); i++)
        {
            if (password.charAt(i) == password.charAt(i - 1))
            {
                return true;
            }
        }

        return false;
    }

    public boolean hasSequentialCharacters()
    {
        int sequenceLength = 1;

        for (int i = 1; i < password.length(); i++)
        {
            if (password.charAt(i) == password.charAt(i - 1) + 1)
            {
                sequenceLength++;

                if (sequenceLength >= 3)
                {
                    return true;
                }
            }
            else
            {
                sequenceLength = 1;
            }
        }

        return false;
    }

    public boolean isCommonPassword() throws Exception
    {
        Scanner fileScanner = new Scanner(new File("common-passwords.txt"));

        while (fileScanner.hasNextLine())
        {
            String commonPassword = fileScanner.nextLine();

            if (password.equalsIgnoreCase(commonPassword))
            {
                fileScanner.close();
                return true;
            }
        }

        fileScanner.close();
        return false;
    }

    public boolean isSimpleSequence()
    {
        if (password.length() < 3)
        {
            return false;
        }

        boolean ascending = true;
        boolean descending = true;

        for (int i = 1; i < password.length(); i++)
        {
            if (password.charAt(i) != password.charAt(i - 1) + 1)
            {
                ascending = false;
            }

            if (password.charAt(i) != password.charAt(i - 1) - 1)
            {
                descending = false;
            }
        }

        return ascending || descending;
    }

    public boolean hasPredictablePattern()
    {
        int firstDigit = -1;

        for (int i = 0; i < password.length(); i++)
        {
            if (Character.isDigit(password.charAt(i)))
            {
                firstDigit = i;
                break;
            }
        }

        if (firstDigit == -1 || firstDigit == 0)
        {
            return false;
        }

        for (int i = 0; i < firstDigit; i++)
        {
            if (!Character.isLetter(password.charAt(i)))
            {
                return false;
            }
        }

        for (int i = firstDigit; i < password.length(); i++)
        {
            if (!Character.isDigit(password.charAt(i)))
            {
                return false;
            }
        }

        return true;
    }


}
