class Solution {
    public boolean detectCapitalUse(String word) {

        // Rule 1: All uppercase
        if(word.equals(word.toUpperCase())) return true;

        // Rule 2: All lowercase
        if(word.equals(word.toLowerCase())) return true;

        // Rule 3: First uppercase, remaining lowercase
        if(Character.isUpperCase(word.charAt(0))) {

            for(int i = 1; i < word.length(); i++) {

                if(!Character.isLowerCase(word.charAt(i))) {
                    return false;
                }
            }

            return true;
        }

        return false;
    }
}