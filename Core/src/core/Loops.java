package core;
import java.util.*;

public class Loops {

	List<Integer> list=new ArrayList<>();
	Loops(List<Integer> list){
		this.list=list;
	}
	void forLoop() {
		System.out.print("for loop:");
		for(int i=0;i<list.size();i++) {
			System.out.print(list.get(i)+" ");
		}
		System.out.println();
	}
	void whileLoop() {
		System.out.print("while loop:");
		int i=0;
		while(i<list.size()){
			System.out.print(list.get(i)+" ");
			i++;
		}
		System.out.println();
	}
	void if_else() {
		System.out.print("if-else:");
		if(list.size()>5)
		{
			System.out.println("thats a big list");
		}
		else
			System.out.println("thats a small list");
			
	}
	void switch_case(int choice) {
	    System.out.print("switch-case: ");
	    switch (choice) {
	        case 1:
	            System.out.println("You selected ONE");
	            break;

	        case 2:
	            System.out.println("You selected TWO");
	            break;

	        case 3:
	            System.out.println("You selected THREE");
	            break;

	        case 4:
	            System.out.println("You selected FOUR");
	            break;

	        default:
	            System.out.println("Invalid choice");
	    }
	}
	public static void main(String[] args) {
		List<Integer> list = Arrays.asList(10, 20, 30, 40, 50);
		Loops obj=new Loops(list);
		obj.forLoop();
		obj.whileLoop();
		obj.if_else();
		obj.switch_case(3);
	}

}