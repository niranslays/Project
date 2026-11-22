import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

    Scanner scanner = new Scanner(System.in);
    String path = "data/results.txt";
    String menu;

    do {

        System.out.println("Menü");
        System.out.println("(N)ew Game");
        System.out.println("(H)ighestWinningScore");
        System.out.println("(E)xit");

        menu = scanner.nextLine().toUpperCase();

        if (menu.equals("N")) {
            System.out.println("Game Starting...");
            Expedition expedition = new Expedition();

            while (true) {
                System.out.print("Oyuncu adi girin: ");
                String input = scanner.nextLine();
                if (expedition.isValidPlayerName(input)) {
                    expedition.setGamer(input);
                    break;
                }
                System.out.println("Gecersiz ad. Lutfen 1-20 karakter uzunlugunda ve yalnizca A-Z, a-z, 0-9, _ veya - kullanin.");
            }

        }

        if (menu.equals("H")) {
            System.out.println("HighestWinningScore: "+ResultStore.highestWinningScore(ResultStore.loadRecords(path)));
        }

    } while(menu.equals("E"));

    System.out.println("Thank You :)");
    scanner.close();
}
}

