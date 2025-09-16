public class palindrome {
    public static void main(String[] args) {
        String str = "madam";
        String revStr = new StringBuilder(str).reverse().toString();
        System.out.println(revStr);
        if(str.equals(revStr)){
            System.out.println("Palindrome");
        } else {
            System.out.println("Not a Palindrome");
        }
    }
}
