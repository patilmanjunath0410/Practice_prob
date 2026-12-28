class Bank
{
	void depo(){
		System.out.println("using slips");
	}
}
class Bank2 extends Bank
{
	void depo(){
		System.out.println("using UPI");
	}
}
//2
class Animal
{
	void dog(){
		System.out.println("Normal Dog");
	}
}
class Animal2 extends Animal
{
	void dog(){
		System.out.println("Hybrid dog");
	}
}
//3
class Swiggy
{
	void del(){
		System.out.println("No Track");
	}
}
class Swiggy2 extends Swiggy
{
	void del(){
		System.out.println("We can trac");
	}
}
//4
class Atm
{
	void noti(){
		System.out.println("bill");
	}
}
class Atm2 extends Atm
{
	void noti(){
		System.out.println("Bill and MSg");
	}
}
//5
class Lib
{
	void bookser(){
		System.out.println("Physical search");
	}
}
class Lib2 extends Lib
{
	void bookser(){
		System.out.println("Physical and online search");
	}
}
class Methoveri
{
	public static void main(String[] args){
	Bank2 b2 = new Bank2();
	b2.depo();
	Animal2 a2 = new Animal2();
	a2.dog();
	Swiggy2 s2 = new Swiggy2();
	s2.del();
	Atm2 a1 = new Atm2();
	a1.noti();
	Lib2 l2 = new Lib2();
	l2.bookser();
	}
}