//single------------------
class Sample1
{ 
	int c=12;
}
class Demo1 extends Sample1
{
	void test(){
		System.out.println("------Tester----");
	}
}
//multi--------------------
class Sample2
{ 
	int y=11;
}
class Demo2 extends Sample2
{
	void cool(){
		System.out.println("------Coool----");
	}
}
class Tester2 extends Demo2
{
	int x=32;
}
//Hierarchical -------------------------
class Sample3
{ 
	int a=142;
}
class Demo3 extends Sample3
{
	void test(){
		System.out.println("------Testttttt----");
	}
}
class Tester3 extends Sample3
{
	void po(){
		System.out.println("-------poooo----");
	}
}
//hybrid level in
class Sample5
{ 
	int x=1332;
}
class Demo5 extends Sample5
{
	int y = 10000;
}
class Tester5 extends Demo5
{
	void disp(){
		System.out.println("-------disp----");
	}
}
class Cool extends Sample5
{
	int z = 10;
}
class Inheritence
{
	public static void main(String[] args){
		System.out.println("Single level In");
		Demo1 d1 = new Demo1();
		d1.test();
		System.out.println(d1.c);
		System.out.println("Multi level In");
		Tester2 t1 = new Tester2();
		t1.cool();
		System.out.println(t1.x);
		System.out.println(t1.y);
		System.out.println("Hierachical level In");
		Tester3 m1 = new Tester3();
		m1.po();
		System.out.println(m1.a);
		Demo3 d3 = new Demo3();
		d3.test();
		System.out.println(d3.a);
		System.out.println("Hybrid level In");
		Tester5 t5 = new Tester5();
		t5.disp();
		System.out.println(t5.y);
		System.out.println(t5.x);
		Cool c5 = new Cool();
		System.out.println(c5.z);
		System.out.println(c5.x);
		
	}
}