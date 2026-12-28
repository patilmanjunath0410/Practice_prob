class Mul
{
	static void multi(int a){
		System.out.println(a*a);
	}
	static void multi(int a, int b){
		System.out.println(a*b);
	}
	static void multi(int a,int b, int c){
		System.out.println(a*b*c);
	}
}
class Add
{
	static void addition(int a){
		System.out.println(a*a);
	}
	static void addition(int a, int b){
		System.out.println(a*b);
	}
	static void addition(int a,int b, int c){
		System.out.println(a*b*c);
	}
}
class Div
{
	static void divi(int a){
		System.out.println(a/a);
	}
	static void divi(int a, int b){
		System.out.println(a/b);
	}
	static void divi(int a,int b, int c){
		System.out.println(a/b/c);7
	}
}
class Sub
{
	 void sub(int a){
		System.out.println(a-a);
	}
	 void sub(int a, int b){
		System.out.println(a-b);
	}
	 void sub(int a,int b, int c){
		System.out.println(a-b-c);
	}
}
class Mod
{
	 void mod(int a){
		System.out.println(a%a);
	}
	 void mod(int a, int b){
		System.out.println(a%b);
	}
	 void mod(int a,int b, int c){
		System.out.println(a%b%c);
	}
}
class Demo
{
	void print(int a , String b){
		System.out.println("number i"+a+"name is " +b);
	}
	void print(int a , int b){
		System.out.println("number i"+a+"num is " +b);
	}
	
}
class Methodover
{
	public static void main(String[] args){
		System.out.println("Static to static");
		System.out.println("MUl-------");
		Mul.multi(2);
		Mul.multi(2,3);
		Mul.multi(2,3,4);
		System.out.println("Addition-------");
		Add.addition(2);
		Add.addition(2,3);
		Add.addition(2,3,4);
		System.out.println("Division-------");
		Div.divi(2);
		Div.divi(2,3);
		Div.divi(2,3,4);	
		System.out.println("non static to static");
        System.out.println("Sub-------");
		Sub s1 = new Sub();
		s1.sub(10);
		s1.sub(10,12);
		s1.sub(19,12);
		System.out.println("MOd-------");
		Mod m1 = new Mod();
		m1.mod(10);
		m1.mod(10,20);
		m1.mod(10,40,29);
		System.out.println("Print-------");
		Demo d1 = new Demo();
		d1.print(10,"manju");
		d1.print(10,20);
	}
}