package question;

public class FibonacciSeries {
    public static void main(String[] args){
//        Fibonacci Series
        int n = 0;
        int m = 1;
        int c;
        int t = 10;
        for(int i=1; i<=t; i++){
            System.out.println(n);
            c=n+m;
            n=m;
            m=c;
        }
    }
}
