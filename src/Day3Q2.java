import java.util.Scanner;

class Plate {
    double length, width;

    public Plate(double length, double width) {
        this.length = length;
        this.width = width;
        System.out.println("Plate constructor executed. Dimensions: " + length + " x " + width);
    }
}

class Box extends Plate {
    double height;

    public Box(double length, double width, double height) {
        super(length, width);
        this.height = height;
        System.out.println("Box constructor executed. Height: " + height);
    }
}

class WoodBox extends Box {
    double thick;

    public WoodBox(double length, double width, double height, double thick) {
        super(length, width, height);
        this.thick = thick;
        System.out.println("WoodBox constructor executed. Thickness: " + thick);
        System.out.println("Final dimensions: " + length + " x " + width + " x " + height + ", thick=" + thick);
    }
}

class ConstructorDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter dimensions (length width height thickness):");
        new WoodBox(sc.nextDouble(), sc.nextDouble(), sc.nextDouble(), sc.nextDouble());
        sc.close();
    }
}
