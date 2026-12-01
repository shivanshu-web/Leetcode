class Solution {

    public int removeElement(int[] nums, int val) {
        int i = 0;
        int j = nums.length-1;
       
        while(i<=j){
            
            if(nums[i]==val){
                while(i<=j && nums[j]==val){
                    j--;
                }

                if(i<=j){
                    int v = nums[j];
                    nums[j] = nums[i];
                    nums[i]= v;

                   j--;

                }
            }else{i++;}


        }
        return j+1;


        
    }
}