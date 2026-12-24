class Solution {
    public String smallestPalindrome(String s) {
        int[] freq=new int[26];
        for(char c:s.toCharArray()){
            freq[c-'a']++;
        }
        StringBuilder half=new StringBuilder();
        for(int i=0;i<26;i++){
            for(int j=0;j<freq[i]/2;j++){
                half.append((char) ('a'+i));
            }
        }
        char middle=' ';
        for(int i=0;i<26;i++){
            if(freq[i]%2==1){
                middle =(char)('a'+i);
            }
        }
        String left=half.toString();
        String right=half.reverse().toString();
        return (middle == ' ')
        ? left + right
        : left + middle + right;
        }
    }
