class Solution {
    public String reverseWords(String s) {
        s = s.trim();
        StringBuilder str = new StringBuilder();
        String[] st = s.split("\\s+");
        for(int i = 0; i<st.length/2;i++){
            String temp = st[st.length-1-i];
            st[st.length-1-i] = st[i];
            st[i] = temp;
        }

       for(int i =0 ; i<st.length;i++){
        if(i==st.length-1){
            str.append(st[i]);
        }else{

        
        str.append(st[i]).append(" ");
        }
       }

       return str.toString();
        
    }
}