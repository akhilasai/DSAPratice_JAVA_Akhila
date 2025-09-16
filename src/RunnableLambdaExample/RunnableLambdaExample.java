package RunnableLambdaExample;

class ThreadDemo implements Runnable{

    @Override
    public void run(){
        System.out.println("Run Method called ...");
    }
}
public class RunnableLambdaExample {
    public static void main(String[] args) {

        Thread thread = new Thread(new ThreadDemo());
        thread.start();

        Runnable runnable = () ->System.out.println("Run Method Called using lambda Expression");


        Thread threadlambda = new Thread(runnable);
        Thread threadlambda1 = new Thread(() ->System.out.println("Run Method Called using lambda Expression"));
        threadlambda.start();
        threadlambda1.start();
    }

}
