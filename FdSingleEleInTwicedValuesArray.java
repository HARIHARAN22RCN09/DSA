public class FdSingleEleInTwicedValuesArray {
    public static int fsea(int nums[]){
	 
	      int low = 0 , high = nums.length-1;
		  if((nums.length) == 1){
			  return nums[low];
		  }
		  else{
		   while(low<=high){
			  int mid = low+(low+high)/2;
			  
			  if(nums[mid]!=nums[mid-1]&&nums[mid]!=nums[mid+1]){
                return nums[mid];				  
			  }
			  if(nums[low]!=nums[low+1]){
				  return nums[low];
			  }
			  else if(nums[high]!=nums[high-1]){
				  return nums[high];
			  }
			  else{
				  low = low+2;
				  high= high-2;
			  }
		   }
		  }
		  return -1	;
	 }
    
}
