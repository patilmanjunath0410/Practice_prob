//method with para
class Square{
	 void square(float a){
		float area= a*a;
	   System.out.println(area);
	}
}
class Rect
{
	 void rectAngle(float width,float height){
		float area= width*height;
	    System.out.println(area);
	}	
}
class Paral
{
	 void parallelogram(float base,float Vheight){
		float area= base*Vheight;
	     System.out.println(area);
	}
}
class Trap
{
	 void trapezoid(int a, int b,float Vheight){
			float area= 0.5f*(a+b)*Vheight;
	    System.out.println(area);
	}
}
class Circle
{
	 void circle(float r){
		float pi=3.247f;
		float area= pi*(r*r);
	    System.out.println(area);
	}
}
class Eclips
{
	public static void eclips(float a,float b){
		float pi=3.147f;
		float area= pi*a*b;
	     System.out.println(area);
	}
}
class Sector
{
	 void sector(float r,float theeta){
		float area= 0.5f*(r*r)*theeta;
	    System.out.println(area);
	}
}
class Tra
{
	 void triAngle(float base,float height){
		float area= 0.5f*base*height;
	    System.out.println(area);
	}
}
class Sec
{
	 void sector(float r,float theeta){
		float area= 0.5f*(r*r)*theeta;
	     System.out.println(area);
	}
}
// without para
class Ssquare{
	 void square(){
		float a=3.4f;
		float area= a*a;
	   System.out.println(area);
	}
}
class Rrect
{
	 void rectAngle(){
		float width=3.3f;
		float height=4f;
		float area= width*height;
	    System.out.println(area);
	}	
}
class Pparal
{
	 void parallelogram(){
		float base=4f;
		float Vheight=4.3f;
		float area= base*Vheight;
	     System.out.println(area);
	}
}
class Ttrap
{
	 void trapezoid(){
		int a =3;
		int b=6;
		float Vheight=3.2f;
			float area= 0.5f*(a+b)*Vheight;
	    System.out.println(area);
	}
}
class Ccircle
{
	 void circle(){
		float pi=6.5f;
		float r=2.2f;
		float area= pi*(r*r);
	    System.out.println(area);
	}
}
class Eeclips
{
	public static void eclips(){
		float pi=3.147f;
		float a=4f;
		float b=5.4f;
		float area= pi*a*b;
	     System.out.println(area);
	}
}
class Ssector
{
	 void sector(){
		float r=4f;
		float theeta=30f;
		float area= 0.5f*(r*r)*theeta;
	    System.out.println(area);
	}
}
class Ttra
{
	public static void triAngle(){
		float base=2f;
		float height =3.2f;
		float area= 0.5f*base*height;
	    System.out.println(area);
	}
}
class Ssec
{
	 void sector(){
		float r=2f;
		float theeta=3.2f;
		float area= 0.5f*(r*r)*theeta;
	     System.out.println(area);
	}
}
//with return type
class Refclass
{
	public static void main(String[] args){
		Square sc= new Square();
		sc.square(2.3f);
		Rect s1= new Rect();
		s1.rectAngle(2f,5.4f);
		Paral s2 = new Paral();
		s2.parallelogram(3f,6f);
		Trap s3 =new Trap();
		s3.trapezoid(2,3,3.2f);
		Circle s4 = new Circle();
		s4.circle(2f);
		Eclips s5 = new Eclips();
		s5.eclips(2.3f,30f);
		Tra s6= new Tra();
		s6.triAngle(3.4f,4f);
		Sec s7 = new Sec();
		s7.sector(4.3f,40f);
		System.out.println("-----------------------------------------------");
		
		Ssquare m1 = new Ssquare();
		m1.square();
		Rrect m2 = new Rrect();
		m2.rectAngle();
		Pparal m3 = new Pparal();
		m3.parallelogram();
		Ttrap m4 = new Ttrap();
		m4.trapezoid();
		Ccircle m5 = new Ccircle();
		m5.circle();
		Eeclips m6 = new Eeclips();
		m6.eclips();
		Ttra m7 = new Ttra();
		m7.triAngle();
		Ssec m8 = new Ssec();
		m8.sector();
		
	}
}