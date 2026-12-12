class Solution {
    public int countCharacters(String[] words, String chars) {
    //     HashMap<Character,Integer> map1=new HashMap<>();
    //     for(int i=0;i<chars.length();i++){
    //         map1.put(chars.charAt(i),map1.getOrDefault(chars.charAt(i),0)+1);
    //     }
    //     int len=0;
    //     for(int i=0;i<words.length;i++){
    //         String ss=words[i];
             
    //         if(check(ss,map1)) len+=ss.length();
    //     }
    //     return len;
    // }
    // static boolean check(String ss,HashMap<Character,Integer> map){
    //     HashMap<Character,Integer> map2=new HashMap<>();
    //      for(int i=0;i<ss.length();i++){
    //         map2.put(ss.charAt(i),map2.getOrDefault(ss.charAt(i),0)+1);
    //     }
    //     for(int i=0;i<ss.length();i++){
    //         if(map2.get(ss.charAt(i))>map.getOrDefault(ss.charAt(i), 0)) {
    //             return false;
    //         }
    //     }
    //     return true;
    int[] f1=new int[26];
    int len=0;
    for(int i=0;i<chars.length();i++){
        f1[chars.charAt(i)-'a']++;
    }
    for(int i=0;i<words.length;i++){
        int[] temp=f1.clone();
        boolean f=true;
        for(int j=0;j<words[i].length();j++){
            char ch = words[i].charAt(j);
                if (temp[ch - 'a'] > 0) {
                    temp[ch - 'a']--;
                } else {
                    f = false;
                    break;
                }
        }
        if(f) len+=words[i].length();
    }
    return len;
    }
}
