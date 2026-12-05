class Solution {
    public boolean validWordAbbreviation(String word, String abbr) {
        int i = 0; // Pointer for word
        int j = 0; // Pointer for abbr

        while (i < word.length() && j < abbr.length()) {
            char c = abbr.charAt(j);

            // Case 1: Current character in abbr is a digit
            if (Character.isDigit(c)) {
                // Leading zeros are invalid (e.g., "01" or "0")
                if (c == '0') {
                    return false;
                }

                // Parse the full multi-digit number
                int num = 0;
                while (j < abbr.length() && Character.isDigit(abbr.charAt(j))) {
                    num = num * 10 + (abbr.charAt(j) - '0');
                    j++;
                }

                // Skip 'num' characters in word
                i += num;
            } 
            // Case 2: Current character in abbr is a letter
            else {
                if (word.charAt(i) != c) {
                    return false;
                }
                i++;
                j++;
            }
        }

        // Both pointers must reach the exact end of their strings
        return i == word.length() && j == abbr.length();
    }
}