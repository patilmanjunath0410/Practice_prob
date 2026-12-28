class cool3
{
void add()
{
System.out.println("add");
}
}
class Goolata extends cool3
{
int r=10;
void disp()
{
System.out.println("disp");
}}
class Main4{
public static void main(String args[])
{
cool3 c1 = new Goolata();
c1.add();
Goolata g1 = (Goolata)c1;
g1.add();
System.out.println(g1.r);
g1.disp();
}
}