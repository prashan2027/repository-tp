package day2;

import java.util.function.BiFunction;
import java.util.function.BiPredicate;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class FucntionalInterfaceDemo {
	public static void print(Object obj) {
		System.err.println(obj);
	}
	
	public static void main(String[] args) {
		
		Consumer<String> c=(s)->System.out.println(s);
		c.accept("prashant");
		
		Consumer<String> c2= System.out::println;
		c2.accept("hello");
		c2.accept("world");
		c2.accept("of java");
		
		Consumer<String> c3=FucntionalInterfaceDemo::print;
		c3.accept("done");
		
		Supplier<String> s=()->"virat";
		System.out.println(s.get());
		
		Supplier<Double> sd=()->Math.random();
		System.err.println(sd.get());
		
		Predicate<Integer> p=(num)->num*2==0;
		p.test(0);
		
		BiPredicate<Integer,String> bp=(key,value)->{
			return true;
		};
		bp.test(null, null);
		
		Function<Integer,Integer> f=(num1)->num1*num1;
		System.err.println(f.apply(7));
		
		BiFunction<Integer,Integer,Integer> bf=(num1,num2)->num1*num2;
		
		System.err.println(bf.apply(2,6));
	}

}
