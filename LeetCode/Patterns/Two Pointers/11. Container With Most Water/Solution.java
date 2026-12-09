class Solution {
    public int maxArea(int[] height) {
        int left=0, right=height.length-1;
        int lp=0; int rp=0;
        int max=0;
        while(lp<rp)
        {
            if(height[left]<height[right])
            {
                if(max<(height[left]*(right-left)))
                {
                    max=height[left]*(right-left);
                    lp=left;
                    rp=right;
                    left++;
                }
                else
                {
                    left++;
                }
            }
            else
            {
                if(max<(height[right]*(right-left)))
                {
                    max=height[right]*(right-left);
                    lp=left;
                    rp=right;
                    right--;
                }
                else
                {
                    right--;
                }
            }
           
        }
         return max;

    }
}