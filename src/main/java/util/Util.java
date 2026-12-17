package util;

public class Util {

    /**
     * Converts each word of a string into title case.
     *
     * @param str the input string
     * @return the string with each word in title case
     */
    public static String toTitleCase(String str) {

        if (str == null || str.isEmpty()) {
            return str;
        }

        String[] words = str.toLowerCase().split(" ");
        String result = "";

        for (String word : words) {

            if (!word.isEmpty()) {

                result += word.substring(0, 1).toUpperCase()
                        + word.substring(1);
            }

            result += " ";
        }

        return result.trim();
    }
}

