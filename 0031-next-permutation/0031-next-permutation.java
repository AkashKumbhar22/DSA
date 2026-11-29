import java.util.*;
class Solution {
    public void nextPermutation(int[] nums) {
        int pivot = -1;
        //Find the lowest pivot
        for(int i = nums.length -2 ; i >=0 ; i--){
            if(nums[i] < nums[i+1]){
                pivot = i;
                break;
            }
        }
    //If pivot exists, find the next greater element
    if(pivot != -1){              
    for(int i = nums.length-1; i >= 0 ; i--){
        if(nums[i] > nums[pivot]){
            int temp = nums[i];
            nums[i] = nums[pivot];
            nums[pivot] = temp;
            break;
        }
    }
    } 

    int left = pivot +1;
    int right = nums.length-1;
    while(left < right){
        int temp = nums[left];
        nums[left] = nums[right];
        nums[right] = temp;
        left++;
        right--;
    }
    
    for(int i = 0 ; i< nums.length ; i++){
        System.out.println(nums[i]);
    }
    
}
}