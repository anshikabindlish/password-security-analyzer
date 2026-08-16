import java.util.Scanner;

public class Main
{
    public static void main(String[] args) throws Exception
    {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a password: ");
        String password = scanner.nextLine();

        PasswordAnalyzer analyzer = new PasswordAnalyzer();

        PasswordResult result = analyzer.analyze(password);

        System.out.println("Score: " + result.getScore());
        System.out.println("Strength: " + result.getStrength());

        if (result.getIssues().isEmpty())
        {
            System.out.println("\nIssues:");
            System.out.println("None! Your password passed all security checks.");
        }
        else
        {
            System.out.println("\nIssues:");

            for (String issue : result.getIssues())
            {
                System.out.println("- " + issue);
            }
        }
        scanner.close();
    }
}
