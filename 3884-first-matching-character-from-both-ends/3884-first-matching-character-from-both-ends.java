class Solution {
    public int firstMatchingIndex(String s) {
        int a=-1,i=0,j=s.length()-1;
        while(i<=j){
            if(s.charAt(i)==s.charAt(j)){
                a=i;
                break;
            }
            i++;
            j--;
        }
        return a;
    }
}