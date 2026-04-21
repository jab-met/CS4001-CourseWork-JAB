public class Gadget {
    private final String model;
    private final double price;
    private final int weight;
    private final String size;

    public Gadget(String model, double price, int weight, String size) {
        this.model = model; // the name of the gadget
        this.price = price; // the price is in Pounds
        this.weight = weight; //in grams
        this.size = size; //e.g 65mm x 120mm x 19mm
    }

    public String getModel() { return model; } //returns the model in String data type 
    public double getPrice() { return price; } // returns the price in Double data type
    public int getWeight() { return weight; } // returns the weight as an Integer data type
    public String getSize() { return size; } // returns the size of the gadget as a String

    @Override // this toString makes it so it ptints the model, price, wieght and size
    public String toString() {
        return "Gadget{model='" + model + "', price=" + price +
               ", weight=" + weight + ", size='" + size + "'}";
    }

    public void display() {
        System.out.println("Gadget"); // prints out Gadget
        System.out.println("Model=" + model); // prints out Model = "model" for that specific gadget
        System.out.println("Price=" + price); // prints Price = "price" for the specific gadget
        System.out.println("Weight=" + weight); // prints Weight = "weight" for the specific gadget
        System.out.println("Size=" + size); // prints size = "size" for the specific gadget 
    }
}