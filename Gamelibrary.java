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
    public ArrayList<Game> games;
    int index = 0;
    /**
     * Constructor for objects of class Gamelibrary
     */
    public Gamelibrary()
    {
        games = new ArrayList<>();

    }

    public void displayGames(){
        if(games.isEmpty()){
            System.out.println("No games have been added.");
        }
        else{
            for(Game game : games){
                System.out.println("Title: " + game.getTitle());
                System.out.println("Genre: " + game.getGenre());
                System.out.println("Platform: " + game.getPlatform());
                System.out.println("Age Rating: " + game.getAgeRating());
                System.out.println(game.getGameModeDetails());
                System.out.println("--------------------");
            }
        }
    }

    public int getGameCount(){
        return games.size();
    }
    public void addGame(Game game){
        games.add(game);
    }
}