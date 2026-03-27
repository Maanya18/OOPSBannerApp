public class UC7 {

    static class CharacterPatternMap {

        private char character;
        private String[] pattern;
        public CharacterPatternMap(char character, String[] pattern) {
            this.character = character;
            this.pattern = pattern;
        }
        public char getCharacter() {
            return character;
        }
        public String[] getPattern() {
            return pattern;
        }
    }

    public static String[] getCharacterPattern(char ch, CharacterPatternMap[] maps) {

        for (CharacterPatternMap map : maps) {
            if (map.getCharacter() == ch) {
                return map.getPattern();
            }
        }
        return new String[7];
    }

    public static void main(String[] args) {

        String[] oPattern = {
                "  *****  ",
                " *     * ",
                "*       *",
                "*       *",
                "*       *",
                " *     * ",
                "  *****  "
        };

        String[] pPattern = {
                " ******  ",
                " *     * ",
                " *     * ",
                " ******  ",
                " *       ",
                " *       ",
                " *       "
        };

        String[] sPattern = {
                "  *****  ",
                " *     * ",
                " *       ",
                "  *****  ",
                "       * ",
                " *     * ",
                "  *****  "
        };

        CharacterPatternMap[] patternMaps = {
                new CharacterPatternMap('O', oPattern),
                new CharacterPatternMap('P', pPattern),
                new CharacterPatternMap('S', sPattern)
        };

        String word = "OOPS";

        String[][] patterns = new String[word.length()][];

        for (int i = 0; i < word.length(); i++) {
            patterns[i] = getCharacterPattern(word.charAt(i), patternMaps);
        }
        for (int row = 0; row < 7; row++) {

            StringBuilder line = new StringBuilder();

            for (int col = 0; col < patterns.length; col++) {
                line.append(patterns[col][row]).append(" ");
            }

            System.out.println(line.toString());
        }
    }
}