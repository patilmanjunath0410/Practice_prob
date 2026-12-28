class Cool
{
void add(){
System.out.println("add the number");
}
}
class Goolata extends Cool
{
void dispu()
	{
System.out.println("hello dispu");
}
}
class Testing4
{
public static void main(String [] args)
{
Cool c = new Goolata();
c.add();

Goolata g = (Goolata) c;
g.dispu();
g.add();
}
}
