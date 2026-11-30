/*class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        int n=s.length();
        int m=p.length();
        int k=0;
        int arr=new int[m];
        for(int i =0;i<n;i++)
        {
            int j=0;
            if(j<n && s.chatAt(i+j)==p.charAt(j))
            {
                j++;
            }
            if(j==n)
            {
                arr[k]++=i;
            }
        }
        return arr;
    }
}*/
class Solution {
    public List<Integer> findAnagrams(String s, String p) {

        List<Integer> ans = new ArrayList<>();

        int n = s.length();
        int m = p.length();

        if(n < m) {
            return ans;
        }

        int freq1[] = new int[26];
        int freq2[] = new int[26];

        // Count frequency of characters in p
        for(int i = 0; i < m; i++) {
            freq1[p.charAt(i) - 'a']++;
        }

        // First window frequency
        for(int i = 0; i < m; i++) {
            freq2[s.charAt(i) - 'a']++;
        }

        // Check first window
        if(Arrays.equals(freq1, freq2)) {
            ans.add(0);
        }

        // Slide the window
        for(int i = m; i < n; i++) {

            // Remove outgoing character
            freq2[s.charAt(i - m) - 'a']--;

            // Add incoming character
            freq2[s.charAt(i) - 'a']++;

            // Compare frequencies
            if(Arrays.equals(freq1, freq2)) {
                ans.add(i - m + 1);
            }
        }

        return ans;
    }
}