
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

    
}