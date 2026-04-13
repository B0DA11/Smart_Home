public class Main
{
	public static void main(String[] args) {

    Smartphone p1=new Smartphone("Samsung",25000,"Android");
    Tablet t1=new Tablet("Samsung",15000,10.5);
    Smartwatch w1=new Smartwatch("xiaomi",10000,true);
    SmartTV tv1=new SmartTV("Samsung",35000,1080);
    System.out.println("Number of Devices = "+Device.count);
	}
}
