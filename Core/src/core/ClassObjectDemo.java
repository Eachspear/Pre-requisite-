package core;

public class ClassObjectDemo {
	 int Length;
	 int Breadth;
	ClassObjectDemo(int Length,int Breadth){
		this.Length=Length;
		this.Breadth=Breadth;
	}
	public ClassObjectDemo() {
		this.Length=1;
		this.Breadth=1;
	}
	public int area(){
		return Length*Breadth;
	}
	public int perimeter() {
		return Length+Breadth;
	}
	
}
