public class PasswordAnalyzerTest
{
    public static void main(String[] args) throws Exception
    {

        PasswordAnalyzer analyzer = new PasswordAnalyzer();

        testPassword(analyzer, "password", "Very Weak");
        testPassword(analyzer, "12345678", "Very Weak");
        testPassword(analyzer, "Password123", "Weak");
        testPassword(analyzer, "rT7!kQ2@zP9#", "Very Strong");

        System.out.println();

        testSimpleSequence("12345678", true);
        testSimpleSequence("87654321", true);
        testSimpleSequence("abcdef", true);
        testSimpleSequence("rT7!kQ2@zP9#", false);

        System.out.println();

        testPredictablePattern("Password123", true);
        testPredictablePattern("hello123", true);
        testPredictablePattern("abc123", true);
        testPredictablePattern("rT7!kQ2@zP9#", false);
        testPredictablePattern("12345678", false);
    }

    public static void testPassword(PasswordAnalyzer analyzer, String password, String expectedStrength) throws Exception
    {
        PasswordResult result = analyzer.analyze(password);

        if (result.getStrength().equals(expectedStrength))
        {
            System.out.println("PASS: " + password);
        }
        else
        {
            System.out.println("FAIL: " + password);
            System.out.println("Expected: " + expectedStrength);
            System.out.println("Got: " + result.getStrength());
        }
    }

    public static void testSimpleSequence(String password, boolean expected) 
    {
        PasswordChecker passwordChecker = new PasswordChecker(password);

        boolean result = passwordChecker.isSimpleSequence();

        if (result == expected)
        {
            System.out.println("PASS: Sequence test - " + password);
        }
        else
        {
            System.out.println("FAIL: Sequence test - " + password);
            System.out.println("Expected: " + expected);
            System.out.println("Got: " + result);
        }
    }


    public static void testPredictablePattern(String password, boolean expected) 
    {
        PasswordChecker passwordChecker = new PasswordChecker(password);

        boolean result = passwordChecker.hasPredictablePattern();

        if (result == expected)
        {
            System.out.println("PASS: Predictable Pattern test - " + password);
        }
        else
        {
            System.out.println("FAIL: Predictable Pattern test - " + password);
            System.out.println("Expected: " + expected);
            System.out.println("Got: " + result);
        }
    }
}
