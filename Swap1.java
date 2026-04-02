class Swap1
{

public static void main(String []args)
{
        int a=10;
		int b=20;
	
	System.out.println("Before swapping of a" + a);
	System.out.println("Before swapping of b" + b);
	 a=a+b;
	 b=a-b;
	 a=a-b;
	 System.out.println("After swapping of a" + a);
	System.out.println("Afterswapping of b" + b);
	
}
}
