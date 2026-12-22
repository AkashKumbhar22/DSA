import java.util.*;
class Solution {
    public int romanToInt(String s) {

        HashMap<Character,Integer> map = new HashMap<>();
        map.put('I',1);
        map.put('V',5);
        map.put('X',10);
        map.put('L',50);
        map.put('C',100);
        map.put('D',500);
        map.put('M',1000);

    int sum = 0;

        for(int i = 0 ; i< s.length()-1 ; i++){
            int v1 = map.get(s.charAt(i));
             int v2 = map.get(s.charAt(i+1));
        if(v1< v2){
            sum -= v1;
        }
        else{
            sum +=v1;
        }
                }
            sum += map.get(s.charAt(s.length()-1));
            return sum;
    }
}