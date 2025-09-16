package StringsExamples;

public class StringExample {
    public static void main(String[] args) {
        String s1="hello";
        String s2="hello";
        System.out.println(s1==s2);//it's points same reference.

        String s3 ="java";
        String s4 = new String("java");//creates new object in heap
        System.out.println(s3==s4);//it's create different references.

        String s5 = "hello";
        s5.concat("world");//concat returns new string but it's not stored.
        System.out.println(s5);

        String s6 = "hello";
        String s7=s6;
        s6 = s6.concat("world");//concat returns new string because it's stored.
        System.out.println(s6);

        String s8 = "abc";
        String s9 = s8.toUpperCase();
        s8 = s8.toUpperCase();
        System.out.println(s8.hashCode()+" : "+s9.hashCode());
        System.out.println(s8 == s9); //toUpperCase() creates a new string. But since the result is cached, both refer to the same object.

        String s = "abc";
        s.replace('a', 'a');
        System.out.println(s == s.replace('a', 'a'));//No changes are made, so Java optimizes and returns the same object.

        String s10 = "hello";
        String s11 = "he" + "llo";
        System.out.println(s10 == s11);//Compile-time constant concatenation, both refer to the same literal.

        String s12 = "hello";
        String s13 = new String("hello");
        System.out.println(s12.equals(s13));
        System.out.println(s12 == s13);//equals() compares content; == compares references.

        String s14 = "abc";
        String s15 = s14;
        s14 = "def";
        System.out.println(s15);//s2 is still pointing to the original string.


        String s16 = "ab";
        String s17 = "cd";
        String s18 = "abcd";
        String s19 = s16 + s17;
        System.out.println(s18 == s19);//s1 + s2 is evaluated at runtime, creates new object.

        String s20 = "Test";
        String s21 = s20.intern();
        System.out.println(s20 == s21);//Since s1 is already from the pool, intern() returns the same object.


        System.out.println(s20.hashCode());






    }
}
