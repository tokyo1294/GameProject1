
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

    @Override
    public boolean equals(Object obj){
        if(this == obj){
            return true;
        }

        if(obj == null || getClass() != obj.getClass()){
            return false;
        }

        Multiplayer other = (Multiplayer) obj;

        return java.util.Objects.equals(getTitle(), other.getTitle())
            && getGenre() == other.getGenre()
            && getPlatform() == other.getPlatform()
            && getAgeRating() == other.getAgeRating()
            && maxPlayers == other.maxPlayers
            && hasCampain == other.hasCampain;
    }

    @Override
    public String toString(){
        return "Title: " + getTitle()
            + " | Genre: " + getGenre()
            + " | Platform: " + getPlatform()
            + " | Age Rating: " + getAgeRating()
            + " | Maximum Players: " + maxPlayers
            + " | Has Campaign: " + hasCampain;
    }

    @Override
    public int hashCode(){
        return java.util.Objects.hash(getTitle(), getGenre(),
            getPlatform(), getAgeRating(), maxPlayers, hasCampain);
    }
}