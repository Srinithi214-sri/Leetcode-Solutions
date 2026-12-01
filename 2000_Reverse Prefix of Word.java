class Solution {
    public String reversePrefix(String word, char ch) {
        int pos=word.indexOf(ch);
        String res="";
        for(int i=pos;i>=0;i--){
            res+=word.charAt(i);
        }
        for(int i=pos+1;i<word.length();i++){
            res+=word.charAt(i);
        }
        return res;
    }
}
