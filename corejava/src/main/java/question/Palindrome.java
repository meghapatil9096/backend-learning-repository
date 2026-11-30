package question;

public class Palindrome {
    public static void main(String[] args){
//        Check String is palindrome
        String name = "madam";
        String rev = new StringBuilder(name).reverse().toString();
        System.out.println("This string is palindrome : "+name.equals(rev));


        // without string builder
        String n = name, r="";
        for(int i=name.length()-1; i>=0;i--){
            r += name.charAt(i);
        }
        if (n.equals(r)){
            System.out.println("This string is palindrome");
        } else System.out.println("This string is not palindrome");

    }
}
