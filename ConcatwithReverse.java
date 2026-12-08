class ConcatwithReverse {

    public int[] concatWithReverse(int[] nums) {
        int n = nums.length;
        int ans[] = new int[2*n];

        for(int i=0; i<n; i++){
            ans[i] = nums[i];
        }

        for(int i=n-1; i>=0; i--){
            ans[n+i] = nums[n-1-i];
        }

        return ans;
    }

    public static void main(String[] args) {

        int nums[] = {1, 2, 3};

        ConcatwithReverse obj = new ConcatwithReverse();

        int result[] = obj.concatWithReverse(nums);

        for(int i=0; i<result.length; i++){
            System.out.print(result[i] + " ");
        }
    }
}