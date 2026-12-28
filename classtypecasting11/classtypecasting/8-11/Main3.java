class Tester3
{
int r=10;
void disp()
{
System.out.println("disp");
}
}
class Tista extends Tester3
{
void Ulliya()
{
System.out.println("ulliya");
}
}
class Main3
{
public static void main(String args[])
{
Tester3 t1 = new Tista();
t1.disp();
System.out.println(t1.r);
Tista u1= (Tista) t1;
u1.Ulliya();
u1.disp();
System.out.println(u1.r);



}
}
