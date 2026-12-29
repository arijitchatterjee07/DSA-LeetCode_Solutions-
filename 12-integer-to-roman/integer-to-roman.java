class Solution
{
    public String intToRoman(int num)
    {
        final int[] numbers ={1000,900,500,400,100,90,50,40,10,9,5,4,1};
        final String[] characters ={"M","CM","D","CD","C","XC","L","XL","X","IX","V","IV","I"};
        StringBuilder sb = new StringBuilder();
        for (int i=0;i < numbers.length;i++)
        {
            if (num == 0)
            {
                break;
            }
            while (num >= numbers[i])
            {
                sb.append(characters[i]);
                num -= numbers[i];
            }
        }
        return sb.toString();
    }
}