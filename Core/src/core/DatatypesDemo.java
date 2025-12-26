package core;

public class DatatypesDemo {
	 byte b;
	    short s;
	    int i;
	    long l;
	    float f;
	    double d;
	    char c;
	    boolean bool;

	    public DatatypesDemo(byte b, short s, int i, long l, float f, double d, char c, boolean bool) {
	        this.b = b;
	        this.s = s;
	        this.i = i;
	        this.l = l;
	        this.f = f;
	        this.d = d;
	        this.c = c;
	        this.bool = bool;
	    }

	    public void display() {
	        System.out.println("byte: " + b);
	        System.out.println("short: " + s);
	        System.out.println("int: " + i);
	        System.out.println("long: " + l);
	        System.out.println("float: " + f);
	        System.out.println("double: " + d);
	        System.out.println("char: " + c);
	        System.out.println("boolean: " + bool);
	    }

	    public static void main(String[] args) {
	        DatatypesDemo obj = new DatatypesDemo((byte) 10, (short) 200, 3000, 40000L, 5.5f, 6.789, 'A', true);

	        obj.display();
	    }
	}
