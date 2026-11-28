class Solution {
    public boolean isPalindrome(String s) {
        s = s.replaceAll("[^a-zA-Z0-9]", "");
        s = s.toLowerCase();
        StringBuilder str = new StringBuilder(s);
        str = str.reverse();
        System.out.println(str);
        return s.equals(str.toString());
    }
}
