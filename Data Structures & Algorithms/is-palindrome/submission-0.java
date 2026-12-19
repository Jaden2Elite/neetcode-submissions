class Solution {
    public boolean isPalindrome(String s) {

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            char letter = s.charAt(i);
            if (Character.isLetterOrDigit(letter)) {
            sb.append(letter);
            }
        }
        String newString = sb.toString();

        sb.reverse();
        String reversedString = sb.toString();

        if (newString.equalsIgnoreCase(reversedString)) {
            return true;
        }
        
        return false;
    }
}
