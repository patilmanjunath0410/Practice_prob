class cool2
{
void disp()
{
System.out.println("disp");
}
}
class Dinga extends cool2
{
int x=10;
void tata()
{
System.out.println("tata");
}
}
class Main2
{
public static void main(String args[])
{
cool2 c1 = new Dinga();
c1.disp();
Dinga d1= (Dinga) c1;
System.out.println(d1.x);
d1.tata();
d1.disp();
}
}
