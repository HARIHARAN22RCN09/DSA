import java.util.ArrayList;

public class FdTimesofRotationOfShrtArray {
     public int findKRotation(ArrayList<Integer> nums) {
    int low = 0, high = nums.size()-1;
	  int value = nums.get(low);
	  while(low<=high){
		int mid = low+ (high-low)/2;
		if(nums.get(mid)<nums.get(low)&&nums.get(mid)<nums.get(high)){
			value = nums.get(mid);
			low ++;
			high--;
			continue;
		}
		if(nums.get(low)<=nums.get(mid)){ //shorted first half
			 // probability of the value lies on first half
			 
			 if(nums.get(low)<value){
			     value = nums.get(low);
				 low=mid+1;
			 }
			 else{
				 low= mid+1;
			 }
			
		}	
		else{                   // shorted second half
           if(nums.get(mid+1)<value){
		        value = nums.get(mid+1);
				high=mid-1;
			}
			else {
				high =mid-1;
			}
		}
	   
	  }

     for(int i=0 ; i<nums.size();i++){
        if(nums.get(i)==value){
            return i;
        }
     }	
     return 0;
     
    }
}
