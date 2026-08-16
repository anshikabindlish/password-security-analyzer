import java.util.ArrayList;


public class PasswordResult 
{
    private int score;
    private String strength;
    private ArrayList<String> issues;

    public PasswordResult(int score, String strength, ArrayList<String> issues)
    {
        this.score = score;
        this.strength = strength;
        this.issues = issues;
    }

    public int getScore()
    {
        return score;
    }

    public String getStrength()
    {
        return strength;
    }

    public ArrayList<String> getIssues()
    {
        return issues;
    }


}
