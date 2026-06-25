package arrays;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class TwoSum {
	
	public int[] twoSum(int[] nums, int target)
	{
		int size = nums.length;
		Map<Integer,Integer> mp = new HashMap<>();
		
		for(int i = 0;i < size; i++)
		{
			int remaining = target - nums[i];
			
			if(mp.containsKey(remaining))
			{
				return new int[] {mp.get(remaining),i};
				
			}
			
			mp.put(nums[i],i);
			
		}
		
		return new int[] {};
		
	}

	public static void main(String[] args) {
		
		int nums[] = {2,7,8,5,6};
		int target = 9;
		
		TwoSum ts = new TwoSum();
		int ans[] = ts.twoSum(nums, target);
		
		System.out.println(Arrays.toString(ans));

	}

}
