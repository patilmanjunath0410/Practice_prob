class Atm
{
	private int amt;
	
	public void setamt(int amt){
		this.amt=amt;
	}
	public int getamt(){
		return amt;
	}
}
//2
class Instalog
{
	private String pwd;
	
	public void setpwd(String pwd){
		this.pwd = pwd;
	}
	public String getpwd(){
		return pwd;
	}
}
//3
class Auth
{
	private String code;
	
	public void setcode(String code){
		this.code = code;
	}
	public String getcode(){
		return code;
	}
}
//4
class Jwt
{
	private String token;
	
	public void setcode(String token){
		this.token = token;
	}
	public String getcode(){
		return token;
	}
}
//5
class Debit
{
	private int pin;
	
	public void setpin(int pin){
		this.pin=pin;
	}
	public int getpin(){
		return pin;
	}
}
//6
class Email
{
	private String authcode;
	
	public void setcode(String authcode){
		this.authcode = authcode;
	}
	public String getcode(){
		return authcode;
	}
}
//7
class Whatsapplock
{
	private int pincode;
	
	public void setpin(int pincode){
		this.pincode=pincode;
	}
	public int getpin(){
		return pincode;
	}
}
class Encapsulation
{
	public static void main(String[] args){
		Atm a1 = new Atm();
		a1.setamt(10000);
		System.out.println(a1.getamt());
		Instalog i1 = new Instalog();
		i1.setpwd("123h2g23");
		System.out.println(i1.getpwd());
		Auth a2 = new Auth();
		a2.setcode("12hg23gye");
		System.out.println(a2.getcode());
		Jwt j1 = new Jwt();
		j1.setcode("12hg23gyeuhhuyd7qyduqdy7w983i8ywgd72yed82");
		System.out.println(j1.getcode());
		Debit d1 = new Debit();
		d1.setpin(1354);
		System.out.println(d1.getpin());
		Email e1 = new Email();
		e1.setcode("12hg23gye");
		System.out.println(e1.getcode());
		Whatsapplock w5 = new Whatsapplock();
		w5.setpin(1354);
		System.out.println(w5.getpin());

	}
}