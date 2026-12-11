class Solution {
    public int calculateScore(int a, int b) {
        // int s1=Integer.bitCount(a);
        // int s2=Integer.bitCount(b);
        return Integer.bitCount(a)>=Integer.bitCount(b)?Integer.bitCount(a)*Integer.bitCount(b):Integer.bitCount(b)/Integer.bitCount(a);
    }
}
