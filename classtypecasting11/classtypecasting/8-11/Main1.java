class Tester1
{
int x=10;
void disp()
{
System.out.println("disp");
}
}
class Huliyacha extends Tester1
{
void ho()
{
System.out.println("ho");
}
}
class Main1
{
public static void main(String args[])
{
Tester1 t1=new Huliyacha();
System.out.println(t1.x);
t1.disp();
Huliyacha h1 = (Huliyacha)t1;
h1.ho();
h1.disp();
System.out.println(h1.x);
}
}