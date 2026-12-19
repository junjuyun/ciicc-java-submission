public class task8 {
/* 
================================= TASK 8 ====================================
Write a program featuring an integer variable arguments method. 
The method should return the sum of all parameters and, for each parameter, 
the cumulative sum up to that point. For instance, given parameters (4, 5, 10), 
the program should compute the total for the first parameter, such as 4 = (1+2+3+4), 
and repeat this process for subsequent parameters.
=============================================================================
*/ 

    public static int cumulativeSum(int... nums) {
        int totalSum = 0;
        
        for(int num : nums){
        int accumulative = 0;

            for(int i = 1; i <= num; i++) {
                 accumulative += i;
            }

        System.out.println("Triangular Number of " + num + ": " + accumulative);
        totalSum += num;
        }

        return totalSum;
    }

    public static void main(String[] args) {
        System.out.println("Total of these numbers: " + cumulativeSum(3,6,9));
    }   

}
