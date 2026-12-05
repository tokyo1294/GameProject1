
/**
 * Write a description of class Multiplayer here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Multiplayer extends Game
{
    // instance variables
    private int maxPlayers;
    private boolean hasCampain;

    /**
     * Constructor for objects of class Multiplayer
     */
    public Multiplayer(String title, Genre genre, Platform platform, AgeRating ageRating, int maxPlayers, boolean isCoOp)
    {
        super(title, genre, platform, ageRating);
        this.maxPlayers = maxPlayers;
        this.hasCampain = hasCampain;
    }

    @Override
    public String getGameModeDetails(){
        return "Multiplayer | Maximum Players: " + maxPlayers + " | hasCampain: " + hasCampain;
    }

    public int getMaxPlayers(){
        return maxPlayers;
    }

    public boolean hasCampain(){
        return hasCampain;
    }
}
    