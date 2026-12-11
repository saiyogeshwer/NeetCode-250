class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int[] ans=new int[m+n];
        int start1=0;
        int start2=0;
        int k=0;
        while(start1<m&&start2<n){
            if(nums1[start1]>nums2[start2]){
                ans[k]=nums2[start2];
                start2++;
            }else{
                ans[k]=nums1[start1];
                start1++;
            }
            k++;
        }
        if(start1<m){
            for(int i=start1;i<m;i++){
                ans[k++]=nums1[i];
            }
        }else{
            for(int i=start2;i<n;i++){
                ans[k++]=nums2[i];
            }
        }
        for(int i=0;i<m+n;i++){
            nums1[i]=ans[i];
        }
    }
}
