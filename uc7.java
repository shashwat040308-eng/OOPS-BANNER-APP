public class OOPSBannerApp {

    // Class to store character and its pattern
    static class CharacterPattern {
        private char character;
        private String[] pattern;

        // Constructor
        public CharacterPattern(char character, String[] pattern) {
            this.character = character;
            this.pattern = pattern;
        }

        // Getter
        public char getCharacter() {
            return character;
        }

        public String[] getPattern() {
            return pattern;
        }
    }

    // Static Inner Class to store mappings
    static class CharacterPatternMap {

        public static CharacterPattern getPattern(char c) {

            switch (c) {
                case 'O':
                    return new CharacterPattern('O', new String[]{
                            " *** ",
                            "*   *",
                            "*   *",
                            "*   *",
                            " *** "
                    });

                case 'P':
                    return new CharacterPattern('P', new String[]{
                            "**** ",
                            "*   *",
                            "**** ",
                            "*    ",
                            "*    "
                    });

                case 'S':
                    return new CharacterPattern('S', new String[]{
                            " ****",
                            "*    ",
                            " *** ",
                            "    *",
                            "**** "
                    });

                default:
                    return null;
            }
        }
    }

    public static void main(String[] args) {

        String word = "OOPS";

        StringBuilder[] bannerLines = new StringBuilder[5];

        for (int i = 0; i < 5; i++) {
            bannerLines[i] = new StringBuilder();
        }

        for (char c : word.toCharArray()) {

            CharacterPattern cp = CharacterPatternMap.getPattern(c);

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