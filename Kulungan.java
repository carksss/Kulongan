    import java.util.Scanner;
import java.util.InputMismatchException;

//inital value of the distance 534
//process of distance and time 650 
// map and its details 338 - 490
//javac -encoding UTF8 Kulungan.java
//java -Dfile.encoding=UTF-8 Kulungan

public class Kulungan {
    static final int consoleWidth =  160;
    static final int consoleWidthB = 130;
    static final int consoleWidthC = 170;

    private static final int TOTAL_TIME = 300;
    private static int remainingTime = TOTAL_TIME;
    private static int currentFloor = 1;
    private static int currentRoom = 1;
    private static boolean[] roomsCleared = new boolean[5];
    private static final String RED = "\u001B[31m";
    private static final String ORANGE = "\u001B[38;5;214m";
    private static final String YO = "\u001B[38;5;178m";
    private static final String WHITE = "\u001B[37m";
    private static final String YELLOW = "\u001B[33m";
    private static final String DG = "\u001B[90m";
    private static final String BY = "\u001B[38;5;94m";
    private static final String RESET = "\u001B[0m";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String keyArt = """
                                                                                            ████████  
                                                                                            ███    ███ 
                                                                ██████████████████████████████      ███
                                                                ████ \u001B[37mType 'enter' to start\u001B[0m \u001B[38;5;94m███      ███
                                                                ██████████████████████████████      ███
                                                                ███  ███                    ███    ███ 
                                                                ███  ███                     ████████\u001B[0m   
""";
        
        String lockArt = """
                                       
                                                                             ██████████████      
                                                                            ██            ██     
                                                                           ██              ██    
                                                                           ██              ██    
                                                                           ██              ██    
                                                                           ██              ██    
                                                                           ██              ██   
                                                                        \u001B[38;5;214m████████████████████████ 
                                                                        ████████████████████████ 
                                                                        ████████████████████████ 
                                                                        ███████████  ███████████ 
                                                                        ██████████    ██████████ 
                                                                        ██████████    ██████████ 
                                                                        ███████████  ███████████ 
                                                                        ████████████████████████ 
                                                                        ████████████████████████ 
                                                                        ████████████████████████\u001B[0m
    """;

        String asciiArtE = """
                                                                                                                                     
                    ┌██████████  ┌─████████   ┌─█████████  ┌─████████   ┌─████████  │██████████    ┌─███████    ┌─████████    ████████   ┌─██    ┌─██   
                    │██─────┐██  │██─────┐██  │██─────┐██  │██────┐ ██  │██────┐ ██ │██─────┐██    │██─────┐██  │██────┐ ██  ██────┐ ██  │████  ┌┘████  
                    │██     └──  │██     └──  │██     └──  │██    │ ██  │██    │ ██ │██     └──    │██     │██  │██    │ ██  ██    │ ██  │██│██ │██ ██  
                    │██          │██          │██          │██████████  │██    │ ██ │██            │██     │██  │██    │ ██  ██    │ ██  │██└┐████ │██  
                    │████████    │██████████  │██          │██────┐ ██  │█████████  │████████      │█████████   │██    │ ██  ██    │ ██  │██ └┐██  │██  
                    │██──────    └───────┐██  │██          │██    │ ██  │██──────── │██───────     │██──┐██     │██    │ ██  ██    │ ██  │██  └──  │██  
                    │██                  │██  │██          │██    │ ██  │██         │██            │██  └┐██    │██    │ ██  ██    │ ██  │██       │██  
                    │██      ██  │██     │██  │██      ██  │██    │ ██  │██         │██      ██    │██   └┐██   │██    │ ██  ██    │ ██  │██       │██  
                    │██████████  └┐████████   └┐████████   │██    │ ██  │██         │██████████    │██    └┐███ └┐████████    ████████   │██       │██  
                    └──────────   └────────    └────────   └──    └───  └──         └──────────    └──     └──── └────────               └──       └─   
                                                                                                                                                        
                    \u001B[90m████████████████████████████████████████████████████████████████████████████████████████████████████████████████████████████████\u001B[0m                                  
        """;
        System.out.println("");
        System.out.println(RED + asciiArtE + RESET);
        System.out.println(WHITE + lockArt + RESET);
        System.out.println(BY + keyArt + RESET);

        while (true) {
            System.out.print(" ".repeat(consoleWidth / 2 - 5));  
            String enter = sc.nextLine().trim().toLowerCase();

            if (enter.equals("enter")) {
                System.out.println(centerText("Game starting!", consoleWidth));
                showMenu(sc);
                break; 
            } else {
                System.out.println(centerText(RED+"Invalid input. Please type 'enter'."+RESET, consoleWidthC));
            }
        }
        sc.close();
    }
