import java.util.ArrayList;

public abstract class Game 
{
    private String title;
    private Genre genre;
    private Platform platform;
    private AgeRating ageRating;
    private ArrayList<Integer> ratings;

    public Game(String title, Genre genre, Platform platform, AgeRating ageRating)
    {
        this.title = title;
        this.genre = genre;
        this.platform = platform;
        this.ageRating = ageRating;
        ArrayList<Integer> ratings = new ArrayList<>();

    }

    public void addRating(int score){
        ratings.add(score);
    }
    
    public double getAverageRating(){
     if(ratings.isEmpty()){
         return 0.0;
     }
     
     int sum = 0;
     for(int score : ratings){
         sum += score;
     }
     return (double) sum / ratings.size();
    }
    
    public abstract String getGameModeDetails();
    
    public String getTitle(){
        return title;
    }
    
    public Genre getGenre(){
        return genre;
    }
    
    public Platform getPlatform(){
        return platform;
    }
    
    public AgeRating getAgeRating(){
        return ageRating;
    }
    
    public ArrayList<Integer> getRatings(){
        return ratings;
    }

}