
/**
 * Write a description of class GameSession here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class GameSession
{
    // instance variables - replace the example below with your own
    private Game game;
    private int durationMinutes;
    private String date;

    /**
     * Constructor for objects of class GameSession
     */
    public GameSession(Game game, int durationMinutes, String date)
    {
        this.game = game;
        this.durationMinutes = durationMinutes;
        this.date = date;
    }

    public Game getGame(){
        return game;
    }
    
    public int getDurationMinutes(){
        return durationMinutes;
    }
    
    public String getDate(){
        return date;
    }
    
    @Override
    public String toString(){
        return "Date: " + date + " | Game: " + game.getTitle() + " | Duration: " + durationMinutes + " mins";
    }
}