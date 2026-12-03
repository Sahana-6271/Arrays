
//Brutte force approch 

class TrapRainWater {
    public int trap(int[] height) {

       int n = height.length;
       int totalwater = 0;

       for(int i=0 ; i<n ; i++){
        int leftmax = 0 , rightmax = 0 ;
        for(int j=0 ; j<=i ; j++){
            leftmax = Math.max(leftmax , height[j]);
        }
        for(int j=i ; j<n ; j++){
            rightmax = Math.max(rightmax , height[j]);
        }
        totalwater += Math.min(leftmax,rightmax)-height[i];
       }
       return totalwater;
    }
}
