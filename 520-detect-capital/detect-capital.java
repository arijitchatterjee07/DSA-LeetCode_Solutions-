class Solution
{
    public boolean detectCapitalUse(String word)
    {
        if ((word.toUpperCase()).equals(word))
        {
            return true;
        }
        else if ((word.toLowerCase()).equals(word))
        {
            return true;
        }
        else if ((word.substring(1, word.length())).equals((word.substring(1, word.length())).toLowerCase()))
        {
            if (word.charAt(0) == Character.toUpperCase(word.charAt(0)))
            {
                return true;
            }
        }

        return false;
    }
}