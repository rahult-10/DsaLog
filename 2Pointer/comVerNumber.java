// LC : 165. Compare Version Numbers

class Solution {
    public int compareVersion(String version1, String version2) {
        int i = 0;
        int j = 0;

        int m = version1.length();
        int n = version2.length();

        while(i < m || j < n){
            int ver1 = 0;
            int ver2 = 0;

            while(i < m && version1.charAt(i) != '.'){
                ver1 = ver1 * 10 + (version1.charAt(i) - '0');
                i++;
            }

            while(j < n && version2.charAt(j) != '.'){
                ver2 = ver2 * 10 + (version2.charAt(j) - '0');
                j++;
            }

            if(ver1 < ver2) return -1;
            if(ver1 > ver2) return 1;
            i++;
            j++;
        }
        return 0;
    }
}