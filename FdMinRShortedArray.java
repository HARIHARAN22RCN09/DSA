public class FdMinRShortedArray {
     public static int findMin(int nums[]){
		
	  int low = 0, high = nums.length-1;
	  int value = nums[low];
	  while(low<=high){
		int mid = low+ (high-low)/2;
		if(nums[mid]<nums[low]&&nums[mid]<nums[high]){
			value = nums[mid];
			low ++;
			high--;
			continue;
		}
		if(nums[low]<=nums[mid]){ //shorted first half
			 // probability of the value lies on first half
			 
			 if(nums[low]<value){
			     value = nums[low];
				 low=mid+1;
			 }
			 else{
				 low= mid+1;
			 }
			
		}	
		else{                   // shorted second half
           if(nums[mid+1]<value){
		        value = nums[mid+1];
				high=mid-1;
			}
			else {
				high =mid-1;
			}
		}
	   
	  }
		
     return value;
	 }
}
