
/**
 * Write a description of class Online here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Online extends Game {
    private String serverRegion;
    private boolean requiresSubscription;

    public Online(String title, Genre genre,
        Platform platform, AgeRating ageRating,
        String serverRegion, boolean requiresSubscription){

        super(title, genre, platform, ageRating);
        this.serverRegion = serverRegion;
        this.requiresSubscription = requiresSubscription;
    }

    @Override
    public String getGameModeDetails(){
        return "Online | Server Region: " + serverRegion
            + " | Requires Subscription: " + requiresSubscription;
    }

    public String getServerRegion(){
        return serverRegion;
    }

    public boolean requiresSubscription(){
        return requiresSubscription;
    }

    public void setServerRegion(String serverRegion){
        this.serverRegion = serverRegion;
    }

    public void setRequiresSubscription(boolean requiresSubscription){
        this.requiresSubscription = requiresSubscription;
    }

    @Override
    public boolean equals(Object obj){
        if(this == obj){
            return true;
        }

        if(obj == null || getClass() != obj.getClass()){
            return false;
        }

        Online other = (Online) obj;

        return java.util.Objects.equals(getTitle(), other.getTitle())
            && getGenre() == other.getGenre()
            && getPlatform() == other.getPlatform()
            && getAgeRating() == other.getAgeRating()
            && java.util.Objects.equals(serverRegion, other.serverRegion)
            && requiresSubscription == other.requiresSubscription;
    }

    @Override
    public String toString(){
        return "Title: " + getTitle()
            + " | Genre: " + getGenre()
            + " | Platform: " + getPlatform()
            + " | Age Rating: " + getAgeRating()
            + " | Server Region: " + serverRegion
            + " | Requires Subscription: " + requiresSubscription;
    }

    @Override
    public int hashCode(){
        return java.util.Objects.hash(getTitle(), getGenre(),
            getPlatform(), getAgeRating(), serverRegion,
            requiresSubscription);
    }
}