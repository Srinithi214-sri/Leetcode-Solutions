class Solution {
    public List<List<String>> findMismatchedSegments(String s1, String s2) {
        int i = 0;
        List<List<String>> list = new ArrayList<>();        
        while (i < s1.length()) {
            if (s1.charAt(i) != s2.charAt(i)) {
                List<String> l = new ArrayList<>();
                String res1 = "";
                String res2 = "";
                
                while (i < s1.length() && s1.charAt(i) != s2.charAt(i)) {
                    res1 += s1.charAt(i);
                    res2 += s2.charAt(i);
                    i++;
                }
                
                l.add(res1);
                l.add(res2);
                list.add(l);
            } else {
                i++;
            }
        }
        return list;
    }
}
