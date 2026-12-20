class Solution {
    public long subArrayRanges(int[] arr) {
        long c=0;
        for(int i=0;i<arr.length;i++){
            int max=arr[i],min=arr[i];
            for(int j=i;j<arr.length;j++){
                max=Math.max(max,arr[j]);
                min=Math.min(min,arr[j]);
                c+=max-min;
            }
            
        }
        return c;
    }
}