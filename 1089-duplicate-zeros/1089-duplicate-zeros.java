class Solution 
{
    public void duplicateZeros(int[] arr) 
    {
        int key = 0;
        for(int i=0; i<arr.length; i++)
        {
            if(arr[i]==0)
            {
                int position = i;
                for(int j=arr.length-2; j>=i; j--)
                {
                  arr[j+1]= arr[j];

                }
           
                if(position+1<arr.length)
                {
                arr[position+1] = key;
                i++;
                }
            
            }
            
                
            
        }
        
        
    }
}