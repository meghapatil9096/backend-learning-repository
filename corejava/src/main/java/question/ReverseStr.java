package question;

public class ReverseStr {
    public static void main(String[] args){
//        Reverse a string
        String str = "Automatic";
        StringBuilder reverse = new StringBuilder(str).reverse();
        System.out.println(reverse);

//        without reverse method
        String rev = "";
        for(int i=str.length()-1; i>=0;i--){
            rev += str.charAt(i);
        }
        System.out.println(rev);


    }
}
