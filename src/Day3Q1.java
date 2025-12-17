import java.util.Scanner;

class Sheet {
    protected double length, width;
    final double SHEET_COST = 40.0;

    public Sheet(double length, double width) {
        this.length = length;
        this.width = width;
    }

    public double calculateCost() {
        return length * width * SHEET_COST;
    }
}


class Box extends Sheet {
    private double height;
    final double BOX_COST = 60.0;

    public Box(double length, double width, double height) {
        super(length, width);
        this.height = height;
    }

    public double calculateCost() {
        return length * width * height * BOX_COST;
    }
}

class PlasticCost {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter dimensions for Sheet (length width):");
        Sheet sheet = new Sheet(sc.nextDouble(), sc.nextDouble());
        System.out.println("Sheet cost: Rs " + sheet.calculateCost());

        System.out.println("Enter dimensions for Box (length width height):");
        Box box = new Box(sc.nextDouble(), sc.nextDouble(), sc.nextDouble());
        System.out.println("Box cost: Rs " + box.calculateCost());
        sc.close();
    }
}
