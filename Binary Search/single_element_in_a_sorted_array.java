//https://leetcode.com/problems/single-element-in-a-sorted-array/submissions/2205673083/

class Solution {
    public int singleNonDuplicate(int[] nums) {
       int n = nums.length;
       int s = 0;
       int e = n-1;

       while(s<=e){
        int mid = s+(e-s)/2;

        if(s==e){
        return nums[s];
        }

        int cv = nums[mid];

        int pv = -1;
        if(mid-1 >=0 ){
            pv = nums[mid-1];
        }

        int nv = -1;
        if(mid+1 < n ){
            nv = nums[mid+1];
        }

        if(cv != pv && cv!=nv){
            return cv;
        }
        if(cv != pv && cv==nv){
            int siop = mid;
            if((siop & 1) == 1){
                e = mid - 1;
            }else{
                s = mid+1;
            }
        }
        else{
            if(cv == pv && cv!= nv){
                int eiop = mid;
                if((eiop & 1) == 1){
                    s = mid+1;
                }
                else{
                    e = mid-1;
                }
            }
        }
        
       }
       return -1;
    }
}
  
