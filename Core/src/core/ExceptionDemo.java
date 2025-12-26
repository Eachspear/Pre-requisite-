package core;
import java.util.*;
class AgeNotValidException extends Exception{
	AgeNotValidException(String message){
		super(message);
	}
}

public class ExceptionDemo {
	static void checkAge(int age) throws AgeNotValidException{
		if(age<18) {
			throw new AgeNotValidException("Age must be 18 or above ");
		}
		else
			System.out.println("Age is Valid");
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int age=sc.nextInt();
		try {
		checkAge(age);
		 System.out.print("Enter a number to divide 100 by: ");
         int num = sc.nextInt();
         int result = 100 / num;
         System.out.println("Result: " + result);
		
		}catch(AgeNotValidException e) {
			System.out.println("Custom exception caught: "+e.getMessage());
		}catch (ArithmeticException e) {
            System.out.println("Arithmetic Exception Caught: Division by zero.");
        }
        catch (Exception e) {
            System.out.println("General Exception Caught.");
        }finally {
        	System.out.println("this block always runs");
        	
        }
        System.out.println("Program continues after exception handling.");
		
		
	}

}
