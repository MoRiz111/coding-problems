package leetcode_problems.system_design_leetcode_problems.system_design_lc_non_nc_150;

/**
 * Could use both int[] version or 3 variable version both are right,
 * but int[] version is more concise
 * 
 * TC - O(1)
 * SC - O(1)
 */
public class LC1603_DesignParkingSystem {
//	private int big;
//	private int medium;
//	private int small;
	
	private int[] parkingSpaces;
	
	
    public LC1603_DesignParkingSystem(int big, int medium, int small) {
//        this.big = big;
//        this.medium = medium;
//        this.small = small;
    	
    	this.parkingSpaces = new int[] {0,big,medium,small};
    }
    
    public boolean addCar(int carType) {
    	//could use if-else ladder, as best, not this shitty switch case
//        switch (carType) {
//	        case 1:
//	        	if (this.big > 0) {
//	        		this.big--;
//	        		return true;
//	        	} else {
//	        		return false;
//	        	}
//	        case 2:
//	        	if (this.medium > 0) {
//	        		this.medium--;
//	        		return true;
//	        	} else {
//	        		return false;
//	        	}
//	        case 3:
//	        	if (this.small > 0) {
//	        		this.small--;
//	        		return true;
//	        	} else {
//	        		return false;
//	        	}
//	        default:
//	        	return false;
//	        }
        
        if (this.parkingSpaces[carType] > 0) {
        	this.parkingSpaces[carType]--;
        	return true;
        }
        
        return false;
    }
}
