public class LoopPatternQ_1_9_25 {
    public static void main(String[] args) {

//     1) 4 4 4 4 4 4 4
//        4 3 3 3 3 3 4
//        4 3 2 2 2 3 4
//        4 3 2 1 2 3 4
//        4 3 2 2 2 3 4
//        4 3 3 3 3 3 4
//        4 4 4 4 4 4 4
        pattern1(9);
    }
    public static void pattern1(int r){
        int aa = 2;
        for (int i = r*2-1,a,ii,b,count; i >=1 ; i--) {
            a=r;
            ii=(i>=r) ? i-r+1 : aa++;
            b=ii*2-1;
            count = 0;
            for (int j = 1; j <= r*2-1 ; j++) {
                if(a==ii && count < b){
                    System.out.print(a);
                    count++;
                }else if(a>ii && count < b){
                    System.out.print(a--);
                }else{
                    System.out.print(++a);
                }
            }
            System.out.println();
        }
    }
}
