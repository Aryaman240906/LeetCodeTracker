// Last updated: 08/12/2026, 18:36:14
1class Solution {
2    public int majorityElement(int[] nums) {
3        int count = 1;
4        int candidate = nums[0];
5        for(int i=1; i<nums.length; i++){
6            if(candidate == nums[i]){
7                count++;
8            }
9            else{
10                count--;
11            }
12            if(count == 0){
13                candidate = nums[i];
14                count = 1;
15            }
16        }
17        return candidate;
18    }
19}