package core;
import java.util.*;
public class ArrayDemo {

	int arr[];
	Scanner sc=new Scanner(System.in);
	ArrayDemo(int size){
		arr=new int[size];
	}
	void insert() {
		System.out.println("Please enter the elements");
		for(int i=0;i<arr.length;i++) {
			arr[i]=sc.nextInt();
		}
	}
	void print() {
		System.out.print("array:");
		for(int i=0;i<arr.length;i++) {
			System.out.print(arr[i]+" ");
		}
		System.out.println();

	}
	void smallest() {
		int min=Integer.MAX_VALUE;
		for(int i=0;i<arr.length;i++) {
			min=Math.min(min, arr[i]);
		}
		System.out.println("min:"+min);
	}
	public static void main(String[] args) {
		ArrayDemo obj=new ArrayDemo(5);
		obj.insert();
		obj.print();
		obj.smallest();
	}

}
