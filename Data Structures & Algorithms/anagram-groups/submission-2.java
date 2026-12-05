class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();

        for (String s : strs) {
            // 1. Word-a char array-va mathi sort pannunga
            char[] ch = s.toCharArray();
            Arrays.sort(ch);
            String sortedWord = new String(ch); // Key (e.g., "eat" -> "aet")

            // 2. Antha key map-la illai na puthu list create pannunga
            if (!map.containsKey(sortedWord)) {
                map.put(sortedWord, new ArrayList<>());
            }

            // 3. Original word-a antha group-la add pannunga
            map.get(sortedWord).add(s);
        }

        // 4. Map-la irukura ella lists-ayum return pannunga
        return new ArrayList<>(map.values());
    }
}
