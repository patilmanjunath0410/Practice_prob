class Sample
{
void disp()
	{
	System.out.println("hello disp");
	}
}
class Ampules extends Sample
{
void tata()
	{
System.out.println("hello tata");
}
}
class Testing2
{
public static void main(String [] args)
{
Sample s = new Ampules();
s.disp();

Ampules a = (Ampules) s;
a.disp();
a.tata();
}
}
