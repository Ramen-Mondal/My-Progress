package questions.loop;

import com.sun.security.jgss.GSSUtil;

import java.util.Arrays;

public class LoopQuestionsPractice_30_8_25 {
    public static void main(String[] args) {

        //Array Questions\\
       /*
//       1) Count the number of digits for a given number n
//        System.out.println(countDigit(0));
//        2) Find the sum of digits in a given number positive n
//        System.out.println(sumOfDigits(721543));
//        3) Reverse the digits of a number n
//        System.out.println(addSeries(12345));
//        4) Find the sum of the following series
//         ans = 1 -2 +3 -4 + ...n
//        System.out.println(addSeries(5));
//       5) Print the first n factorial number
//        int [] ans = fistNFactorial(5);
//        System.out.println(Arrays.toString(ans));
//        6) Given 2 numbers a and b. Find a rise to the poser b
//        System.out.println(power(2,4));
        */

        //***** Patter Print *****\\
        /*
//       1) ******
//          ******
//          ******
//        pattern1(3,6);
//        2) ******
//           *    *
//           *    *
//           ******
//        pattern2(4,6);
//        3)  *
//            **
//            ***
//            ****
//        pattern3(4);
//        4)  ****
//            ***
//            **
//            *
//        pattern4(4);

//        5)   *
//            ***
//           *****
//          *******
//        pattern5(4);
         */
//        6) 1234567
//           2345671
//           3457412
//           4567123
//           5671234
//           6712345
//           7123456
//        pattern6(7);

//        7) 123456
//           123456
//           123456
//           123456
//        pattern7(4,6);
//        8) 121212
//           212121
//           121212
//           212121
//        pattern8(4,6);
//        9) 1
//           12
//           123
//           1234
//        pattern9(4);
//        10)    1
//              121
//             12321
//            1234321
//        pattern10(4);
//        11)    1
//              2  2
//              3   3
//             4444444
//        pattern11(4);






    }

    public static void pattern11(int r){
        int a ;
        for (int i = 1; i <=r ; i++) {
            a=1;
            for (int j = 1; j <=r+i-1 ; j++) {
                if(j<=r-i){
                    System.out.print(" ");
                }else if(a==1 || j==r+i-1 || i==r){
                    System.out.print(i);
                    a++;
                }else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }

    }
    public static void pattern10(int r){
        int a,b;
        for (int i = 1; i <= r ; i++) {
            a=i;
            b = 1;
            for (int j = 1; j <= r+i-1 ; j++) {
                if(j<=r-i){
                    System.out.print(" ");
                } else if (b<=i) {
                    System.out.print(b++);
                }else{
                    System.out.print(--a);
                }
            }
            System.out.println();
        }
    }
    public static void pattern9(int r){
        for (int i = 1; i <=r ; i++) {
            for (int j = 1; j <=i ; j++) {
                System.out.print(j);
            }
            System.out.println();
        }
    }
    public static void pattern8(int r, int c){
        for (int i = 1; i <= r ; i++) {
            for (int j = 1; j <= c ; j++) {
                if((i+j)%2==0){
                    System.out.print("1");
                }else{
                    System.out.print("2");
                }
            }
            System.out.println();
        }
    }

    public static void pattern7(int r, int c){
        for (int i = 1; i <=r; i++) {
            for (int j = 1; j <=c ; j++) {
                System.out.print(j);
            }
            System.out.println();
        }
    }

    public static void pattern6(int r){
        int a,b;
        for (int i = 1; i <= r ; i++) {
            a=i;
            b=1;
            for (int j = 1; j <= r ; j++) {
                if(a<=7){
                    System.out.print(a++);
                }else{
                    System.out.print(b++);
                }
            }
            System.out.println();
        }
    }

   public static void pattern5(int r){
       for (int i = 1; i <= r ; i++) {
           for (int j = 1; j <=r+i-1 ; j++) {
               if(j<=r-i){
                   System.out.print(" ");
               }else{
                   System.out.print("*");
               }
           }
           System.out.println();
       }
   }

    public static void pattern4(int r){
        for (int i = r; i >=1 ; i--) {
            for (int j = 1; j <= i ; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    public static void pattern3(int r){
        for (int i = 1; i <= r ; i++) {
            for (int j = 1; j <=i ; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    public static void pattern2(int r, int c){
        for (int i = 1; i <=r ; i++) {
            for (int j = 1; j <=c ; j++) {
                if((i==1 || i== r || j==1 || j==c)){
                    System.out.print("*");
                }else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }

    public static void pattern1(int r, int c){
        for (int i = 1; i <= r; i++) {
            for (int j = 1; j <=c ; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    public static int power(int a , int b){
        int ans = 1;
        for (int i = 0; i < b; i++) {
            ans *= a;
        }
        return ans;
    }

    public static int[] fistNFactorial(int n){
        int[] ans = new int[n];
        int factorial = 1;
        for (int i = 1; i <= n ; i++) {
            factorial *= i;
            ans[i-1] = factorial;
        }
        return ans;
    }

    public static int addSeries(int n){
        int ans = 0;
        int i = 0;
        while(n>=i){

            if(i%2 ==0){
                ans -= i;
            }else {
                ans += i;
            }
            i++;
        }
        return ans;
    }

    public static int reverseDigit2(int n){

        //Way 1
//        int countDigit = countDigit(n);
//        int numberPositionValue = (int)Math.pow(10,countDigit-1);
//        int ans = 0;
//        while(n>0){
//            int temp = n%10;
//            ans += (temp * numberPositionValue);
//            numberPositionValue /= 10;
//            n=n/10;
//        }
//        return ans;

        //Way 2
        int ans = 0;
        while(n>0){
            ans = ans*10+(n%10);
            n = n/10;
        }
        return ans;
    }

    public static int reverseDigit(int n){
//        String sAns ="";
        StringBuilder sAns = new StringBuilder();
        while(n>0){
//            sAns += n%10;
            sAns.append(n%10);
            n=n/10;
        }
//        return Integer.parseInt(sAns);
        return Integer.parseInt(String.valueOf(sAns));
    }

    public static int sumOfDigits(int n){
        int sum = 0;
        while(n>0){
            sum += n%10;
            n = n /10;
        }
        return sum;
    }

    public static int countDigit(int n){
        if(n<0){
            n = n * -1;
        }
        if(n==0) return 1;
        int count = 0;
        while(n>0){
            n=n/10;
            count++;
        }
        return  count;
    }

}
