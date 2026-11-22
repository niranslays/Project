import java.util.Random;
import java.util.Scanner;

    public class Expedition {

        char[][] map;
        int row;
        int column;
        int collectedRelics;
        int energy;
        int maxEnergy;
        int moves;
        int score;
        String gamer;
        String status;

        public Expedition() {
            row = -1;
            column = -1;
            energy = 0;
            collectedRelics = 0;
            moves = 0;
            score = 0;
            maxEnergy = 0;
            status = "NOT_STARTED";

        }

        public boolean startNewGame(int rows, int cols) {
            return false;
        }

        public char[][] getMap() {
            return new char[0][0];
        }

        public String getGamer() {
            return gamer;
        }

        public void setGamer(String name) {
            gamer = name;
        }

        public int getRow() {
            return row;
        }

        public int getColumn() {
            return column;
        }

        public int getEnergy() {
            return energy;
        }

        public int getMaxEnergy() {
            return maxEnergy;
        }

        public int getCollectedRelics() {
            return collectedRelics;
        }

        public int getRequiredRelics() {
            return 0;
        }

        public int getMoves() {
            return moves;
        }

        public String getStatus() {
            return status;
        }

        public int getScore() {
            return score;
        }

        public String move(String direction) {
            return "NOT_ACTIVE";
        }

        public String execute(String command) {
            return "INVALID_COMMAND";
        }

        public String renderMap() {
            return "";
        }

        public boolean isValidPlayerName(String name) {
            if (name == null) {
                return false;
            }
            int len = name.length();
            if (len < 1 || len > 20) {
                return false;
            }
            for (int i = 0; i < len; i++) {
                char ch = name.charAt(i);
                boolean isUpper = ch >= 'A' && ch <= 'Z';
                boolean isLower = ch >= 'a' && ch <= 'z';
                boolean isDigit = ch >= '0' && ch <= '9';
                boolean isAllowedSymbol = ch == '_' || ch == '-';

                if (!isUpper && !isLower && !isDigit && !isAllowedSymbol) {
                    return false;
                }
            }
            return true;
        }
    }
