import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

            Scanner scanner = new Scanner(System.in);
            String path = "data/results.txt";
            String menu;

            do {
                System.out.println();
                System.out.println("Menu");
                System.out.println("(N)ew Game");
                System.out.println("(H)ighest Winning Score");
                System.out.println("(E)xit");

                menu = scanner.nextLine().trim().toUpperCase();

                if (menu.equals("N")) {
                    System.out.println("Game Starting...");
                        Expedition expedition = new Expedition();

                        while (true) {
                            try {
                                System.out.print("Enter rows (5-12): ");
                                int rows = Integer.parseInt(scanner.nextLine().trim());
                                System.out.print("Enter columns (5-12): ");
                                int cols = Integer.parseInt(scanner.nextLine().trim());

                                if (expedition.startNewGame(rows, cols)) {
                                    break;
                                }
                                System.out.println("Size must be between 5 and 12.");
                            } catch (NumberFormatException e) {
                                System.out.println("Please enter valid integers.");
                            }
                        }

                        while (expedition.getStatus().equals("ACTIVE")) {
                            System.out.println();
                            System.out.println(expedition.renderMap());
                            System.out.println("Energy: " + expedition.getEnergy() + "/" + expedition.getMaxEnergy()
                                    + " | Relics: " + expedition.getCollectedRelics() + "/" + expedition.getRequiredRelics()
                                    + " | Moves: " + expedition.getMoves());

                            System.out.print("Move (U, D, L, R): ");
                            String command = scanner.nextLine().trim().toUpperCase();
                            String result = expedition.move(command);

                            switch (result) {
                                case "MOVED":
                                    System.out.println("Moved.");
                                    break;
                                case "BLOCKED":
                                    System.out.println("Blocked! You cannot move outside the map.");
                                    break;
                                case "INVALID_COMMAND":
                                    System.out.println("Invalid command. Use U, D, L, or R.");
                                    break;
                                case "NOT_ACTIVE":
                                    System.out.println("The game is not active.");
                                    break;
                                case "VICTORY":
                                    System.out.println("You reached the exit with all relics!");
                                    break;
                                case "ABANDONED":
                                    System.out.println("You left the expedition without all relics.");
                                    break;
                                case "DEFEAT":
                                    System.out.println("You ran out of energy!");
                                    break;
                                default:
                                    System.out.println(result);
                                    break;
                            }
                        }

                        System.out.println();
                        System.out.println(expedition.renderMap());
                        System.out.println("Outcome: " + expedition.getStatus());
                        System.out.println("Final Score: " + expedition.getScore());

                } else if (menu.equals("H")) {
                    System.out.println("Highest winning score: "
                            + ResultStore.highestWinningScore(ResultStore.loadRecords(path)));
                } else if (!menu.equals("E")) {
                    System.out.println("Invalid choice. Please enter N, H or E.");
                }

            } while (!menu.equals("E"));

            System.out.println("Thank You :)");
            scanner.close();
    }
}

