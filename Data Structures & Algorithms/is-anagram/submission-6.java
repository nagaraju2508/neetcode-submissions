class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() !=t.length())
            return false;
        // HashMap<Character,Integer> hmap1=new HashMap<>();
        // HashMap<Character,Integer> hmap2=new HashMap<>();
        // for(char c:s.toCharArray())
        //     hmap1.put(c,hmap1.getOrDefault(c,0)+1);
        // for(char c:t.toCharArray())
        //     hmap2.put(c,hmap2.getOrDefault(c,0)+1);
        // return hmap1.equals(hmap2);
        int []charr=new int[26];
        for(int i=0;i<s.length();i++)
        {
            charr[s.charAt(i)-'a']++;
            charr[t.charAt(i)-'a']--;
        }
        for(int n:charr)
        {
            if(n!=0)
                return false;
        }
        return true;
        
    }
}
