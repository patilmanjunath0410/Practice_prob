abstract class Sample2
{
	abstract void disp();
	abstract void test();
}
class Demo2 extends Sample2
{
	void disp(){
		System.out.println("hello");
	}
	void test(){
		System.out.println("hiiiiii");
	}
}
//
abstract class Sample3
{
	abstract void disp();
	abstract void test();
}
abstract class Demo3 extends Sample3
{
	void disp(){
		System.out.println("hello");
	}
	
}
class Cool3 extends Demo3
{
	void test(){
		System.out.println("hiiiiii");
	}
}
class Abstractexa
{
	public static void main(String[] args){
		Demo2 d1 = new Demo2();
		d1.disp();
		d1.test();
		Cool3 c1 = new Cool3();
		c1.disp();
		c1.test();
	}
}