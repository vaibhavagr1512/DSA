class Solution {
    public String decodeString(String s) {
        Stack<Integer> number = new Stack<>();
        Stack <String> stringcount = new Stack<>();
        String current = "";
        int k = 0 ;
        for(char ch : s.toCharArray()){
        if(Character.isDigit(ch)){
            k = k*10 +(ch-'0');
        } 
        else if(ch =='['){
            number.push(k);
            stringcount.push(current);
            k= 0 ; 
            current = "";
        }
        
        else if(ch == ']'){
            int repeattimes = number.pop();
            String previous = stringcount.pop(); 
            String temp = "";
        
        for(int i = 0;  i< repeattimes ; i++){
            temp += current;
        }
        current =  previous + temp;
    }
    else{
        current += ch  ;
    }
        }
    return current ;

        
    }
}