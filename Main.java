
import java.util.Scanner;

public class Main
{
    private Gamelibrary library;
    private Scanner scanner;

    public Main(Gamelibrary library)
    {
        this.library = library;
        scanner = new Scanner(System.in);
    }
    
    public static void main(String[] args) {
        Menu menu = new Menu(new Gamelibrary());
        menu.startMenu();
    }

    public void startMenu(){
        int choice = -1;

        while(choice != 0){
            System.out.println("===== GAME LIBRARY =====");
            System.out.println("1. Add Single-Player Game");
            System.out.println("2. Add Multiplayer Game");
            System.out.println("3. Add Online Game");
            System.out.println("4. Display All Games");
            System.out.println("5. Check Number of Games");
            System.out.println("0. Exit");
            System.out.println("========================");
            System.out.print("Enter your choice: ");
            while(!scanner.hasNextInt()){
                System.out.println(" Invalid choice, please enter a valid number.");
                scanner.nextLine();
            }

            choice = scanner.nextInt();
            scanner.nextLine();

            if(choice == 1){
                addSinglePlayer();
            }
            else if(choice == 2){
                addMultiplayer();
            }
            else if(choice == 3){
                addOnlineGame();
            }
            else if(choice == 4){
                library.displayGames();
            }
            else if(choice == 5){
                System.out.println("Total Games: "
                    + library.getGameCount());
            }
            else if(choice == 0){
                System.out.println("Closing Game Library.");
            }
            else{
                System.out.println("Invalid choice.");
            }
        }
    }

    public void addSinglePlayer(){
        System.out.print("Enter game title: ");
        String title = scanner.nextLine();

        Genre genre = selectGenre();
        Platform platform = selectPlatform();
        AgeRating ageRating = selectAgeRating();

        System.out.print("Enter story hours: ");
        int storyHours = scanner.nextInt();

        System.out.print("Has campaign (true/false): ");
        boolean hasCampaign = scanner.nextBoolean();
        scanner.nextLine();

        SinglePlayer game = new SinglePlayer(title, genre,
            platform, ageRating, storyHours, hasCampaign);

        library.addGame(game);

        System.out.println("Game successfully added!");
    }

    public void addMultiplayer(){
        System.out.print("Enter game title: ");
        String title = scanner.nextLine();

        Genre genre = selectGenre();
        Platform platform = selectPlatform();
        AgeRating ageRating = selectAgeRating();

        System.out.print("Enter maximum players: ");
        int maxPlayers = scanner.nextInt();

        System.out.print("Has co-op (true/false): ");
        boolean isCoOp = scanner.nextBoolean();
        scanner.nextLine();

        Multiplayer game = new Multiplayer(title, genre,
            platform, ageRating, maxPlayers, isCoOp);

        library.addGame(game);

        System.out.println("Game successfully added!");
    }

    public void addOnlineGame(){
        System.out.print("Enter game title: ");
        String title = scanner.nextLine();

        Genre genre = selectGenre();
        Platform platform = selectPlatform();
        AgeRating ageRating = selectAgeRating();

        System.out.print("Enter server region: ");
        String serverRegion = scanner.nextLine();

        System.out.print("Requires subscription (true/false): ");
        boolean requiresSubscription = scanner.nextBoolean();
        scanner.nextLine();

        Online game = new Online(title, genre,
            platform, ageRating, serverRegion, requiresSubscription);

        library.addGame(game);

        System.out.println("Game successfully added!");
    }

    public Genre selectGenre(){
        for(Genre genre : Genre.values()){
            System.out.println(genre);
        }

        System.out.print("Enter genre: ");
        return Genre.valueOf(scanner.nextLine().toUpperCase());
    }

    public Platform selectPlatform(){
        for(Platform platform : Platform.values()){
            System.out.println(platform);
        }

        System.out.print("Enter platform: ");
        return Platform.valueOf(scanner.nextLine().toUpperCase());
    }

    public AgeRating selectAgeRating(){
        for(AgeRating rating : AgeRating.values()){
            System.out.println(rating);
        }

        System.out.print("Enter age rating: ");
        return AgeRating.valueOf(scanner.nextLine().toUpperCase());
    }
}