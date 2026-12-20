class Solution {
    public int[] rearrangeArray(int[] nums) {
        int n = nums.length ;
        int[] pos = new int[n/2];
        int[] neg = new int[n/2];
        int a = 0;
        int b = 0;
        for ( int i = 0 ; i < nums.length ; i++ ) {
            if ( nums[i] >= 0 ) { 
                pos[a] = nums[i] ;
                a++ ; 
            } else {
                neg[b] = nums[i];
                b++;
            }
        }
        int x = 0;
        int y = 0;
        for ( int i = 0 ; i < nums.length ; i++ ) {
            if ( i%2==0 ) {
                nums[i] = pos[x];
                x++; 
            } else {
                nums[i] = neg[y];
                y++;
            }
        }
        return nums ;
    }
}