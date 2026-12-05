
/**
 * Write a description of class SinglePlayer here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class SinglePlayer extends Game
{
    // instance variables - replace the example below with your own
    private int storyHours;
    private boolean hasCampaign;

    /**
     * Constructor for objects of class SinglePlayer
     */
    public SinglePlayer(String title, Genre genre, Platform platform, AgeRating ageRating,int storyHours, boolean hasCampaign)
    {
        super(title, genre, platform, ageRating);
        this.storyHours = storyHours;
        this.hasCampaign = hasCampaign;
    }

    @Override
    public String getGameModeDetails(){
        return "Single-Player | Story Hours: " + storyHours + " | Has Campaign: " + hasCampaign;
    }
    
    public int getStoryHours(){
        return storyHours;
    }
    
    public boolean hasCampaign(){
        return hasCampaign;
    }
}