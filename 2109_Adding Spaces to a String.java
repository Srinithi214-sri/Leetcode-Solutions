class Solution {
    public String addSpaces(String s, int[] spaces) {
       int index=0;
        StringBuilder res=new StringBuilder();
        for(int i=0;i<s.length();i++){
           if(index<spaces.length&&spaces[index]==i){
            res.append(" ");
            index++;
           }
           res.append(s.charAt(i));
        }
        return res.toString();
    }
}
