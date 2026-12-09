class Solution {
    public int maxArea(int[] height) {
        int left=0, right=height.length-1;
        int max=0;
        while(left<right)
        {
            if(height[left]<height[right])
            {
                if(max<(height[left]*(right-left)))
                {
                    max=height[left]*(right-left);
                }
                left++;
            }

            else
            {
                if(max<(height[right]*(right-left)))
                {
                    max=height[right]*(right-left);
                }
                right--;
            }
           
        }
         return max;

    }
}