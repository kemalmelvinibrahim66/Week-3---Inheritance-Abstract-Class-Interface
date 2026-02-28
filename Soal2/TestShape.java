package W3.Soal2;

public class TestShape {
    
    public static void main(String[] args) {
        Shape s = new Shape("blue", true);
        System.out.println(s.toString());

        System.out.println("=" .repeat(10) + "\n");

        Circle c = new Circle(10, "black", false);
        System.out.println(c.toString());
        System.out.println("Luas\t: " + c.getArea());
        System.out.println("Keliling\t: " + c.getPerimeter());

        System.out.println("=" .repeat(10) + "\n");

        Rectangle r = new Rectangle(10, 12, "pink", true);
        System.out.println(r.toString());
        System.out.println("Luas\t: " + r.getArea());
        System.out.println("Keliling\t: " + r.getPerimeter());

        System.out.println("=" .repeat(10) + "\n");

        Square sq = new Square(5, "white", true);
        System.out.println(sq.toString());
        System.out.println("Area\t: " + sq.getArea());

        System.out.println("=" .repeat(10) + "\n");
        
        sq.setWidth(17);
        System.out.println("Setelah width diubah: ");
        System.out.println("Width\t: " + sq.getWidth());
        System.out.println("Length\t: " + sq.getLength());
        System.out.println("Area\t: " + sq.getArea());
        System.out.println("Keliling\t: " + sq.getPerimeter());
    }
}
