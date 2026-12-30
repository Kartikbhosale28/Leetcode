class Solution {
    public int search(int[] nums, int target) {
        int low =0;
        int high=nums.length-1;
        while(low<=high){
            int mid =low +(high-low)/2;

            if(nums[mid]==target){
                return mid;
            }
            if(nums[low]<=nums[mid]){
                if(target>=nums[low]&&target<nums[mid]){
                    high =mid-1;
                }else{
                    low =mid+1;
                }
            }else{
                if(target>nums[mid] && target<=nums[high] ){
                     low=mid+1;
                }else{
                    high =mid-1;
                }
               
            }
        }
        return -1;
    }
}


// Step-by-step approach

// 1. Set the search boundaries: Start with low = 0 and high = nums.length - 1, and loop while low <= high so even a single remaining element is checked.
// 2. Compute mid safely: Use int mid = low + (high - low) / 2; to avoid integer overflow.
// 3. Check for a direct match: If nums[mid] == target, return mid immediately.
// 4. Identify which half is sorted: Compare nums[low] <= nums[mid] to see if the left half (low..mid) is normally sorted (using the distinct-values guarantee).
// 5. Handle the left-sorted case (nums[low] <= nums[mid]):
// 	• Check if target lies inside [nums[low], nums[mid]) (nums[low] <= target && target < nums[mid]).
// 	• If yes, narrow left with high = mid - 1.
// 	• Otherwise (else), discard the sorted left half with low = mid + 1—without assuming the right half is sorted yet.
// 6. Handle the right-sorted case (else):
// 	• Since the left half has the rotation drop, the right half (mid..high) is sorted.
// 	• Check if target lies inside (nums[mid], nums[high]] (nums[mid] < target && target <= nums[high]).
// 	• If yes, narrow right with low = mid + 1; otherwise, set high = mid - 1.
// 7. Return -1 if not found: If the loop ends without finding target, return -1