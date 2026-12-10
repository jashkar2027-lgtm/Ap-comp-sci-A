import java.util.Scanner;

public class RadiusCalc {

    // BUG: Scanner was declared inside main, so other methods couldn't use it.
    // FIX: Made it a static field that every method can access.
    static Scanner s = new Scanner(System.in);

    /**
     * @param args the command line arguments
     */
    //carry out calculations or circular items
    //such as a circle, a sphere, a cone, a column
    public static void main(String[] args) {
        System.out.println("""
                           This program calculates round item numbers such as 
                           1 - Area of a circle (pi r^2)
                           2 - Volume of a sphere (4/3 pi r^3)
                           3 - Volume of a cone (pi r^2 h/3)
                           4 - Volume of a column (pi r^2 h)""");
        System.out.println("Type the number for which one you want to calculate");
        int i = s.nextInt();
        switch (i) {
            case 1 -> cCalc();
            case 2 -> sCalc();
            case 3 -> cCalc2();
            case 4 -> cCalc3();
            default -> // BUG: An invalid choice did nothing.
                // FIX: Added an error message.
                System.out.println("Invalid choice, please enter 1-4");
        }
    }
    
    public static void cCalc3(){
        // BUG: Prompt said "cone" but this calculates a column.
        // FIX: Changed the wording to "column".
        System.out.println("enter the radius of your column, then height of your column");
        // BUG: int input crashed on decimals like 2.5.
        // FIX: Use double and nextDouble() (same change in all four methods).
        double r = s.nextDouble();
        // BUG: h was never declared or read, so the code wouldn't compile.
        // FIX: Declared h and read it from the user.
        double h = s.nextDouble();
        double result = Math.PI * Math.pow(r, 2) * h;
        System.out.println(result);
    }
    
    public static void cCalc2(){
        System.out.println("enter the radius of your cone, then height of your cone");
        double r = s.nextDouble();
        double h = s.nextDouble();
        // BUG: Cone formula was missing the division by 3.
        // FIX: Added / 3.
        double result = Math.PI * Math.pow(r, 2) * h / 3;
        // BUG: Printed the radius instead of the answer.
        // FIX: Print result.
        System.out.println(result);
    }
    
    public static void cCalc(){
        System.out.println("enter the radius of your circle");
        double r = s.nextDouble();
        double result = Math.PI * Math.pow(r, 2);
        System.out.println(result);
    }
    
    public static void sCalc(){
        // BUG: Prompt said "circle" but this calculates a sphere.
        // FIX: Changed the wording to "sphere".
        System.out.println("enter the radius of your sphere");
        double r = s.nextDouble();
        // BUG: 4/3 is integer division, which equals 1.
        // FIX: Use 4.0/3 to keep the decimal.
        double result = (4.0/3) * Math.PI * Math.pow(r, 3);
        // BUG: Printed the radius instead of the answer.
        // FIX: Print result.
        System.out.println(result);
    }
}

