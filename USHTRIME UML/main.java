public class main {
        
    public static void main(String[] args) {
        circle c = new circle("Red", 5);
        System.out.println("Circle Area: " + c.calculateArea());
        System.out.println("Circle Perimeter: " + c.calculatePerimeter());

        Rectangle r = new Rectangle("Blue", 4, 6);
        System.out.println("Rectangle Area: " + r.calculateArea());
        System.out.println("Rectangle Perimeter: " + r.calculatePerimeter());

        Square s = new Square("Green", 3);
        System.out.println("Square Area: " + s.calculateArea());
        System.out.println("Square Perimeter: " + s.calculatePerimeter());
    }

    private static class Square {
        private final String color;
        private final double side;

        Square(String color, double side) {
            this.color = color;
            this.side = side;
        }

        public double calculateArea() {
            return side * side;
        }

        public double calculatePerimeter() {
            return 4 * side;
        }
    }
}
