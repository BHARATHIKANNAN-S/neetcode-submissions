
class Solution {
    public boolean isPalindrome(String s) {
        s =s.toLowerCase().replaceAll("[^a-zA-Z0-9]","").trim();

        int r = 0;
        String arr[] = s.split("");
        int lef = s.length() - 1;


        while (r < lef) {
            if (!arr[r].equals(arr[lef])) {
                return false;
            }
            r++;
            lef--;
        }
        return true;
    }
}
