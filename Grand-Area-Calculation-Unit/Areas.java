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

    public static void areaOfEquilateralTraingle()
    {
        IO.print("Enter A: ");
		float a = scan.nextFloat();

		float ans = (1.732F / 4) * a * a;
		IO.println("Area Of Equilateral Triangle Is : " + ans);
    }

    public static void areaOfRhombus()
    {
        IO.print("Enter Diagnol-1: ");
        float diagnol1 = scan.nextFloat();

        IO.print("Enter Diagnol-2: ");
        float diagnol2 = scan.nextFloat();

        float ans = 0.5F * diagnol1 * diagnol2;
        IO.println("Area Of Rhombus Is : " + ans);
    }

	public static void areaOfTrapezium()
	{
		IO.print("Enter A:");
		float a = scan.nextFloat();

		IO.print("Enter B:");
		float b = scan.nextFloat();

		IO.print("Enter H:");
		float h = scan.nextFloat();	
	
		float ans = 0.5F * (a + b) * h;
		IO.println("Area Of Trapezium Is : " + ans);
	}

	public static void areaOfSemicircle()
	{
		IO.print("Enter Radius: ");
		float radius = scan.nextFloat();

		float ans = 0.5F * PI * radius * radius;
		IO.println("Area Of Semicircle Is : " + ans);
	}

	public static void areaOfQuarterCircle()
	{
		IO.print("Enter Radius: ");
		float radius = scan.nextFloat();

		float ans = 0.25F * PI * radius * radius;
		IO.println("Area Of Quarter Circle Is : " + ans);
	}
	
	public static void main(String[] args)
	{
		IO.println("Select The Shape You Wanna Get Area Of:");
		IO.println("\t1.Rectangle");
		IO.println("\t2.Square");
		IO.println("\t3.Circle");
		IO.println("\t4.Triangle");
		IO.println("\t5.Parallelogram");
		IO.println("\t6.Equiletral Traingle");
		IO.println("\t7.Rhombus");
		IO.println("\t8.Trapezium");
		IO.println("\t9.Semicircle");
		IO.println("\t10.Quarter Circle");

		IO.println();
		IO.print("Enter The Choice:");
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
			
			case 6:

				areaOfEquilateralTraingle();

				break;

			case 7:

				areaOfRhombus();


				break;

			case 8:

				areaOfTrapezium();


				break;

			case 9:

				areaOfSemicircle();

				break;

			case 10:

				areaOfQuarterCircle();

				break;
		}
		
	}
}