// menu of the game
    public static void showMenu(Scanner sc) {
        while (true) {
            String menu = """

                                ┌───────────────────────────────────────────────────────────────────────────────────────────────────────────────┐ 
                                │  ┌─────────────────────────────────────────────────────────────────────────────────────────────────────────┐  │ 
                                │  │                                                                                                         │  │ 
                                │  │                                                                                                         │  │ 
                                │  │                                                                                                         │  │ 
                                │  │                                                                                                         │  │ 
                                │  │                                                                                                         │  │ 
                                │  │                               ┌─────────────────────────────────────────┐       ┌───────────────────────┐  │ 
                                │  │                               │ ======================================= │       │┌─────────────┬────────│  │ 
                                │  │                               │                                         │       ││             │        │  │ 
                                │  │                               │     │██ ┌┘██ │████ │██   │█ │█   │█     │       ││             │        │  │ 
                                │  │                               │     │█│█│█│█ │█    │█│█  │█ │█   │█     │       ││             │        │  │ 
                                │  │                               │     │█└┐█ │█ │███  │█└┐█ │█ │█   │█     │       ││             │        │  │ 
                                │  │                               │     │█ └─ │█ │█    │█ └┐█│█ │█   │█     │       ││             │        │  │ 
                                │  │                               │     │█    │█ │████ │█  └┐██ └┐████      │       ││            o│o       │  │ 
                                │  │                               │    ─┴─    └─ └──── ┴─   └──  └────      │       ││             │        │  │ 
                                │  │                               │  ====================================== │       ││             │        │  │ 
                                │  │                               │                                         │       ││             │        │  │ 
                                │  │                               │                                         │       ││             │        │  │ 
                                │  │                               │          ======================         │       ││             │        │  │ 
                                │  │                               │          │                    │         │       │└─────────────┴────────│  │ 
                                │  │                               │ ┌─┐      │   [1] Play         │         │       └───────────────────────┘  │ 
                                │  │                               │ ├─┤      │                    │         │                               │  │ 
                                │  │                               │ │ │      │                    │         │                               │  │ 
                                │  │                               │ └─┘      │   [2] About Game   │         │                               │  │ 
                                │  │                               │          │                    │         │                               │  │ 
                                │  │                               │          │                    │         │                               │  │ 
                                │  │                               │          │   [3] Exit         │         │                               │  │ 
                                │  │                               │          │                    │         │                               │  │ 
                                │  │                               │          ======================         │                               │  │ 
                                │  │                               │                                         │                               │  │ 
                                │  │                               │                                         │                               │  │ 
                                │  │                               │                                         │                               │  │ 
                                │  │   ┌┐─┌┐─┌┐─┌┐─┌┐─┌┐─┌┐─┌┐─┌┐  │                                         │                               │  │ 
                                │  │   ││ ││ ││ ││ ││ ││ ││ ││ ││  │                                         │                               │  │ 
                                │  │   ││ ││ ││ ││ ││ ││ ││ ││ ││  │                                         │                               │  │ 
                                │  │   ││ ││ ││ ││ ││ ││ ││ ││ ││  │                                         │                               │  │ 
                                │  │   └┘─└┘─└┘─└┘─└┘─└┘─└┘─└┘─└┘  └─────────────────────────────────────────┘                               │  │ 
                                │  └─────────────────────────────────────────────────────────────────────────────────────────────────────────┘  │ 
                                └───────────────────────────────────────────────────────────────────────────────────────────────────────────────┘
            """;
            System.out.println(menu);
            System.out.println(centerText("Select a number (1-3): ", consoleWidth));

            System.out.print(" ".repeat(consoleWidth / 2 - 2));  
            if (!sc.hasNextInt()) {
                System.out.println(centerText(RED+"Invalid input. Please enter a number (1-3)."+RESET, consoleWidthC));
                sc.next();  
                continue;
            }

            int choice = sc.nextInt();
            sc.nextLine(); 

            switch (choice) {
                case 1:
                    loadingScreen("Starting the game");
                    PlayGame(sc); 
                    return; 
                case 2:
                    loadingScreen("Opening");
                    System.out.println(centerText("About the game Opened!", consoleWidth));
                    AboutTheGame(sc);
                    break;
                case 3:
                    if (confirmExit(sc)) {
                        System.out.println(" ");
                        loadingScreen("Exiting the game");
                        printGoodbyeArt(); 
                        System.exit(0);
                    } else {
                        System.out.println(centerText("Exit canceled!", consoleWidth));
                    }
                    break;
                
                default:
                    System.out.println(centerText(RED+"Invalid input. Please enter a number (1-3)."+RESET, consoleWidth));
            }
        }
    }
// exit of the game (3)
    public static boolean confirmExit(Scanner sc) {
        while (true) {
            System.out.println("\n" + centerText("Are you sure you want to exit?", consoleWidth));
            System.out.println(centerText("[1] Confirm", consoleWidth));
            System.out.println(centerText("[2] Cancel", consoleWidth));
            System.out.print(centerText("> ", consoleWidth));  
            System.out.flush();  

            if (!sc.hasNextInt()) {
                System.out.println(centerText(RED+"Invalid input. Please enter [1] or [2]."+RESET, consoleWidth));
                sc.next(); 
                continue;
            }

            int input = sc.nextInt();
            sc.nextLine(); 

            if (input == 1) {
                return true;
            } else if (input == 2) {
                return false;
            } else {
                System.out.println(centerText(RED+"Invalid input. Please enter [1] or [2]."+RESET, consoleWidth));
            }
        }
    }
// for loadings 
    public static void loadingScreen() {
        loadingScreen("Loading");
    }

    public static void loadingScreen(String message) {
        String[] loadingMessages = {".", "..", "..."};

        for (int i = 0; i < 10; i++) {
            String loadingText = message + loadingMessages[i % loadingMessages.length];
            System.out.print("\r" + centerText(loadingText, consoleWidth));
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println("Thread interrupted.");
                break;
            }
        }
        System.out.println();
    }

    public static String centerText(String text, int width) {
        int padding = (width - text.length()) / 2;
        return " ".repeat(Math.max(0, padding)) + text;
    }

    public static void printGoodbyeArt() {
        String goodbyeArt = """



                                    │████████████                              │██  │██                               │██ │██
                                    │██      │ ██                              │██  │██                               │██ │██
                                    │██      └───                              │██  │██                               │██ │██
                                    │██                                        │██  │██                               │██ │██
                                    │██ │████████ │█████████ │█████████ │█████████  │█████████ │██    │██ │█████████  │██ │██
                                    │██ └────┐ ██ │██   │ ██ │██   │ ██ │██   │ ██  │██   │ ██ │██    │██ │██   ─ ██  │██ │██
                                    │██      │ ██ │██   │ ██ │██   │ ██ │██   │ ██  │██   │ ██ │██    │██ │█████████  ├── ┼──
                                    │██      │ ██ │██   │ ██ │██   │ ██ │██   │ ██  │██   │ ██ │██    │██ │██───────         
                                    │████████████ │█████████ │█████████ │█████████  │█████████ │█████████ │█████████  │██ │██
                                    └──────────── └───────── └───────── └─────────  └───────── └──────┬██ └─────────  └── └──
                                                                                                      │██                    
                                                                                               │█████████                     
""";
        System.out.println(ORANGE + goodbyeArt + RESET);
    }
