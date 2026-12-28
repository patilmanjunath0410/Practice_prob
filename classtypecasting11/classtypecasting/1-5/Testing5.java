class demo1
{
double z = 9.8;
}
class Dumtaka extends demo1
{
int x = 10;
}
class Testing5
{
public static void main(String [] args)
{
demo1 d = new Dumtaka();
System.out.println(d.z);

Dumtaka d2 = (Dumtaka) d;
System.out.println(d2.z);
System.out.println(d2.x);

}
}
