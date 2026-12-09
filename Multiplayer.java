
/**
 * Write a description of class Multiplayer here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Multiplayer extends Game {
    private int maxPlayers;
    private boolean hasCampain;

    public Multiplayer(String title, Genre genre, 
        Platform platform, AgeRating ageRating,
        int maxPlayers, boolean hasCampain){

        super(title, genre, platform, ageRating);
        this.maxPlayers = maxPlayers;
        this.hasCampain = hasCampain;
    }

    @Override
    public String getGameModeDetails(){
        return "Multiplayer | Maximum Players: " 
            + maxPlayers + " | Has Campaign: " + hasCampain;
    }

    public int getMaxPlayers(){
        return maxPlayers;
    }

    public boolean hasCampain(){
        return hasCampain;
    }

    public void setMaxPlayers(int maxPlayers){
        this.maxPlayers = maxPlayers;
    }

    public void setHasCampain(boolean hasCampain){
        this.hasCampain = hasCampain;
    }

   
}