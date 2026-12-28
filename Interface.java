//1
interface Sample1
{
	void disp();
	void test();
}
class Demo1 implements Sample1
{
	public void disp(){
		System.out.println("Hello");
	}
	public void test(){
		System.out.println("Hiiiiiiiii");
	}
}

//2
interface Sample2
{
	void disp();
	void test();
}
abstract class Demo2 implements Sample2
{
	public void disp(){
		System.out.println("HelloHHHHHHHHHHHH");
	}
	//void test()
}
class Tester2 extends Demo2
{
	public void test(){
		System.out.println("HelloHHHHHnbyygygygyygygyyHHHH");
	}
}

//3
interface Nike
{
	void shoes();
}
interface Puma extends Nike
{
	void bags();
}
class Rajout implements Puma
{
	public void shoes(){
		System.out.println("shoesssssssssssa");
	}
	public void bags(){
		System.out.println("bagssssss");
	}
}
class Interface
{
	public static void main(String[] args){
		Demo1 d1 = new Demo1();
		d1.disp();
		d1.test();
		Tester2 t1 = new Tester2();
		t1.disp();
		t1.test();
		Rajout r1 = new Rajout();
		r1.shoes();
		r1.bags();
	}
}