
class Solution {
    public int minDeletion(String s, int k) {
        int[] arr = new int[26];
        for(char c : s.toCharArray())
            arr[c-'a']++;
        Arrays.sort(arr);
        int count = 0;
        for(int i = 0; i < 26-k; i++)
            count += arr[i];
        return count;
    }
}
