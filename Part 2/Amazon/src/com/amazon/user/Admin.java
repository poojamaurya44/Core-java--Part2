package com.amazon.user;

public class Admin {

	public static void main(String[] args) {
		System.out.println(User.company);
		System.out.println(User.status);
		System.out.println(User.pi);
		System.out.println(User.x);
		System.out.println(User.y);
		
        User u = new User();
		System.out.println(u.name);
		System.out.println(u.salary);
		System.out.println(u.a);
		System.out.println(u.b);
	}
}
