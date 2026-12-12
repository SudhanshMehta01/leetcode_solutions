class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int k= s1.length();
        int n= s2.length();
        if(k>n) return false;
        HashMap<Character,Integer> map1 = new HashMap<>();
        HashMap<Character,Integer> map2 = new HashMap<>();
        for(int i=0;i<k;i++){
            char a = s1.charAt(i);
            char b = s2.charAt(i);
            map1.put(a,map1.getOrDefault(a,0)+1);
            map2.put(b,map2.getOrDefault(b,0)+1);
        }
        if(map1.equals(map2)) return true;
        for(int i=k;i<n;i++){
            char old = s2.charAt(i-k);
            char next = s2.charAt(i);
            map2.put(old,map2.getOrDefault(old,0)-1);
            if(map2.get(old)==0) map2.remove(old);
            map2.put(next,map2.getOrDefault(next,0)+1);
            if(map1.equals(map2))return true;
        }
        return false;
        
    }


}