// class Solution {
//     public int lengthOfLIS(int[] arr) {
//         return fun(0,-1,arr);
//     }
//     static int fun(int index,int prev,int[] arr){
//         if(index==arr.length){
//             return 0;
//         }
//         int len = fun(index+1,prev,arr);
//         if(prev==-1 || arr[index]>arr[prev]){
//             len=Math.max(len , 1+fun(index+1,index,arr));
//         }
//         return len;
//     }
// }
class Solution {
    public int lengthOfLIS(int[] nums) {
        List<Integer> res = new ArrayList<>();

        for (int n : nums) {
            if (res.isEmpty() || res.get(res.size() - 1) < n) {
                res.add(n);
            } else {
                int idx = binarySearch(res, n);
                res.set(idx, n);
            }
        }

        return res.size();        
    }

    private int binarySearch(List<Integer> arr, int target) {
        int left = 0;
        int right = arr.size() - 1;

        while (left <= right) {
            int mid = (left + right) / 2;
            if (arr.get(mid) == target) {
                return mid;
            } else if (arr.get(mid) > target) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }

        return left;
    }    
}