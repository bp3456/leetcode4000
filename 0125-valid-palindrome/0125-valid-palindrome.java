class Solution {
    public boolean isPalindrome(String s) 
    {
        s = s.toLowerCase();

        String cleaned = "";

        for(int i=0; i<s.length(); i++)
        {
            char character = s.charAt(i);

            if(Character.isLetterOrDigit(character))
            {
                cleaned = cleaned+character;
            }
        }

        StringBuilder builder = new StringBuilder(cleaned);
        String reverse = builder.reverse().toString();

        return cleaned.equals(reverse);

        
    }
}