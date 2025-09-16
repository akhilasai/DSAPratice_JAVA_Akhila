package LambdaExpressions;

interface Addable{
    int addition(int a,int b);
}
class AddableImpl implements Addable{

    @Override
    public int addition(int a, int b) {
        return a+b;
    }
}
public class lambdaParameters {
    public static void main(String[] args) {
        Addable add = (a,b)-> (a+b);
        Addable add1 = Integer::sum; // using Method Reference
        int result = add.addition(2,6);
        System.out.println(result);
        int result1 = add1.addition(4,8);
        System.out.println(result1);
    }
}
