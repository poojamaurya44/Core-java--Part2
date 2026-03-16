package com.amazon.user;

public class User {


	    //5 Non-Static Variables (Instance Variables)
	public int a = 10;
	public  int b = 20;
	public   int c = 30;
	   public String name = "Pooja";
	   public  double salary = 50000.50;

	    //5 Static Variables (Class Variables)
	   public static int x = 100;
	   public static int y = 200;
	    public static String company = "TCS";
	    public static double pi = 3.14;
	    public static boolean status = true;

	    //5 Non-Static Methods
	    void method1() {
	        System.out.println("Method1: a = " + a);
	    }

	    void method2() {
	        System.out.println("Method2: name = " + name);
	    }

	    void method3() {
	        System.out.println("Method3: salary = " + salary);
	    }

	    void method4() {
	        System.out.println("Method4: b + c = " + (b + c));
	    }

	    void method5() {
	        System.out.println("Method5: All instance values = " + a + " " + b + " " + c);
	    }

	    //5 Static Methods
	    static void staticMethod1() {
	        System.out.println("StaticMethod1: x = " + x);
	    }

	    static void staticMethod2() {
	        System.out.println("StaticMethod2: company = " + company);
	    }

	    static void staticMethod3() {
	        System.out.println("StaticMethod3: pi = " + pi);
	    }

	    static void staticMethod4() {
	        System.out.println("StaticMethod4: y = " + y);
	    }

	    static void staticMethod5() {
	        System.out.println("StaticMethod5: status = " + status);
	    }

	    public static void main(String[] args) {

	        // Object creation
	    	User obj = new User();

	        // Calling Non-Static Methods
	        obj.method1();
	        obj.method2();
	        obj.method3();
	        obj.method4();
	        obj.method5();

	        System.out.println("------------------");

	        // Calling Static Methods
	        staticMethod1();
	        staticMethod2();
	        staticMethod3();
	        staticMethod4();
	        staticMethod5();
	    }
	}
