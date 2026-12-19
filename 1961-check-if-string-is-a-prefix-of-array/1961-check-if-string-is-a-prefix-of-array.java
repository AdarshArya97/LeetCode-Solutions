class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String str = String.join("", words);
        
        String[] prefix = new String[words.length];
        prefix[0] = words[0];
        for(int i=1;i<words.length;i++){
            prefix[i] = prefix[i-1]+words[i];
        }
        for(int i=0;i<prefix.length;i++){
            if(s.equals(prefix[i])){
                return true;
            }
        }
        return false;

    }
}