package ValidAnagrams;

import java.util.HashMap;
import java.util.Map;

public class ValidAnagrams {

    public static void main(String[] args) {
        String s = "racecar";
        String t = "carrace";

        boolean ans = isAnagram(s,t);
        System.out.println("isAnagram: "+ans);
        boolean  ans2 = isAnagram2(s,t);
        System.out.println("isAnagram2: "+ans2);
    }

    public static boolean isAnagram(String s, String t) {
        Map<Character, Integer> map = new HashMap<>();

        for(int i=0; i<s.length(); i++){
            char c = s.charAt(i);
            map.put(c, map.getOrDefault(c, 0)+1);
        }

        for(int j=0; j<t.length(); j++){
            char c = t.charAt(j);
            map.put(c, map.getOrDefault(c, 0)-1);
        }

        for(Map.Entry<Character, Integer> entry: map.entrySet()){
            if(entry.getValue()!=0){
                return false;
            }
        }

        return true;
    }

    public static boolean isAnagram2(String s, String t) {
        if(s.length()!=t.length()) return false;

        int[] counts =  new int[26];
        for(int i=0; i<s.length(); i++){
            counts[s.charAt(i)-'a']++;
            counts[t.charAt(i)-'a']--;
        }
        for(int count: counts){
            if(count!=0) return false;
        }
        return true;
    }
}
