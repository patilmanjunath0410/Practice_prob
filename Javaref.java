//coust--swiggy--del--resto
class Resto
{
	static void biryani(){
	System.out.println("Biryani");
	}
}
class Del
{
	static void biryani(Resto r3){
	 r3.biryani();
	}
}
class Swiggy
{
	static void needbiryani(Resto r2){
	   Del.biryani(r2);
	}
}	

//fact--dist--medplus--cou
class Medfact
{
	static void medician(){
	System.out.println("DOLo 655");
	}
}
class Dist
{
	static void med(Medfact m3){
	 m3.medician();
	}
}
class Medplus
{
	static void neemed(Medfact m2){
	   Dist.med(m2);
	}
}
//Elec--import--phone shop-- coust
class Elecfact
{
	static void phone(){
	System.out.println("i-phone");
	}
}
class Import
{
	static void phone(Elecfact e3){
	 e3.phone();
	}
}
class Mobshop
{
	static void neephone(Elecfact e2){
	   Import.phone(e2);
	}
}

//Autom--dealer--Showeoom--cous
class Automative
{
	static void car(){
	System.out.println("Lam");
	}
}
class Deal
{
	static void car(Automative a3){
	 a3.car();
	}
}
class Showroom
{
	static void needcar(Automative a2){
	   Deal.car(a2);
	}
}
//Clothfact--deal--store--cous
class Clothfact
{
	static void cloth(){
	System.out.println("shirt");
	}
}
class Deall
{
	static void need(Clothfact c3){
	 c3.cloth();
	}
}
class Store
{
	static void needcloth(Clothfact c2){
	   Deall.need(c2);
	}
}
//Furniture--Suplier--Showroom--cous
class Furniture
{
	static void chair(){
	System.out.println("Chair");
	}
}
class Suplier
{
	static void need(Furniture f3){
	 f3.chair();
	}
}
class Showroomm
{
	static void needchair(Furniture f2){
	   Suplier.need(f2);
	}
}
//Bprod--dist--saloon--cous
class Bprod
{
	static void lipbalm(){
	System.out.println("Balm");
	}
}
class Distt
{
	static void need(Bprod b3){
	 b3.lipbalm();
	}
}
class Saloon
{
	static void needbalm(Bprod b2){
	   Distt.need(b2);
	}
}
//farmer--Market--shop--buy
class Farmer
{
	static void veg(){
	System.out.println("Beet");
	}
}
class Market
{
	static void need(Farmer z3){
	 z3.veg();
	}
}
class Shopp
{
	static void needveg(Farmer z2){
	   Market.need(z2);
	}
}
//Toyfact--dist--shop--parents
class Toyfact
{
	static void toys(){
	System.out.println("Baby doll");
	}
}
class Dis
{
	static void need(Toyfact t3){
	 t3.toys();
	}
}
class Showroommm
{
	static void needtoy(Toyfact t2){
	   Dis.need(t2);
	}
}
//Bev---Bottler--Supermaket--buy
class Bev
{
	static void soda(){
	System.out.println("Limbu soda");
	}
}
class Bottler
{
	static void need(Bev n3){
	 n3.soda();
	}
}
class Supermarket
{
	static void needSoda(Bev n2){
	   Bottler.need(n2);
	}
}

class Javaref
{
	public static void main(String[] args){
		Resto r1 = new Resto();
		Swiggy.needbiryani(r1);
		Medfact m1 = new Medfact();
		Medplus.neemed(m1);
		Elecfact e1 = new Elecfact();
		Mobshop.neephone(e1);
		Automative a1 = new Automative();
		Showroom.needcar(a1);
		Clothfact c1 = new Clothfact();
		Store.needcloth(c1);
		Furniture f1 = new Furniture();
		Showroomm.needchair(f1);
		Bprod b1 = new Bprod();
		Saloon.needbalm(b1);
		Farmer z1 = new Farmer();
		Shopp.needveg(z1);
		Toyfact t1 = new Toyfact();
		Showroommm.needtoy(t1);
		Bev n1 = new Bev();
		Supermarket.needSoda(n1);
	}

}