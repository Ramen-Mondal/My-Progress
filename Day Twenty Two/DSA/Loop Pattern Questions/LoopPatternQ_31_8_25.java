package questions.loop;

public class LoopPatternQ_31_8_25 {
    public static void main(String[] args){

//        Pattern Questions
        /*
//        1)
//            *
//            **
//            ***
//            ****
//            *****
//            ****
//            ***
//            **
//            *
//        pattern1(5);

//        2)    *
//             **
//            ***
//           ****
//          *****
        pattern2(4);

//        3) ****
//            ***
//             **
//              *
//        pattern3(4);
         */

//        4) *********
//            *******
//             *****
//              ***
//               *
//        pattern4(5);
//    5)   *
//        * *
//       * * *
//      * * * *
//     * * * * *
//        pattern5(5);
//
//        6)    *
//             * *
//            * * *
//           * * * *
//          * * * * *
//           * * * *
//            * * *
//             * *
//              *
//        pattern6(5);
//        7)         1
//                 2 1 2
//               3 2 1 2 3
//             4 3 2 1 2 3 4
//           5 4 3 2 1 2 3 4 5
//        pattern7(5);
        pattern8(9);





    }
    public static void pattern8(int r){
        for (int i = 1,a,b,c,s; i <=r*2-1 ; i++) {
            c=(r>=i) ? r+i-1 : r*3-i-1;
            a= (r>=i) ? i : r*2-i;
            b=2;
            s= (r>=i) ? r-i : i-r ;

            for (int j = 1; j <=c ; j++) {
                if(j<=s){
                    System.out.print(" ");
                }else if(a>=1){
                    System.out.print(a--);
                }else{
                    System.out.print(b++);
                }
            }
            System.out.println();
        }
    }
    public static void pattern7(int r){
        for (int i = 1,a,b; i <=r ; i++) {
            a=i;
            b=2;
            for (int j = 1; j <= r+i-1 ; j++) {
                if(j<=r-i){
                    System.out.print(" ");
                }else if(a>=1){
                    System.out.print(a--);
                }else{
                    System.out.print(b++);
                }
            }
            System.out.println();
        }
    }
    public static void pattern6(int r){
        for (int i = 1,a; i <=r*2-1 ; i++) {
            a = r>=i ? r-i : i-r;
            for (int j = 1; j <=r ; j++) {
                if(j<= a){
                    System.out.print(" ");
                }else{
                    System.out.print("* ");
                }
            }
            System.out.println();
        }
    }
    public static void pattern5(int r){
        for (int i = 1; i <=r ; i++) {
            for (int j = 0; j <=r; j++) {
                if(j<=r-i){
                    System.out.print(" ");
                }else{
                    System.out.print("* ");
                }
            }
            System.out.println();
        }
    }
    public static void pattern4(int r){
        for (int i = r; i >=1 ; i--) {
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
    public static void pattern3(int r){
        for (int i = r; i >= 1 ; i--) {
            for (int j = 1; j <=r ; j++) {
                if(j<=r-i){
                    System.out.print(" ");
                }else{
                    System.out.print("*");
                }
            }
            System.out.println();
        }
    }
    public static void pattern2(int r){
        for (int i = 1; i <= r ; i++) {
            for (int j = 1; j <=r ; j++) {
                if(j<=r-i){
                    System.out.print(" ");
                }else{
                    System.out.print("*");
                }
            }
            System.out.println();
        }
    }
    public static void pattern1(int n){
        int a;
        for (int i = 1; i <=n*2-1 ; i++) {
            a= n>=i ? i : n*2-i;
            for (int j = 1; j <=a ; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
