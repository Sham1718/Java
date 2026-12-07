package org.dsa.SlidingWindow;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

public class SubStringNonRepeating {

    public static int nonRepeating(String s){
        if (s==null ||s.isEmpty()){
            return 0;
        }
        int count=0;
        int l=0;
        HashSet<Character> seen=new HashSet<>();
        for (int r=0;r<s.length();r++){
            char current =s.charAt(r);

            while (seen.contains(current)){
                seen.remove(s.charAt(l));
                l++;
            }
            seen.add(current);
            count=Math.max(count,r-l+1);
        }
        return count;
    }

    //Direct jump to the l==r  skipping the traverse of both l and r , while counting best
    // length using each time add element r-l+1
    // it goes like o(n) time complextiy but space complexity increases in set problem time
    // complexity  complexity is o(2n) and space complexity is o(r-l);
    //
    public static int lengthOfLongestSubstring(String s) {
        Map<Character, Integer> lastIndex = new HashMap<>();
        int left = 0, best = 0;
        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            if (lastIndex.containsKey(c) && lastIndex.get(c) >= left) {
                left = lastIndex.get(c) + 1;
            }
            best = Math.max(best, right - left + 1);
            lastIndex.put(c, right);
        }
        return best;
    }


    public static void main(String[] args){
       String a="ydcvjytrdsertyjnbvc";
       System.out.println(nonRepeating(a));
    }
}
