package question;

public class PrimeNum {
    public static void main(String[] args){
        int n=10;
        System.out.println("list of prime number : ");
        for(int i=1; i<=n; i++){
            if(i%2!=0){
                System.out.println(i);
            }
        }
    }
}
