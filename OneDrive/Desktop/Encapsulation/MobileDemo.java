
class Mobile {
    private String brand;
    private double price;
    private int ram;

    // Setter methods
    public void setBrand(String b) {
        brand = b;
    }

    public void setPrice(double p) {
        price = p;
    }

    public void setRam(int r) {
        ram = r;
    }

    // Getter methods
    public String getBrand() {
        return brand;
    }

    public double getPrice() {
        return price;
    }

    public int getRam() {
        return ram;
    }
}

public class MobileDemo {
    public static void main(String[] args) {
        Mobile m = new Mobile();

        m.setBrand("Samsung");
        m.setPrice(25000);
        m.setRam(8);

        System.out.println("Brand: " + m.getBrand());
        System.out.println("Price: " + m.getPrice());
        System.out.println("RAM: " + m.getRam() + " GB");
    }
}