// structure of the about game settings
    public static void AboutTheGame(Scanner sc) {
        String ATGTArt = """

                                             ▄▄▄                    ▄      ▄  ▄               ▄▄▄                    
                                            █   █ █               ▀▀█▀▀  ▀▀█▀▀█              █   █                   
                                            █▄▄▄█ █▄▄▄   ▄▄▄  ▄   ▄ █      █  █▄▄▄   ▄▄▄     █      ▄▄▄▄ ▄▄ ▄▄  ▄▄▄  
                                            █   █ █   █ █   █ █   █ █      █  █   █ █▄▄▄█    █ ▀▀█  ▄▄▄█ █ █ █ █▄▄▄█ 
                                            █   █ █   █ █   █ █   █ █      █  █   █ █   ▄    █   █ █   █ █   █ █   ▄ 
                                            ▀   ▀  ▀▀▀   ▀▀▀   ▀▀▀  ▀      ▀  ▀   ▀  ▀▀▀▀     ▀▀▀   ▀▀▀▀ ▀   ▀  ▀▀▀▀ 
""";
        System.out.println(RED + ATGTArt + RESET);

        String ATRArt = ("""     
                                        Welcome to Escape Room, a 2D console-based escape room adventure where you must navigate through
                                    a mysterious underground bunker. The game takes place in a multi-level structure with three sublevel
                                    floors, each containing a unique room filled with puzzles and obstacles.

                                        Your objective is to explore each room and solve challenging puzzles to find your way out.
                                    But beware, time is ticking, and not everything is as it seems. Will you be able to escape before
                                    IT'S TOO LATE?
    """);

        
        String lineArt = """
                                      ████████████████████████████████████████████████████████████████████████████████████████████████████████████████ 
                """;
        System.out.println(lineArt);
        System.out.println(ATRArt);

        String GIArt = """
                                                             _______________________________________
                                                            |                                       |
                                                            |         \u001B[37mContinue to gameinfo?\u001B[0m         \u001B[38;5;178m|
                                                            |\u001B[0m           \u001B[37m[1] YES OR [2] NO\u001B[0m           \u001B[38;5;178m|
                                                            |_______________________________________|
""";
        System.out.println(YO + GIArt + RESET);

        while (true) {
            System.out.print(centerText("Enter here: ", consoleWidth));

            if (!sc.hasNextInt()) {
                System.out.println(centerText(RED+"Invalid input."+RESET, consoleWidth));
                sc.next();
                continue;
            }

            int deci = sc.nextInt();
            sc.nextLine(); 

            if (deci == 1) {
                loadingScreen("Loading");
                MapInfo(sc); // to the map w informations about the challenges
                break;

            } else if (deci == 2) {
                loadingScreen("Returning to the menu");
                showMenu(sc);// return to menu
            } else {
                System.out.println(centerText(RED+"Invalid input. Please enter the given options."+RESET, consoleWidth));
            }
        }
    }

    public static void MapInfo(Scanner sc){
        String mapArt = """

                                                                ███    ███  ██████  ███████  
                                                                ████  ████ ██    ██ ██    ██ 
                                                                ██ ████ ██ ██    ██ ██    ██ 
                                                                ██  ██  ██ ████████ ███████  
                                                                ██      ██ ██    ██ ██                    
""";

        String mapinfoArt = """
                    ┌───────────────────────────────────────────────────────────────────────────────────────────────────────────────┐    
                    │  ┌─────────────────────────────────────────────────────────────────────────────────────────────────────────┐  │    
                    │  │    \u001B[31mMAP OF THE BUNKER                                                             ROOM 1\u001B[0m                 │  │    
                    │  └─────────────────────────────────────────────────────────────────────────────────────────────────────────┘  │    
                    │                                                                                                               │    
                    │                     ████████████████████████████████████████████████████████████████████                      │    
                    │                     █                                  █                               █                      │    
                    │                     █ ──┐                              █                               ████████               │    
                    │                     █   │             <───            ┌█┐           <─────            ┌█┐     █               │    
                    │                     █   └───┐                         │ │                             │ │     █               │    
                    │                     █       │          EXIT           │ │           ROOM 5            │ │     █               │    
                    │                     █       └───┐                     │ │                             │ │     █               │    
                    │                     █           │                     └█┘                             └█┘     █               │    
                    │                     █           └───┐                  █                               ███────█               │    
                    │                     █               │                  █                               █ █────█               │    
                    │                     ████████████████████████████████████████████████████████████████████ █────█               │    
                    │                     █                                  █                               █ █────█               │    
                    │                     █                                  █                               █ █────█               │    
                    │             █████████                                  █                               ███────█               │    
                    │             █      ┌█┐              ─────>            ┌█┐           ─────>            ┌█┐     █               │    
                    │             █      │ │                                │ │                             │ │     █               │    
                    │             █      │ │              ROOM 3            │ │           ROOM 4            │ │     █               │    
                    │             █      │ │                                │ │                             │ │     █               │    
                    │             █      └█┘                                └█┘                             └█┘     █               │    
                    │             █       █                                  █                               ████████               │    
                    │             ██────███                                  █                               █                      │    
                    │             ██────█ █                                  █                               █                      │    
                    │             ██────█ ████████████████████████████████████████████████████████████████████                      │    
                    │             ██────█ █                                  █                               █                      │    
                    │             ██────█ █                                  █                               █                      │    
                    │             ██────███                                  █                               █                      │    
                    │             █      ┌█┐              <─────            ┌█┐      <─────       START      █                      │    
                    │             █      │ │                                │ │                     O        █                      │    
                    │             █      │ │              ROOM 2            │ │      ROOM 1        ███       █                      │    
                    │             █      │ │                                │ │                     █        █                      │    
                    │             █      └█┘                                └█┘                              █                      │    
                    │             █████████                                  █                               █                      │    
                    │                     █                                  █                               █                      │    
                    │                     ████████████████████████████████████████████████████████████████████                      │    
                    └───────────────────────────────────────────────────────────────────────────────────────────────────────────────┘
""";
        System.out.println("");
        System.out.println(RED + mapArt + RESET);
        System.out.println(DG + mapinfoArt + RESET);//display the map of the bunker
        
        String PTDArt = """
                                                                         _______________________________________
                                                                        |                                       |
                                                                        |          \u001B[37mProceed to details?\u001B[0m          \u001B[38;5;178m|
                                                                        |\u001B[0m           \u001B[37m[1] YES OR [2] NO\u001B[0m           \u001B[38;5;178m|
                                                                        |_______________________________________|
            """;
                System.out.println(YO + PTDArt + RESET);

                while(true){
                    System.out.print(centerText("Enter here: ", consoleWidth));
    
                    if (!sc.hasNextInt()) {
                        System.out.println(centerText(RED+"Invalid input."+RESET, consoleWidth));
                        sc.next(); // clear the invalid input
                        continue;
                    }
    
                    int yesno = sc.nextInt();
                    sc.nextLine();
    
                    if (yesno == 1){
                        loadingScreen("Proceeding");
                        System.out.println("");
                        mapDetails(sc);
                        break;
                    }else if (yesno == 2){
                        loadingScreen("Going back to menu");
                        showMenu(sc);
                    }else {
                        System.out.println(centerText(RED+"Invalid input. Please enter the given options."+RESET, consoleWidth));
                    }  
            }
        }
        public static void mapDetails(Scanner sc){
            String detailArt = """  

                                                            ██████  ██████ ██████  ██████  ██ ██      ██████
                                                            ██   ██ ██       ██   ██    ██ ██ ██     ██     
                                                            ██   ██ ████     ██   ██    ██ ██ ██     ███████
                                                            ██   ██ ██       ██   ████████ ██ ██          ██
                                                            ██████  ██████   ██   ██    ██ ██ ██████ ██████ 
        """;
            System.out.println(RED + detailArt + RESET);

            System.out.println("""
                
                                            Room 1:  Need to solve the problem to get the key in order to get out of the room.
                                            Type of challenge: Word Problem
                                            Distance to exit: 100 meters

                                            Room 2:  Need to solve the problem to get the key in order to get out of the room.
                                            Type of challenge: Guess the Planet.
                                            Distance to exit: 80 meters

                                            Room 3:   Need to solve the problem to get the key in order to get out of the room.
                                            Type of challenge: Math problem.
                                            Distance to exit: 60 meters

                                            Room 4: Need to solve the problem to get the key in order to get out of the room.
                                                    There'll be additional problem that will give you extra time if you answer
                                                    it right
                                            Type of challenge: Guess the Riddle.
                                            Type of challenge for the addtional problem: History Question.
                                            Distance to exit: 40 meters

                                            Room 5:  Need to solve the problem to get the key in order to get out of the room.
                                            Type of challenge: Guess who.
                                            Distance to exit: 20 meters

        """);

        String PTGArt = """
                                                                         _______________________________________
                                                                        |                                       |
                                                                        |            \u001B[37mPlay the game?\u001B[0m             \u001B[38;5;178m|
                                                                        |\u001B[0m           \u001B[37m[1] YES OR [2] NO\u001B[0m           \u001B[38;5;178m|
                                                                        |_______________________________________|
            """;
                System.out.println(YO + PTGArt + RESET);

            while(true){
                System.out.print(centerText("Enter here: ", consoleWidth));

                if (!sc.hasNextInt()) {
                    System.out.println(centerText(RED+"Invalid input. Please enter a number."+RESET, consoleWidth));
                    sc.next(); 
                    continue;
                }

                int yesno = sc.nextInt();
                sc.nextLine();

                if (yesno == 1){
                    loadingScreen("Game starting");
                    System.out.println(centerText("Game started!\n", consoleWidth));
                    PlayGame(sc);
                    break;
                }else if (yesno == 2){
                    loadingScreen("Exiting the game");
                    printGoodbyeArt();
                    System.exit(0);
                }else {
                    System.out.println(centerText(RED+"Invalid input. Please enter the given options."+RESET, consoleWidth));
                }  
        }
    }
 // the game structure
    public static void PlayGame(Scanner sc) {
        String[] answers = new String[6];//1d array that stores the answers
        String welcomeArt = """
                            │█    │█     │█                          █           █ │█           │█▀▀▀▄           │█ ▄▀             
                            │█ │█ │█│█▀▀█│█│█▀▀█│█▀▀█│█▀█▀█│█▀▀█   │███│█▀▀█   │███│█▀▀█│█▀▀█   │█ ▄▄█ │█  █│█▀▀▄│██  │█▀▀█│█▀▀▄   
                            │█ │█ │█│█▀▀▀│█│█   │█  █│█│█│█│█▀▀▀   └┐█ │█  █   └┐█ │█─┐█│█▀▀▀   │█    █│█  █│█ │█│█ ▀▄│█▀▀▀│█      
                            │█▄█ █▄█│█▄▄▄│█│█▄▄█│█▄▄█│█│ │█│█▄▄▄    │█ │█▄▄█    │█ │█ │█│█▄▄▄   │█▄▄▄▄▀ ▀▄▄▀│█ │█│█ │█│█▄▄▄│█      
                            └─── ── └─── └ └─── └─── └─  └ └────    └─ └────    └─ └─ └ └────   └────    ── └─ └ └─ └ └─── └─ ▀

""";

        String robotArt = """                         
                                                                            ▐█▌                
                                                                            ▐░▌                
                                                                            ▐░▌                
                                                                         ▄▄▀░░░▀▄▄             
                                                                       ▄▀░░░░░░░░░▀▄           
                                                                     ▄▀░░░░░░░░░░░░░▀▄         
                                                                    ▐░░░░░░░░░░░░░░░░░▌        
                                                                   ▐░░░░░░░░░░░░░░░░░░░▌       
                                                                 ▄███████████████████████▄     
                                                                ███▀───────█████────────███    
                                                                ███───███───███───███───███    
                                                                ███───▀▀▀───███───▀▀▀───███    
                                                                ▀███▄─────▄█████▄─────▄███▀    
                                                                 ████████████████████████▀     
                                                                  ▐░░░░░░░░░░░░░░░░░░░░░▌      
                                                                  ▐░▄▀▀█▀▀█▀▀█▀▀█▀▀█▀▀▄░▌      
                                                                  ▐░█▄▄█▄▄█▄▄█▄▄█▄▄█▄▄█░▌      
                                                                  ▐░░░░░░░░░░░░░░░░░░░░░▌      
                                                              ┌────▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀────┐  
                                                              │░░░░░░░░░░░░░░░░░░░░░░░░░░░░░│  
                                                              │░░░░░░░░░░░░░░░░░░░░░░░░░░░░░│

""";

        System.out.println(DG + robotArt + RESET);
        System.out.println(RED + welcomeArt + RESET);
        System.out.println(centerText("You have 5 minutes (300 seconds) to escape the bunker alive. \nEach room is filled with problems you need to solve in order to get a key and get out out of the room.\nWrong answer will lead to time deduction of 30 seconds. Best of luck!", consoleWidthB));
        System.out.println("============================================================================================================================================================");

        int distance = 100;//inital value of the distance
    
        while (currentFloor <= 3 && remainingTime > 0) {
    
            boolean puzzleSolved = false;
    
            if (currentFloor == 1 && currentRoom == 1) {
                Room1();
                System.out.println("You need to solve a word puzzle to pass.");
                puzzleSolved = wordPuzzle(sc, answers);
            } else if (currentFloor == 1 && currentRoom == 2) {
                Room2();
                System.out.println("You need to solve a word question to pass.");
                puzzleSolved = wordquestion(sc, answers);
            } else if (currentFloor == 2 && currentRoom == 1) {
                Room3();
                System.out.println("You need to solve a math puzzle to pass.");
                puzzleSolved = mathPuzzle(sc, answers);
            } else if (currentFloor == 2 && currentRoom == 2) {
                Room4();
                System.out.println("You need to solve a riddle puzzle to pass.");
                puzzleSolved = riddlePuzzle(sc, answers);
                if (puzzleSolved) {
                    System.out.println("Congrats! you passed the sub-level floor 2 and now entering to the final floor. \nHere's a bonus question for you that will give you extra time if you answer it correctly.");
                    
                    sc.nextLine();
                    // loop until the user inputs "enter"
                    while (true) {
                        System.out.println("");
                        System.out.println("Type 'enter' to continue:");
                        String enter = sc.nextLine().trim().toLowerCase(); 
                        
                        if (enter.equals("enter")) {
                            if (bonusQuestion(sc, answers)) {
                                remainingTime += 30; // add 30 seconds to the timer iof the answer is correct
                                System.out.println("Correct! You have gained an extra 30 seconds.");
                                System.out.println("Here's the clock!");
                                String clockArt="""

                                                                ███████████████████          
                                                            ██████               ██████      
                                                           ██                         ██     
                                                          ██                           ██    
                                                         ██                             ██   
                                                        ██               │               ██  
                                                       ██                │                ██ 
                                                       ██                │                ██ 
                                                       ██              █████              ██ 
                                                       ██      ██████████████████         ██ 
                                                       ██              █████              ██ 
                                                       ██                                 ██ 
                                                       ██                                 ██ 
                                                        ██                               ██  
                                                         ██             +30             ██   
                                                          ██                           ██    
                                                           ██                         ██     
                                                            ██████               ██████      
                                                                ███████████████████          
                                                """;
                                System.out.println(YO + clockArt + RESET);
                                System.out.println("");
                            } else {
                                System.out.println("\nIncorrect answer.");
                            }
                            break; // exits wthe loop if the input is valid
                        } else {
                            System.out.println(RED+"Invalid input. Please type 'enter' to continue."+RESET);
                        }
                    }
                }
            } else if (currentFloor == 3 && currentRoom == 1) {
                FinalRoom();
                System.out.println("\nThis is the final room!");
                System.out.println("You need to answer a question to pass.");
                puzzleSolved = question(sc, answers);
                if (puzzleSolved) {
        String congratsArt = """                                        
                                                        █                                                                         
                                │█  │█                 █                                                                 │█     
                                │█  │█                                                                                   │█     
                                │█  │█   ███  │█  │█ │█  │█   ███            ███  │█████   ███   │███    ███    ███    ████     
                                │█████ │█──┐█ │█  │█ │█  │█ │█───█         │█───█ │█──── │█──┐█  └───█ │█──┐█ │█───█ │█──┐█     
                                └─┐█   │█  │█ │█  │█ │█  │█ │█████         │█████ │█████ │█  └─   ████ │█  │█ │█████ │█  │█     
                                  │█   │█  │█ │█  │█ └┐█ █  │█────         │█──── ├────█ │█   █ │█   █ │█  │█ │█──── │█  │█     
                                  │█   └┐███  └┐███   └┐█   └┐████         └┐████ │█████ └┐███  └┐████ │████  └┐████ └┐████     
                                  └─    └───   └───    └─    └────          └──── └─────  └───   └──── │█───   └───   └────     
                                                                                                       │█                       
                                                                                                       └┴                       
                                                                                                            
                                                  │█   │█               │████                │█                                    
                                                  │█   │█               │█──┐█               │█  █                                 
                                                │█████ │████    ███     │█  │█ │█  │█ │████  │█│█    ███  │████                    
                                                └─┤█   │█──┐█ │█───█    │█│██  │█  │█ │█──┐█ │██   │█───█ │█──┐█                   
                                                  │█   │█  │█ │█████    │█└─┐█ │█  │█ │█  │█ │█│█  │█████ │█  └                    
                                                  │█   │█  │█ │█────    │█  │█ │█  │█ │█  │█ │█└┐█ │█───  │█                       
                                                  │█   │█  │█ └┐████    │████  └┐███  │█  │█ │█ │█ └┐████ │█                       
                                                  └─   └─  └─  └────    └────   └───  └─  └  └─ └─  └───  └─                       
                                                                                                            
                                                                                                            
                                                                                                            
                                │█████                                    █         │█          █                    │█ │█      
                                │█──┐█                                    █         │█          █                    │█ │█      
                                │█  └─   ███  │████    ███  │███  │███  │███ │█  │█ │█  │███  │███ │█   ███  │████   │█ │█      
                                │█     │█──┐█ │█──┐█ │█   █ │█─┐█ └───█ └┐█  │█  │█ │█  └───█ └┐█  │█ │█──┐█ │█──┐█  │█ │█      
                                │█     │█  │█ │█  │█ │█   █ │█     ████  │█  │█  │█ │█   ████  │█  │█ │█  │█ │█  │█  │█ │█      
                                │█   █ │█  │█ │█  │█ │█   █ │█   │█   █  │█  │█  │█ │█ │█   █  │█  │█ │█  │█ │█  │█             
                                │█████ └┐███  │█  │█ └┐████ │█   └┐████  │█  └┐███  │█ └┐████  │█  │█ └┐███  │█  │█  │█ │█      
                                └─────  └───  └─  └─  └───█ └─    └────  └─   └───  └─  └────  └─  └─  └───  └─  └─  └─ └─
                                                     │█████    
                                                     └─────          
""";
                    System.out.println(YELLOW + congratsArt + RESET);
                    System.exit(0);
                }
            }
            //for the distance and time 
            if (puzzleSolved) {
                roomsCleared[currentFloor - 1] = true;
                System.out.println("You solved the puzzle and you got a key, moving to the next room.");
                System.out.println("Distance from the exit: " + distance + " meters");
                currentRoom++; 
                distance -= 20;

                if (currentRoom > 2) { 
                    currentRoom = 1;
                    currentFloor++;
                }
            } else {
                System.out.println("\nYou failed the puzzle. Time deducted.");
                remainingTime -= 30; //time deduction for worng answers
            }
            displayTime();
            remainingTime--; 

            try {
                Thread.sleep(2000); 
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println("Thread interrupted.");
            }
        }
        if (remainingTime <= 0) {
            String ytiuArt = """

                                            ┌┐  ┌┐                  ┌┐ ┌┐              ┌┐                    
                                            ││  ││                  ││ └┘              └┘                    
                                            └─┌┐└┘┌──┌┐┌┐ ┌┐┌─┌┐   ────┌┐┌─┌──┐┌┌──┐   ┌┐┌┐──┌┐   ┌┐ ┌┐┌──┌┐ 
                                              ││  ││ ││││ ││││└┘    ││ │││││││││└──┘   ││└───┌┐   ││ ││││ ││ 
                                              └┘  └───┘└──└┘└┘      └┘ └┘└┘└┘└┘└───    └┘ ────┘   └──└┘│───┘ 
                                                                                                       └┘    
""";
            String gameoverArt = """
                                                                                                       
                            ┌─███████                                                                               │██ │██ 
                            │██────┐██                                                                              │██ │██ 
                            │██    └──   │███████ ┌─███████  ┌─███████    ┌─███████  │██    │██ ┌─███████  │█████   │██ │██ 
                            │██          └─────██ │██ │█ │██ │██─────██   │██────┐██ │██    │██ │██─────██ │██─┐██  │██ │██ 
                            │██ │█████ ┌──███████ │██ │█ │██ │█████████   │██    │██ │██    │██ │█████████ │██ └──  │██ │██ 
                            │██ └──┐██ │██────┐██ │██ └─ │██ │██───────   │██    │██ │██   ┌┘██ │██──────  │██      └── └── 
                            │██    │██ │██    │██ │██    │██ │██     ██   │██    │██ └┐██  │██  │██     ██ │██              
                            └┐███████  └┐████████ │██    │██ └┐███████    └┐███████   └─┐███    └┐███████  │██      │██ │██ 
                            └───────   └──────── └──    └──  └───────     └───────     └───     └───────  └──      └── └── 
                                                                                                        
                                                                                                        
                            ████████████████████████████████████████████████████████████████████████████████████████████████
                                                                                                 
""";
        System.out.println(WHITE + ytiuArt + RESET);
        System.out.println(RED + gameoverArt + RESET);
        }
    }
    private static int answerIndex = 0; 

