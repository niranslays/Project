import java.util.Random;
   public class Expedition {

    private char[][] map;
    private int row;
    private int column;
    private int collectedRelics;
    private int requiredRelics;
    private int energy;
    private int maxEnergy;
    private int moves;
    private String status;

    public Expedition() {
        map = new char[0][0];
        row = -1;
        column = -1;
        energy = 0;
        maxEnergy = 0;
        collectedRelics = 0;
        requiredRelics = 0;
        moves = 0;
        status = "NOT_STARTED";
    }
    public boolean startNewGame(int rows, int columns) {
        if (rows < 5 || rows > 12 || columns < 5 || columns > 12) {
            return false;
        }
        map = new char[rows][columns];
        for (int r = 0 ; r<rows; r++){
            for (int c = 0 ; c<columns;c ++){
                map[r][c] = '.';
            }
        }
        map[0][0] = 'S';

        Random rnd = new Random(System.currentTimeMillis());
        placeRandom(rnd, 'X');
        for (int i = 0; i < 3; i++) {
            placeRandom(rnd, 'R');
        }
        for (int i = 0; i < 3; i++) {
            placeRandom(rnd, 'H');
        }
        placeRandom(rnd, 'C');

        this.row = 0;
        this.column = 0;
        this.maxEnergy = 4 * rows * columns;
        this.energy = this.maxEnergy;
        this.collectedRelics = 0;
        this.requiredRelics = 3;
        this.moves = 0;
        this.status = "ACTIVE";
        return true;
    }
       private void placeRandom(Random rnd, char symbol) {
        if (map.length == 0 || map[0].length == 0){
            return;
        }
           int r;
           int c;
           do {
               r = rnd.nextInt(map.length);
               c = rnd.nextInt(map[0].length);
           } while (map[r][c] != '.');
           map[r][c] = symbol;
       }

    public char[][] getMap() {
        char[][] copy = new char[map.length][];
        for (int i = 0; i < map.length; i++) {
            copy[i] = map[i].clone();
        }
        return copy;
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
        return requiredRelics;
    }

    public int getMoves() {
        return moves;
    }

    public String getStatus() {
        return status;
    }

    public int getScore() {
        return 100 * collectedRelics + 5 * energy;
    }

    public String move(String direction) {
            if (!"ACTIVE".equals(status)) {
                return "NOT_ACTIVE";
            }

            int newRow = row;
            int newCol = column;
            if ("U".equals(direction)) {
                newRow--;
            } else if ("D".equals(direction)) {
                newRow++;
            } else if ("L".equals(direction)) {
                newCol--;
            } else if ("R".equals(direction)) {
                newCol++;
            } else {
                return "INVALID_COMMAND";
            }

            if (newRow < 0 || newRow >= map.length || newCol < 0 || newCol >= map[0].length) {
                return "BLOCKED";
            }

            row = newRow;
            column = newCol;
            moves++;
            energy--;

            if (energy == 0) {
                status = "DEFEAT";
                return "DEFEAT";
            }

            char tile = map[row][column];
            if (tile == 'R') {
                collectedRelics++;
                map[row][column] = '.';
            } else if (tile == 'H') {
                energy = Math.max(0, energy - 2);
            } else if (tile == 'C') {
                energy = Math.min(maxEnergy, energy + 5);
                map[row][column] = '.';
            }

            if (energy == 0) {
                status = "DEFEAT";
                return "DEFEAT";
            }

            if (tile == 'X') {
                if (collectedRelics == requiredRelics) {
                    status = "VICTORY";
                    return "VICTORY";
                } else {
                    status = "ABANDONED";
                    return "ABANDONED";
                }
            }

            return "MOVED";
        }

    public String execute(String command) {
        return "INVALID_COMMAND";
    }

    public String renderMap() {
        if ("NOT_STARTED".equals(status)) {
            return "";
        }

        StringBuilder sb = new StringBuilder();

        for (int r = 0; r < map.length; r++) {
            if (r > 0) {
                sb.append('\n');
            }
            for (int c = 0; c < map[r].length; c++) {
                if (c > 0) {
                    sb.append(' ');
                }
                if (r == row && c == column) {
                    sb.append('@');
                } else {
                    sb.append(map[r][c]);
                }
            }
        }

        return sb.toString();
    }
}
