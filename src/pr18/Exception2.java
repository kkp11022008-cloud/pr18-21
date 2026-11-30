package pr18;

import java.util.Scanner;
public class Exception2 {
    public void exceptionDemo() {
        Scanner myScanner = new Scanner( System.in);
        System.out.print( "Enter an integer ");
        String intString = myScanner.next();
        try {
            int i = Integer.parseInt(intString);
            System.out.println( 2/i );
        }
        catch (Exception e){
            System.out.println("Ошибка");
        }
//        catch (NumberFormatException e){
//            System.out.println("Введено не целое число");
//        }
//        catch (ArithmeticException e){
//            System.out.println("Деление на 0 невозможно");
//        }
        finally {
            System.out.println("Программа завершена");
        }
    }
    public static void main(String[] args) {
        Exception2 example = new Exception2();
        example.exceptionDemo();
    }
}