------------------------------------------------------------------------
This is the project README file. Here, you should describe your project.
Tell the reader (someone who does not know anything about this project)
all they need to know. The comments should usually include at least:
------------------------------------------------------------------------

PROJECT TITLE:Game Library Project
PURPOSE OF PROJECT:
VERSION or DATE:
HOW TO START THIS PROJECT:
1. Clone or download the repository from GitHub.
2. Open the project folder in BlueJ.
3. Click Compile to compile all classes.
4. Create a new ⁠Gamelibrary⁠ instance on the object bench.
5. Create a new ⁠Menu⁠ instance and pass your ⁠Gamelibrary⁠ object as the parameter.
6. Right-click the ⁠Menu⁠ object and select ⁠startMenu()⁠.
7. Follow the prompts in the terminal window.

Menu Controls
Key
Action
1
Add a single-player game
2
Add a multiplayer game
3
Add an online game
4
Display all games
5
Check total game count
0
Exit

AUTHORS:
USER INSTRUCTIONS:
Add single-player, multiplayer, and online games
Categorize games by genre, platform, and age rating
Print out everything currently stored in your library
Check the total number of games added so far
Store different game subclasses together in a single ⁠ArrayList⁠

Project Structure:
Class
Role
Game
Base class holding shared attributes like title, genre, platform, and age rating
SinglePlayer
Extends Game with story length in hours and campaign details
Multiplayer
Extends Game with max player count and campaign details
Online
Extends Game with server region and subscription info
Gamelibrary
Holds the collection and handles adding, listing, and counting games
GameSession
Represents a play session
Menu
Reads terminal input and runs the interactive menu loop
Enumerations
We used enums for ⁠Genre⁠, ⁠Platform⁠, and ⁠AgeRating⁠ to restrict attributes to predefined options and avoid typos from raw strings.

Concepts Used
Inheritance: ⁠SinglePlayer⁠, ⁠Multiplayer⁠, and ⁠Online⁠ inherit common fields and methods from ⁠Game⁠.
Encapsulation: Fields are kept ⁠private⁠ and accessed through getters and setters.
Polymorphism: Different game subclasses live together in the same ⁠ArrayList⁠.
Enumerations: Keep game categories, platforms, and ratings consistent.
Loops & Conditionals: Drive the menu flow and handle user choices.
Scanner⁠: Reads user input from the terminal.

Tools
Java
BlueJ
Git & GitHub