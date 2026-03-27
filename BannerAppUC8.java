import java.util.HashMap;
import java.util.Map;

public class BannerAppUC8 {

    static class BannerCharacter {
        private final char character;
        private final String[] pattern;

        public BannerCharacter(char character, String[] pattern) {
            this.character = character;
            this.pattern = pattern;
        }


        public String[] getPattern() {
            return pattern;
        }
    }

    public static void main(String[] args) {

        // Step 1: Store BannerCharacter objects in HashMap
        Map<Character, BannerCharacter> map = new HashMap<>();

        map.put('O', new BannerCharacter('O', new String[]{
                " *** ",
                "*   *",
                "*   *",
                "*   *",
                "*   *",
                "*   *",
                " *** "
        }));

        map.put('P', new BannerCharacter('P', new String[]{
                "**** ",
                "*   *",
                "*   *",
                "**** ",
                "*    ",
                "*    ",
                "*    "
        }));

        map.put('S', new BannerCharacter('S', new String[]{
                " ****",
                "*    ",
                "*    ",
                " *** ",
                "    *",
                "    *",
                "**** "
        }));

        // Step 2: Word to print
        String word = "OOPS";

        // Step 3: Render banner
        printBanner(word, map);

        // Step 4: Program exits
    }

    public static void printBanner(String word, Map<Character, BannerCharacter> map) {

        for (int i = 0; i < 7; i++) {
            StringBuilder line = new StringBuilder();

            for (char ch : word.toCharArray()) {
                BannerCharacter bc = map.get(ch);

                if (bc != null) {
                    line.append(bc.getPattern()[i]).append("  ");
                }
            }

            System.out.println(line);
        }
    }
}