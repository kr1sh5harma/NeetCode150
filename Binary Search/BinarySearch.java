public class BinarySearch{
    public int search(int[] nums, int target){
        int i = 0;
        int j = nums.length-1;

        while(i<=j){
            int mid = i + (j-i) / 2;
            if(nums[mid] > target) end = mid-1;
            else if(nums[mid] < target) st = mid-1;
            else return mid;
        }
        return -1;
    }
}