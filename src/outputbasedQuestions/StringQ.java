package outputbasedQuestions;

public class StringQ {
    public static void main(String[] args) {
        String str1 = "java";
        String str2 = new String("java");
        System.out.println(System.identityHashCode(str1));
        System.out.println(str2.intern() + " "+ System.identityHashCode(str2));
        System.out.println(System.identityHashCode(str2.intern()));
        System.out.println(str1 == str2.intern());
    }
}
