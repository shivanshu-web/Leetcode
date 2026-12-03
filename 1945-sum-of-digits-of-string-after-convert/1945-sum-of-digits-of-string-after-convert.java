class Solution {

    public int getsum(int n){
        int sum = 0; 
        while(n!=0){
            int d = n%10;
            sum +=d;
            n = n/10;

        }
        return sum;
    }
    public int getLucky(String s, int k) {
      //  StringBuilder str = new StringBuilder();
        int sum = 0;
        for(int i = 0; i<s.length();i++){
            int d = (s.charAt(i)-'a')+1;
            sum += getsum(d);
           // str.append(d);

        }

      //  int num = Integer.parseInt(str.toString());
        for(int i =0;i<k-1;i++){
            sum = getsum(sum);
        }

        return sum;
        

        
    }
}