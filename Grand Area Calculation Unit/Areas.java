import java.util.Scanner;


class Areas{
	
	static float PI = 3.147F;	
	static Scanner scan = new Scanner(System.in);
	
	public static void areaOfSquare()
	{
		IO.print("Enter The Side Of Square: ");
		float side = scan.nextFloat();

		IO.println("Area Of Square Is: " + (side*side));
	}
	
	public static void areaOfRectangle()
	{
		IO.print("Enter The Length Of Rectange: ");
		float length = scan.nextFloat();
		
		IO.print("\nEnter The Bredth Of Rectange: ");
		float bredth = scan.nextFloat();
		IO.println("Area Of Rectangle Is: " + (length*bredth));
		
	}
	
	public static void areaOfCircle()
	{
		IO.print("Enter Radius: ");
		float radius = scan.nextFloat();
		
		IO.println("Area Of Circle Is: " + (PI*radius*radius));
		
	}
	public static void areaOfParallelogram()
	{
		IO.print("Enter Base: ");
		float base = scan.nextFloat();
		
		IO.println("Enter Height: ");
		float height = scan.nextFloat();
		
		IO.println("Are Of Parallelogram : " + (base*height));
		
	}
	
	public static void areaOfTriangle()
	{
		IO.print("Enter Base: ");
		float base = scan.nextFloat();
		
		IO.println("Enter Height: ");
		float height = scan.nextFloat();
		
		float ans = 0.5F * base * height;
		IO.println("Area OF Traingle Is " + ans);
		
	}
	
	public static void main(String[] args)
	{
		IO.println("Select The Shape You Wanna Get Area Of:");
		IO.println("\t1.Rectangle");
		IO.println("\t2.Square");
		IO.println("\t3.Circle");
		IO.println("\t4.Triangle");
		IO.println("\t5.Parallelogram");
		IO.print("Enter The Choice:");
		IO.println();
		int choice = scan.nextInt();
		
		switch(choice)
		{
			case 1:
			
				areaOfRectangle();
			
				break;
			
			case 2:
			
				areaOfSquare();
				
				break;
				
			case 3:
			
				areaOfCircle();
			
				break;
				
			case 4:
			
				areaOfTriangle();
			
				break;
				
			case 5:
			
				areaOfParallelogram();
			
				break;
		}
		
	}
}