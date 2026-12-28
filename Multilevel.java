//multi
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
class Tester2
{
	int x=32;
}

class Multilevel
{
	public static void main(String[] args){
		Tester2 m1 = new Tester2();
		m1.cool();
		System.out.println(m1.x);
		System.out.println(m1.y);
		
	}
}