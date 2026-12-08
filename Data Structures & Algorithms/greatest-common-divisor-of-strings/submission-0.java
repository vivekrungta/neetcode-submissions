class Solution {
    public String gcdOfStrings(String str1, String str2) {
        if(!(str1+str2).equals(str2+str1)) return "";
        int gcd = findGcd(str1.length(),str2.length());
        return (str1+str2).substring(0,gcd);
    }

    public int findGcd(int a,int b){
        if(a<b){
            int tmp =a;
            a=b;
            b=tmp;
        }
        while(b!=0){
            int tmp=b;
            b= a%b;
            a=tmp;
        }
        return a;
    }
}