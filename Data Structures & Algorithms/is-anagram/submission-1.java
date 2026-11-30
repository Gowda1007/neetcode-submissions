class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }
        HashMap<String,Integer> hm = new HashMap<>();
        HashMap<String,Integer> hm1 = new HashMap<>();
        for(String str : s.split("")){
            hm.put(str,hm.getOrDefault(str,0)+1);
        }
        for(String str : t.split("")){
            hm1.put(str,hm1.getOrDefault(str,0)+1);
        }
        
        for(Map.Entry<String, Integer> entry : hm.entrySet()){
           String str = entry.getKey();
           Integer v = entry.getValue();
           hm1.remove(str,v);
        }
        return hm1.isEmpty();
    }
}
