import java.util.ArrayList;

/**
 * Write a description of class Gamelibrary here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Gamelibrary  
{
    // instance variables - replace the example below with your own
    public ArrayList<String> games;
    int index = 0;
    /**
     * Constructor for objects of class Gamelibrary
     */
    public Gamelibrary()
    {
        games = new ArrayList<>();
        
        }
    public void download(String gamename)
    {
     games.add("Fortnite");  
    }
    /**
     * An example of a method - replace this comment with your own
     *
     * @param  y  a sample parameter for a method
     * @return    the sum of x and y
     */
    public void listGames()
    {
        
        if(index >= 0 && index < games.size()) {
            String gamelist = games.get(index);
            System.out.println(games);
            index++;
        }
    }
}