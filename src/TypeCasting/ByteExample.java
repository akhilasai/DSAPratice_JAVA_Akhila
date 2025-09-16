package TypeCasting;

public class ByteExample {
    public static void main(String[] args) {
        byte b1 = (byte) 150;
        System.out.println(b1);

        int num =65;
        char c=(char)num;
        System.out.println(c);

        short s=(short)num;
        System.out.println(s);

        //operations on data
        // (byte,short,int,char) + (byte,short,int,char) =>int
        // (byte,short,int,long,char ) + long=>long
        // (byte,short,int,long,float,char) + float=>float
        // (byte,short,int,long,float,double,char ) + double=>double

        byte a=34;
        byte b=45;
        int sum=a+b;
        System.out.println(sum);

        char c1 = 'a';
        int d=10;
        System.out.println(c1+d);



    }
}
