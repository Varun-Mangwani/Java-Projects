import java.util.Scanner;

class Parent {

    protected int range = 10;

    protected void looper(int a) {
        for (int i = 1; i <= range; i++) {
            IO.println("\t\t " + a + " x " + i + " = " + (i * a));
        }
    }
}

class Child extends Parent {
    void displayRange() {
        IO.println("Range is " + range);
    }

    void Table() {
        Scanner scan = new Scanner(System.in);
        IO.print("Enter The Number For Table Generation: ");
        int num = scan.nextInt();
        looper(num);
        IO.println();
    }
}

public class Oops1 {
    public static void main(String[] args) {

        // Single Inheritence
        Child obj = new Child();
        obj.displayRange();
        IO.println("\nTable: \n");
        obj.Table();

    }
}