private static boolean wordPuzzle(Scanner scanner, String[] answers) {
    System.out.println("You are given a word puzzle. Unscramble the word 'EBKYAROD'");
    String answer = scanner.next();
    if (answer.equalsIgnoreCase("KEYBOARD")) {
        answers[answerIndex++] = "KEYBOARD"; 
        return true;
    }
    return false;
}
private static boolean wordquestion(Scanner scanner, String[] answers) {
    System.out.println("You are given a question. What is considered as the Red Planet? ");
    String answer = scanner.next();
    if (answer.equalsIgnoreCase("Mars")) {
        answers[answerIndex++] = "Mars"; 
        return true;
    }
    return false;
}
private static boolean mathPuzzle(Scanner scanner, String[] answers) {
    System.out.println("You are given a math problem. What is 7/14*6?");
    
    while (true) {
        try {
            int answer = scanner.nextInt();
            if (answer == 12) {
                answers[answerIndex++] = "12";
                return true;
            } else {
                System.out.println("Incorrect answer. Please try again.");
            }
        } catch (InputMismatchException e) {
            System.out.println(RED + "Invalid input. Please enter a number." + RESET);
            scanner.next(); 
        }
    }

}
private static boolean riddlePuzzle(Scanner scanner, String[] answers) {
    System.out.println("You are given a riddle. I speak without a mouth and hear without ears. I have no body, but I come alive with the wind. What am I?");
    String answer = scanner.next();
    if (answer.equalsIgnoreCase("Echo")) {
        answers[answerIndex++] = "Echo";
        return true;
    }
    return false;
}
private static boolean bonusQuestion(Scanner scanner, String[] answers) {
    System.out.println("What year does the World War II end?");
    int answer = scanner.nextInt();
    if (answer == 1945) {
        answers[answerIndex++] = "1945";
        return true;
    }
    return false;
}
private static boolean question(Scanner scanner, String[] answers) {
    System.out.println("Who is the King of France?");
    String answer = scanner.next();
    if (answer.equalsIgnoreCase("None") || answer.equalsIgnoreCase("No one")) {
        answers[answerIndex++] = "None or No one"; 
        return true;
    }
    return false;
}
    private static void displayTime() {
        System.out.println("Remaining time: " + remainingTime + " seconds");
    }

    private static void Room1() {
        String room1Art = """  

                    ┌───────────────────────────────────────────────────────────────────────────────────────────────────────────────┐                 
                    │  ┌─────────────────────────────────────────────────────────────────────────────────────────────────────────┐  │                
                    │  │    SUB LEVEL FLOOR 3                                                                 ROOM 1             │  │                
                    │  └─────────────────────────────────────────────────────────────────────────────────────────────────────────┘  │                
                    │                     ████████████████████████████████████████████████████████████████████                      │                
                    │                     █                                  █                               █                      │                
                    │                     █ ──┐                              █                               ████████               │                
                    │                     █   │                             ┌█┐                             ┌█┐     █               │                
                    │                     █   └───┐                         │ │                             │ │     █               │                
                    │                     █       │        EXIT             │ │                             │ │     █               │                
                    │                     █       └───┐                     │ │                             │ │     █               │                
                    │                     █           │                     └█┘                             └█┘     █               │                
                    │                     █           └───┐                  █                               ███────█               │                
                    │                     █               │                  █                               █ █────█               │                
                    │                     ████████████████████████████████████████████████████████████████████ █────█               │                
                    │                     █                                  █                               █ █────█               │                
                    │                     █                                  █                               █ █────█               │                
                    │             █████████                                  █                               ███────█               │                
                    │             █      ┌█┐                                ┌█┐                             ┌█┐     █               │                
                    │             █      │ │                                │ │                             │ │     █               │                
                    │             █      │ │                                │ │                             │ │     █               │                
                    │             █      │ │                                │ │                             │ │     █               │                
                    │             █      └█┘                                └█┘                             └█┘     █               │                
                    │             █       █                                  █                               ████████               │                
                    │             ██────███                                  █                               █                      │                
                    │             ██────█ █                                  █                               █                      │                
                    │             ██────█ ████████████████████████████████████████████████████████████████████                      │                
                    │             ██────█ █                                  █                               █                      │                
                    │             ██────█ █                                  █                               █                      │                
                    │             ██────███                                  █                               █                      │                
                    │             █      ┌█┐                                ┌█┐                              █                      │                
                    │             █      │ │                                │ │           START     O        █                      │                
                    │             █      │ │                                │ │                    ███       █                      │                
                    │             █      │ │                                │ │                     █        █                      │                
                    │             █      └█┘                                └█┘                              █                      │                
                    │             █████████                                  █                               █                      │                
                    │                     █                                  █                               █                      │                
                    │                     ████████████████████████████████████████████████████████████████████                      │                
                    └───────────────────────────────────────────────────────────────────────────────────────────────────────────────┘                                                 
""";
                System.out.println(room1Art);
    }
    private static void Room2() {
        String room2Art = """

                    ┌───────────────────────────────────────────────────────────────────────────────────────────────────────────────┐ 
                    │  ┌─────────────────────────────────────────────────────────────────────────────────────────────────────────┐  │ 
                    │  │    SUB LEVEL FLOOR 3                                                                 ROOM 2             │  │ 
                    │  └─────────────────────────────────────────────────────────────────────────────────────────────────────────┘  │ 
                    │                     ████████████████████████████████████████████████████████████████████                      │ 
                    │                     █                                  █                               █                      │ 
                    │                     █ ──┐                              █                               ████████               │ 
                    │                     █   │                             ┌█┐                             ┌█┐     █               │ 
                    │                     █   └───┐                         │ │                             │ │     █               │ 
                    │                     █       │        EXIT             │ │                             │ │     █               │ 
                    │                     █       └───┐                     │ │                             │ │     █               │ 
                    │                     █           │                     └█┘                             └█┘     █               │ 
                    │                     █           └───┐                  █                               ███────█               │ 
                    │                     █               │                  █                               █ █────█               │ 
                    │                     ████████████████████████████████████████████████████████████████████ █────█               │ 
                    │                     █                                  █                               █ █────█               │ 
                    │                     █                                  █                               █ █────█               │ 
                    │             █████████                                  █                               ███────█               │ 
                    │             █      ┌█┐                                ┌█┐                             ┌█┐     █               │ 
                    │             █      │ │                                │ │                             │ │     █               │ 
                    │             █      │ │                                │ │                             │ │     █               │ 
                    │             █      │ │                                │ │                             │ │     █               │ 
                    │             █      └█┘                                └█┘                             └█┘     █               │ 
                    │             █       █                                  █                               ████████               │ 
                    │             ██────███                                  █                               █                      │ 
                    │             ██────█ █                                  █                               █                      │ 
                    │             ██────█ ████████████████████████████████████████████████████████████████████                      │ 
                    │             ██────█ █                                  █                               █                      │ 
                    │             ██────█ █                                  █                               █                      │ 
                    │             ██────███                                  █                               █                      │ 
                    │             █      ┌█┐                                ┌█┐                              █                      │ 
                    │             █      │ │                O               │ │           START              █                      │ 
                    │             █      │ │               ███              │ │                              █                      │ 
                    │             █      │ │                █               │ │           Passed             █                      │ 
                    │             █      └█┘                                └█┘                              █                      │ 
                    │             █████████                                  █                               █                      │ 
                    │                     █                                  █                               █                      │ 
                    │                     ████████████████████████████████████████████████████████████████████                      │ 
                    └───────────────────────────────────────────────────────────────────────────────────────────────────────────────┘ 
""";
                                    System.out.println(room2Art);
                        }
                        private static void Room3() {
                            String room3Art = """

                    ┌───────────────────────────────────────────────────────────────────────────────────────────────────────────────┐ 
                    │  ┌─────────────────────────────────────────────────────────────────────────────────────────────────────────┐  │ 
                    │  │    SUB LEVEL FLOOR 2                                                                 ROOM 3             │  │ 
                    │  └─────────────────────────────────────────────────────────────────────────────────────────────────────────┘  │ 
                    │                     ████████████████████████████████████████████████████████████████████                      │ 
                    │                     █                                  █                               █                      │ 
                    │                     █ ──┐                              █                               ████████               │ 
                    │                     █   │                             ┌█┐                             ┌█┐     █               │ 
                    │                     █   └───┐                         │ │                             │ │     █               │ 
                    │                     █       │        EXIT             │ │                             │ │     █               │ 
                    │                     █       └───┐                     │ │                             │ │     █               │ 
                    │                     █           │                     └█┘                             └█┘     █               │ 
                    │                     █           └───┐                  █                               ███────█               │ 
                    │                     █               │                  █                               █ █────█               │ 
                    │                     ████████████████████████████████████████████████████████████████████ █────█               │ 
                    │                     █                                  █                               █ █────█               │ 
                    │                     █                                  █                               █ █────█               │ 
                    │             █████████                                  █                               ███────█               │ 
                    │             █      ┌█┐                                ┌█┐                             ┌█┐     █               │ 
                    │             █      │ │               O                │ │                             │ │     █               │ 
                    │             █      │ │              ███               │ │                             │ │     █               │ 
                    │             █      │ │               █                │ │                             │ │     █               │ 
                    │             █      └█┘                                └█┘                             └█┘     █               │ 
                    │             █       █                                  █                               ████████               │ 
                    │             ██────███                                  █                               █                      │ 
                    │             ██────█ █                                  █                               █                      │ 
                    │             ██────█ ████████████████████████████████████████████████████████████████████                      │ 
                    │             ██────█ █                                  █                               █                      │ 
                    │             ██────█ █                                  █                               █                      │ 
                    │             ██────███                                  █                               █                      │ 
                    │             █      ┌█┐                                ┌█┐                              █                      │ 
                    │             █      │ │                                │ │           START              █                      │ 
                    │             █      │ │            Passed              │ │           Passed             █                      │ 
                    │             █      │ │                                │ │                              █                      │ 
                    │             █      └█┘                                └█┘                              █                      │ 
                    │             █████████                                  █                               █                      │ 
                    │                     █                                  █                               █                      │ 
                    │                     ████████████████████████████████████████████████████████████████████                      │ 
                    └───────────────────────────────────────────────────────────────────────────────────────────────────────────────┘                     
""";
 System.out.println(room3Art);
    }
    private static void Room4() {
        String room4Art = """

                    ┌───────────────────────────────────────────────────────────────────────────────────────────────────────────────┐   
                    │  ┌─────────────────────────────────────────────────────────────────────────────────────────────────────────┐  │   
                    │  │    SUB LEVEL FLOOR 2                                                                 ROOM 4             │  │   
                    │  └─────────────────────────────────────────────────────────────────────────────────────────────────────────┘  │   
                    │                     ████████████████████████████████████████████████████████████████████                      │   
                    │                     █                                  █                               █                      │   
                    │                     █ ──┐                              █                               ████████               │   
                    │                     █   │                             ┌█┐                             ┌█┐     █               │   
                    │                     █   └───┐                         │ │                             │ │     █               │   
                    │                     █       │        EXIT             │ │                             │ │     █               │   
                    │                     █       └───┐                     │ │                             │ │     █               │   
                    │                     █           │                     └█┘                             └█┘     █               │   
                    │                     █           └───┐                  █                               ███────█               │   
                    │                     █               │                  █                               █ █────█               │   
                    │                     ████████████████████████████████████████████████████████████████████ █────█               │   
                    │                     █                                  █                               █ █────█               │   
                    │                     █                                  █                               █ █────█               │   
                    │             █████████                                  █                               ███────█               │   
                    │             █      ┌█┐                                ┌█┐                             ┌█┐     █               │   
                    │             █      │ │                                │ │              O              │ │     █               │   
                    │             █      │ │            Passed              │ │             ███             │ │     █               │   
                    │             █      │ │                                │ │              █              │ │     █               │   
                    │             █      └█┘                                └█┘                             └█┘     █               │   
                    │             █       █                                  █                               ████████               │   
                    │             ██────███                                  █                               █                      │   
                    │             ██────█ █                                  █                               █                      │   
                    │             ██────█ ████████████████████████████████████████████████████████████████████                      │   
                    │             ██────█ █                                  █                               █                      │   
                    │             ██────█ █                                  █                               █                      │   
                    │             ██────███                                  █                               █                      │   
                    │             █      ┌█┐                                ┌█┐                              █                      │   
                    │             █      │ │                                │ │           START              █                      │   
                    │             █      │ │            Passed              │ │           Passed             █                      │   
                    │             █      │ │                                │ │                              █                      │   
                    │             █      └█┘                                └█┘                              █                      │   
                    │             █████████                                  █                               █                      │   
                    │                     █                                  █                               █                      │   
                    │                     ████████████████████████████████████████████████████████████████████                      │   
                    └───────────────────────────────────────────────────────────────────────────────────────────────────────────────┘                        
""";
   System.out.println(room4Art);
    }
    private static void FinalRoom(){
        String room5Art = """

                    ┌───────────────────────────────────────────────────────────────────────────────────────────────────────────────┐  
                    │  ┌─────────────────────────────────────────────────────────────────────────────────────────────────────────┐  │  
                    │  │    SUB LEVEL FLOOR 1                                                                 ROOM 5             │  │  
                    │  └─────────────────────────────────────────────────────────────────────────────────────────────────────────┘  │  
                    │                     ████████████████████████████████████████████████████████████████████                      │  
                    │                     █                                  █                               █                      │  
                    │                     █ ──┐                              █                               ████████               │  
                    │                     █   │                             ┌█┐                             ┌█┐     █               │  
                    │                     █   └───┐                         │ │              O              │ │     █               │  
                    │                     █       │        EXIT             │ │             ███             │ │     █               │  
                    │                     █       └───┐                     │ │              █              │ │     █               │  
                    │                     █           │                     └█┘                             └█┘     █               │  
                    │                     █           └───┐                  █                               ███────█               │  
                    │                     █               │                  █                               █ █────█               │  
                    │                     ████████████████████████████████████████████████████████████████████ █────█               │  
                    │                     █                                  █                               █ █────█               │  
                    │                     █                                  █                               █ █────█               │  
                    │             █████████                                  █                               ███────█               │  
                    │             █      ┌█┐                                ┌█┐                             ┌█┐     █               │  
                    │             █      │ │                                │ │                             │ │     █               │  
                    │             █      │ │            Passed              │ │           Passed            │ │     █               │  
                    │             █      │ │                                │ │                             │ │     █               │  
                    │             █      └█┘                                └█┘                             └█┘     █               │  
                    │             █       █                                  █                               ████████               │  
                    │             ██────███                                  █                               █                      │  
                    │             ██────█ █                                  █                               █                      │  
                    │             ██────█ ████████████████████████████████████████████████████████████████████                      │  
                    │             ██────█ █                                  █                               █                      │  
                    │             ██────█ █                                  █                               █                      │  
                    │             ██────███                                  █                               █                      │  
                    │             █      ┌█┐                                ┌█┐                              █                      │  
                    │             █      │ │                                │ │           START              █                      │  
                    │             █      │ │            Passed              │ │           Passed             █                      │  
                    │             █      │ │                                │ │                              █                      │  
                    │             █      └█┘                                └█┘                              █                      │  
                    │             █████████                                  █                               █                      │  
                    │                     █                                  █                               █                      │  
                    │                     ████████████████████████████████████████████████████████████████████                      │  
                    └───────────────────────────────────────────────────────────────────────────────────────────────────────────────┘  
""";
                System.out.println(room5Art);
    }
}