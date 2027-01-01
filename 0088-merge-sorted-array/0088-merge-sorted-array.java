class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int[] ans = new int[m+n];
        int index = 0;
        int j = 0;
        int i = 0;

        while(i<m && j <n){
           if(nums1[i] < nums2[j]){
            ans[index] = nums1[i];
            index++;
            i++;
           }
            else {
                ans[index] = nums2[j];
                index++;
                j++;
        
            }
        }

        while(j<n){
            ans[index] = nums2[j];
            index++;
            j++;
        }

        while(i<m){
            ans[index] = nums1[i];
             index++;
            i++;
        }

        for(int k = 0 ; k < ans.length ; k++){
        nums1[k] =  ans[k];
        }
        System.out.println(nums1);
    }
}