// 1768. Merge Strings Alternately
//  GFG
class mergeString {
    public String mergeAlternately(String word1, String word2) {
        char[] words1 = word1.toCharArray();
        char[] words2 = word2.toCharArray();

        int m = words1.length;
        int n = words2.length;

        char[] result = new char[n + m];
        int i = 0;
        int j = 0;
        int k = 0;
        
        while (i < m && j < n) {
            if (k % 2 == 0) {
                result[k] = words1[i];
                i++;
            } else {
                result[k] = words2[j];
                j++;
            }
            k++;
        }
        while (i < m) {
            result[k] = words1[i];
            i++;
            k++;
        }
        while (j < n) {
            result[k] = words2[j];
            j++;
            k++;
        }
        return new String(result);
    }
}