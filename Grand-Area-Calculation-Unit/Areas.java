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
	
	//ellipse = π × a × b
	public static void areaOfEllipse()
	{
		IO.print("Enter a: ");
		float a = scan.nextFloat();
		
		IO.print("Enter b: ");
		float b = scan.nextFloat();
		
		float ans = PI * a * b;
		IO.println("Area Of Ellipse Is: " + ans);
	}
	
	public static void sectorOfCircle()
	{
		IO.print("Enter Radius: ");
		double radius = scan.nextDouble();
		double theta = 90;
		double pi = 3.141592653589793;

		double area = (theta / 360.0) * pi * radius * radius;

		System.out.println("Sector Area: " + area);
	}

//annulus or ring = π × (R² − r²)
//R = outerRadius , r = innerRadius
	public static void areaOfAnnulus()
	{
		double pi = 3.141592653589793;
		
		IO.print("Enter (R) Outer Radius: ");
		double outer = scan.nextDouble();
		
		IO.print("Enter (r) Inner Radius: ");
		double inner = scan.nextDouble();
		
		double area = pi * (outer * outer) * (inner * inner);
		IO.println("Area Of Annulus Is : " + area);
		
	}
	
	public static void areaOfRing()
	{
		double pi = 3.141592653589793;
		
		IO.print("Enter (R) Outer Radius: ");
		double outer = scan.nextDouble();
		
		IO.print("Enter (r) Inner Radius: ");
		double inner = scan.nextDouble();
		
		double area = pi * (outer * outer) * (inner * inner);
		IO.println("Area Of Ring Is : " + area);
		
	}
	
	//kite = 1/2 * d1 * d2
	public static void areaOfKite()
	{
		double d1,d2;
		IO.print("Enter D1: ");
		d1 = scan.nextDouble();
		
		IO.print("Enter D2: ");
		d2 = scan.nextDouble();
		
		double ans = 0.5 * d1 * d2;
		IO.println("Ares of Kite: " + ans);
		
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
		IO.println("\t11.Ellipse ");
		IO.println("\t12.Sector Of Circle");
		IO.println("\t13.Annulus(Ring)");
		IO.println("\t14.Kite");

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
				
			case 11:

				areaOfEllipse();

				break;
				
			case 12:

				sectorOfCircle();

				break;
				
			case 13:
			
				areaOfAnnulus();
				
				break;
			
			case 14:
			
				areaOfKite();
				
				break;
		
		}
		
	}
}