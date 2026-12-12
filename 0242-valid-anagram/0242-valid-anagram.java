class Solution {
    public boolean isAnagram(String s, String t) {
       if(s.length()!= t.length()){
            return  false;

        }  
        
         HashMap<Character, Integer> map = new HashMap<>();
        // count charachetr in s
        
        for(int i =0; i< s.length(); i++){

            char ch = s.charAt(i); //get the curretnt charachteer
             
            map.put(ch, map.getOrDefault(ch,0) + 1);
        }

        //decrese the frequency using t
        for(int i =0; i<t.length(); i++){
            char ch = t.charAt(i);

            if(!map.containsKey(ch)){
                    return false;
            }

            map.put(ch,map.get(ch)-1);

            if(map.get(ch)<0){
                return false;
            }
        }
        return true;  
    }
}