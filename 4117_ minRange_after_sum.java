class Solution {
    public int minRange(int a, int b, int c) {
        int max=-1;
        int min=10000;
        if(a>(b+c)){
            max=Math.max((b+c),b);
            max=Math.max(max,c);
            min=Math.min((b+c),b);
            min=Math.min(min,c);
            // System.out.print(max+" "+min);
            return max-min;
        }
        else if(b>(a+c)){
            max=Math.max((a+c),a);
            max=Math.max(max,c);
            min=Math.min((a+c),a);
            min=Math.min(min,c);
            return max-min;
        }
        else if(c>(a+b)){
            max=Math.max((a+b),a);
            max=Math.max(max,b);
            min=Math.min((a+b),a);
            min=Math.min(min,b);
            return max-min;
        }
        else{
            max=Math.max(a,b);
            max=Math.max(max,c);
            min=Math.min(a,b);
            min=Math.min(min,c);
        }
        // System.out.print(max+" "+min);
        return max-min;
    }
}
