class Solution {
    public int trap(int[] height) {
        int i=0;
        int j=1;

        if(height.length<=2) {
            return 0;
        }

        int d=0;
        int sum=0;
        int s=0;

        // First pass: Left to right
        while(j<height.length){
            if(height[i]>height[j]){
                j++;
                d++;
            }else{
                for(int x=i+1;x<j;x++){
                    s+=height[x];
                }
                sum+=d*Math.min(height[i],height[j])-s;

                s=0;
                d=0;
                i=j;
                j=i+1;
            }
        }

        i=height.length-1;
        j=i-1;

        while(j>=0){
            if(height[i]>=height[j]) {
                j--;
            }else{
                for(int x=j+1;x<i;x++) {
                    s+=height[x];
                }

                int d2 = i-j-1;

                sum+=d2*Math.min(height[i],height[j]) - s;

                s=0;
                i=j;
                j=i-1;
            }
        }

        return sum;
    }
}
