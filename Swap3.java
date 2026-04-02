class Swap3
{
	
	public static void main(String[]args)
	{
		int a=10;
		int b=20;
		int c=30;
		System.out.println("Before swapping of a" + a);
	    System.out.println("Before swapping of b" + b); 
        System.out.println("Before swapping of c" + c); 
         a=a+b+c;
		 c=a-(b+c);
         b= a-(b+c);
		 a=a-(b+c);
		 System.out.println("After swapping of a" + a);
	    System.out.println("After  swapping of b" + b); 
        System.out.println("After swapping of c" + c); 
		 
		
	}
}