class Solution {
    public int characterReplacement(String s, int k) {
        int[] freq = new int[26];
        int n = s.length();
        int maxl = 0;
        int maxf = 0;
        int left =0;
        for(int right=0;right<n;right++){
            char ch = s.charAt(right);
            freq[ch-'A']++;
            maxf = Math.max(maxf,freq[ch-'A']);
            int windowl = right - left+1;
            if(windowl-maxf>k){
                freq[s.charAt(left)-'A']--;
                left++;
            }
            maxl = Math.max(maxl,right-left+1);
        }
        return maxl;
    }
}