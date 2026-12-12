class Solution {
    public String minWindow(String s, String t) {
        int n = s.length();
        int k = t.length();

        if(k > n) return "";

        HashMap<Character, Integer> map1 = new HashMap<>();
        HashMap<Character, Integer> map2 = new HashMap<>();

        for(int i=0; i<k; i++){
            char ch = t.charAt(i);
            map1.put(ch, map1.getOrDefault(ch,0)+1);
        }

        int left = 0;
        int count = 0;
        int minLen = Integer.MAX_VALUE;
        int start = 0;

        for(int right=0; right<n; right++){

            char curr = s.charAt(right);
            map2.put(curr, map2.getOrDefault(curr,0)+1);

            if(map1.containsKey(curr) &&
               map2.get(curr) <= map1.get(curr)){
                count++;
            }

            while(count == k){

                if(right-left+1 < minLen){
                    minLen = right-left+1;
                    start = left;
                }

                char old = s.charAt(left);

                map2.put(old, map2.get(old)-1);

                if(map1.containsKey(old) &&
                   map2.get(old) < map1.get(old)){
                    count--;
                }

                left++;
            }
        }

        if(minLen == Integer.MAX_VALUE) return "";

        return s.substring(start, start+minLen);
    }
}