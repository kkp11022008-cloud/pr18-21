package pr18;

public class Exception1 {
    public void exceptionDemo() {
        try{
            System.out.println( 2 / 0 );
        }
        catch (ArithmeticException e){
            System.out.println("Нельзя делить на 0");
        }
    }
    public static void main(String[] args) {
        Exception1 example = new Exception1();
        example.exceptionDemo();
    }
}