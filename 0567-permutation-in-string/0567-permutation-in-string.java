class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int n = s1.length();
        int m = s2.length();
        if(n > m) {
            return false;
        }
        int freq1[] = new int[26];
        int freq2[] = new int[26];
        
        // Count frequency of s1
        for(int i = 0; i < n; i++) {
            freq1[s1.charAt(i) - 'a']++;
        }
        // Count first window of s2
        for(int i = 0; i < n; i++) {
            freq2[s2.charAt(i) - 'a']++;
        }
        // Compare first window
        if(Arrays.equals(freq1, freq2)) {
            return true;
        }
        // Sliding window
        for(int i = n; i < m; i++) {
            // Remove outgoing character
            freq2[s2.charAt(i - n) - 'a']--;
            // Add incoming character
            freq2[s2.charAt(i) - 'a']++;
            // Compare frequencies
            if(Arrays.equals(freq1, freq2)) {
                return true;
            }
        }

        return false;
    }
}