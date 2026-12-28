class Square{
	void square(){
		float a=3.4f;
		float area= a*a;
	   System.out.println(area);
	}
}
class Rect
{
	void rectAngle(){
		float width=3.3f;
		float height=4f;
		float area= width*height;
	    System.out.println(area);
	}	
}
class Paral
{
	 void parallelogram(){
		float base=4f;
		float Vheight=4.3f;
		float area= base*Vheight;
	     System.out.println(area);
	}
}
class Trap
{
	 void trapezoid(){
		int a =3;
		int b=6;
		float Vheight=3.2f;
			float area= 0.5f*(a+b)*Vheight;
	    System.out.println(area);
	}
}
class Circle
{
	public static void circle(){
		float pi=6.5f;
		float r=2.2f;
		float area= pi*(r*r);
	    System.out.println(area);
	}
}
class Eclips
{
	 void eclips(){
		float pi=3.147f;
		float a=4f;
		float b=5.4f;
		float area= pi*a*b;
	     System.out.println(area);
	}
}
class Sector
{
	 void sector(){
		float r=4f;
		float theeta=30f;
		float area= 0.5f*(r*r)*theeta;
	    System.out.println(area);
	}
}
class Tra
{
	void triAngle(){
		float base=2f;
		float height =3.2f;
		float area= 0.5f*base*height;
	    System.out.println(area);
	}
}
class Sec
{
	 void sector(){
		float r=2f;
		float theeta=3.2f;
		float area= 0.5f*(r*r)*theeta;
	     System.out.println(area);
	}
}
class Refprog
{
	public static void main(String[] args){
	Square s1 =	new	Square();
		s1.square();
	Rect s2 =	new	Rect();
		s2.rectAngle();
	Paral s3 =	new	Paral();
		s3.parallelogram();
	Trap s4  =	new	Trap();
		s4.trapezoid();
	Circle s5 =	new	Circle();
		s5.circle();
	Eclips s6 =	new	Eclips();
		s6.eclips();
	Tra s7 =	new	Tra();
		s7.triAngle();
	Sec s8	=new	Sec();
		s8.sector();
		
	}
}