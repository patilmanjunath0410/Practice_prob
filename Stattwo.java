class Square{
	public static void square(float a){
	   System.out.println(a*a);
	}
	public static void rectAngle(float width,float height){
	    System.out.println(width*height);
	}	
}
class Stattwo
{
	
	public static void main(String[] args){
		Square.square(2.4f);
		Square.rectAngle(2.4f, 4.3f);
	}
}