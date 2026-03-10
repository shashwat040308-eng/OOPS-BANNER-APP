import java.util.HashMap;
import java.util.Map;

public class OOPSBannerApp {

    // Character pattern class
    static class CharacterPattern {
        private char character;
        private String[] pattern;

        public CharacterPattern(char character, String[] pattern) {
            this.character = character;
            this.pattern = pattern;
        }

        public String[] getPattern() {
            return pattern;
        }
    }

    // HashMap to store character patterns
    static class CharacterPatternStore {

        private static Map<Character, CharacterPattern> patternMap = new HashMap<>();

        // Static block to initialize patterns
        static {

            patternMap.put('O', new CharacterPattern('O', new String[]{
                    " *** ",
                    "*   *",
                    "*   *",
                    "*   *",
                    " *** "
            }));

            patternMap.put('P', new CharacterPattern('P', new String[]{
                    "**** ",
                    "*   *",
                    "**** ",
                    "*    ",
                    "*    "
            }));

            patternMap.put('S', new CharacterPattern('S', new String[]{
                    " ****",
                    "*    ",
                    " *** ",
                    "    *",
                    "**** "
            }));
        }

        public static CharacterPattern getPattern(char c) {
            return patternMap.get(c);
        }
    }

    public static void main(String[] args) {

        String word = "OOPS";

        StringBuilder[] bannerLines = new StringBuilder[5];

        for (int i = 0; i < 5; i++) {
            bannerLines[i] = new StringBuilder();
        }

        for (char c : word.toCharArray()) {

            CharacterPattern cp = CharacterPatternStore.getPattern(c);

            if (cp != null) {

                String[] pattern = cp.getPattern();

                for (int i = 0; i < pattern.length; i++) {
                    bannerLines[i].append(pattern[i]).append("  ");
                }
            }
        }

        for (StringBuilder line : bannerLines) {
            System.out.println(line);
        }
    }
}