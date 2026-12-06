public class ResultStore {

        public static boolean appendResult(String path, String name, int score, String outcome) {
            return false;
        }

        public static String[][] loadRecords(String path) {
            return new String[0][3];
        }

        public static int highestWinningScore(String[][] records) {
            return -1;
        }

        public static boolean isValidPlayerName(String name) {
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
