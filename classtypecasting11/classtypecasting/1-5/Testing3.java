class Tester
{
int r = 10;
}
class Tista extends Tester
{
void uliya()
	{
System.out.println("hello uliya");
}
}
class Testing3
{
public static void main(String [] args)
{
Tester t = new Tista();
System.out.println(t.r);

Tista t1 = (Tista) t;
System.out.println(t1.r);
t1.uliya();
}
}
