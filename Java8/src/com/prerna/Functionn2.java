package com.prerna;

import java.util.function.Function;

//public class Functionn2 implements Function<String,Integer>{
//	public Integer apply(String t) {	
//		return t.length();
//	}
//public static void main(String[] args) {
//	Function<String,Integer>f1=new Functionn2();
//	String []s={"Prerna","Arpana","Rishabh"};
//	for(String ss:s) {
//	System.out.println(f1.apply(ss));	
//}
//}
//}
public class Functionn2{
	public static void main(String[] args) {
		String s="Hii My Name is Prerna Sinha";
		Function<String,String>f1=i->i.replaceAll(" ", "");
		System.out.println(f1.apply(s));
		Function<String,Integer>f2=i->i.length()-i.replaceAll(" ", "").length();
		System.out.println(f2.apply(s));		
	}
}