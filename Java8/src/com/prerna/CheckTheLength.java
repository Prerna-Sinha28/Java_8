package com.prerna;

import java.util.function.Predicate;

//public class CheckTheLength implements Predicate<String>{
//	public boolean test(String t) {
//		if(t.length()>7) {
//			return true;
//		}else {
//			return false;
//		}
//	}
//public static void main(String[] args) {
//	Predicate<String>p=new CheckTheLength();
//	System.out.println(p.test("Prernna"));
//	System.out.println(p.test("PrernaSinha"));
//}
//}
// BY USING LAMBDA EXPRESSION
public class CheckTheLength{
	public static void main(String[] args) {
		Predicate<String> p=t->t.length()>7;
		System.out.println(p.test("Prerna"));
		System.out.println(p.test("PrernaSinha"));
	}
}