class Solution {
    public int secondHighest(String s) {
    int largest =-1;
    int seclarge = -1;

    for(int i=0; i<s.length(); i++){
        char ch = s.charAt(i);
       if(Character.isDigit(ch)){
        int digit = ch - '0';
        if(digit > largest){
            seclarge = largest ;
            largest = digit; 
        }else if (digit < largest && digit > seclarge) {
                    seclarge = digit;
                }
    }
    }
    return seclarge;
    }
}