public class Solution {
   
     public static void main(String[] args){
        Solution test = new Solution();
        System.out.println(test.halvingSteps(30)); 
        System.out.println(test.factorial(120));
         
     }

    public Solution() {}

    public String everyOtherChar(String str) {
       
            return "";
        
    }

    public int halvingSteps(int num) {
        int count = 0;
        System.out.println(count);

        while (num > 1){
                if (num <= 1) {
                    count++;
                    return 0;
                }
                if (num > 1) {
                count++;
                num = num / 2;
            }
        }
        return count;
        
    }

    public double factorial(int num) {
        double total = num;
        if (num == 0){
            return (double) 1;
        }
        
        while(num >= 0){
            num -= 1;
             total *= num - 1; 
             total goes to 0 at end fix this
            
        }
        return (double) total;
    }

    public String rightTriangle(int rows, String symbol) {
        //implement code here
        return "";
    }

}
