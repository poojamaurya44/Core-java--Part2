package com.blinkit.user;

	public class User {
		// Static Variables

	    static String company_name = "TCS";
	    static String company_location = "Gurugram";
	    static boolean is_company_active = true;

	 // Non-Static Variables

	    int employee_id = 4567;
	    String employee_name = "Pooja";
	    int age = 22;
	    char gender = 'F';
	    String designation = "Quality Assurance";
	    long mobile_number = 79878989891L;
	    float bonus = 5600.90f;
	    double monthly_salary = 30000.0;


	 //-----------------------Static Methods------------------------

	    public static void showCompanyName(String name) 
	    {
	        System.out.println(name);
	    }

	    public static void showCompanyLocation()
	    {
	        System.out.println(company_location);
	    }

	    private static void showDesignation(String designation) 
	    {
	        System.out.println(designation);
	    }

	    private static void showDesignation()
	    {
	        System.out.println("Manager");
	    }

	    static void salary(int salary)
	    {
	        System.out.println(salary);
	    }

	    static void salary() 
	    {
	        System.out.println(23000);
	    }

	    protected static void showAge(int age)
	    {
	        System.out.println(age);
	    }

	    protected static void showAge()
	    {
	        System.out.println(25);
	    }

	//---------------Non-Static Methods---------------------------

	    public void showCompanyType(String type)
	    {
	        System.out.println(type);
	    }

	    public void showCompanyType()
	    {
	        System.out.println("Product Base");
	    }

	    private void showEmployeeName(String name) 
	    {
	        System.out.println(name);
	    }

	    private void showEmployeeName()
	    {
	        System.out.println(employee_name);
	    }

	    void totalSalary(int salary) 
	    {
	        System.out.println(salary * 2);
	    }

	    void totalSalary() 
	    {
	        System.out.println(20000);
	    }

	    protected void showGender(char gender)
	    {
	        System.out.println(gender);
	    }

	    protected void showGender() 
	    {
	    	
	        System.out.println(gender);
	    }

	 //------------------------Main Method--------------------------
	    public static void main(String[] args)
	    {

	        User e = new User();

	   System.out.println("---- Non Static By Object Reference ----");

	        System.out.println(e.employee_id);
	        System.out.println(e.employee_name);
	        System.out.println(e.age);
	        System.out.println(e.gender);
	        System.out.println(e.designation);
	        System.out.println(e.bonus);
	        System.out.println(e.monthly_salary);
	        System.out.println(e.mobile_number);
	        e.showCompanyType("Service");
	        e.showCompanyType();
	        e.showEmployeeName("Yadav");
	        e.showEmployeeName();
	        e.totalSalary(12560);
	        e.totalSalary();
	        e.showGender('M');
	        e.showGender();

	   System.out.println("---- Static By Directly ----");

	        System.out.println(company_name);
	        System.out.println(company_location);
	        System.out.println(is_company_active);

	        showCompanyName("Wipro");
	        showCompanyLocation();
	        showDesignation("Manager");
	        showDesignation();
	        salary(22000);
	        salary();
	        showAge(25);
	        showAge();

	    System.out.println("---- Static By Class Name ----");

	        System.out.println(User.company_name);
	        System.out.println(User.company_location);
	        System.out.println(User.is_company_active);

	        User.showCompanyName("Infosys");
	        User.showCompanyLocation();
	        User.salary(30000);
	        User.salary();

	    System.out.println("---- Static By Object Reference ----");

	        System.out.println(e.company_name);
	        e.showCompanyLocation();
	        e.salary(40000);
	        e.showAge();
	    }


	    
	}

