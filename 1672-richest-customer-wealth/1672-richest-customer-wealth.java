class Solution {
    public int maximumWealth(int[][] accounts) 
    {
        int Wealth[] = new int[accounts.length];
        int Max = Wealth[0];
        for(int i=0; i<accounts.length; i++)
        {
            for(int j=0; j<accounts[i].length; j++)
            {
                Wealth[i] += accounts[i][j]; 
            }
        }
        for(int i=0; i<Wealth.length; i++)
        {
            if(Wealth[i] > Max)
            {
                Max = Wealth[i];
            }
        }
        
        return Max;
    }
}