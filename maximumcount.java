public class maximumcount {
    public int maximumCount(int[] nums) {
        int n = nums.length;
        int poscount = 0;
        int negcount = 0;
        for(int i = 0; i<n; i++){
            if(nums[i] < 0){
                negcount++;
            }
            if(nums[i] > 0){
                poscount++;
            }
            if(nums[i] == 0){
                continue;
            }
        }
        return Math.max(poscount,negcount);
    }

    public static void main(String[] args) {
        maximumcount solution = new maximumcount();
        int[] nums = {-3, -2, -1, 0, 1, 2, 3};
        int result = solution.maximumCount(nums);
        System.out.println("Maximum count of positive or negative numbers: " + result);
    }
}
