public class MP3 extends Gadget {
    private int memory;
     // this is the constructor for the MP3 gadgets , it has all the same attributes as the superclass, additionally it will also have the memory attribute which is specific for the MP3 class
    public MP3(String model, double price, int weight, String size, int memory) {
        super(model, price, weight, size);
        this.memory = memory;
    }
    
    public int getMemory() { return memory; }  // this method returns the memory of the MP3 gadget
    // this method is what allows the MP3 to download music, It checks if there is enough available memory to download if not you will get a message saying not enough memmmory 
    public void downloadMusic(int size) {
        if (size <= memory) {
            memory -= size;
            System.out.println("Downloaded music of size " + size + "MB");
        } else {
            System.out.println("Not enough memory to download music.");
        }
    }
    // this method is used for when the user wants to delete music of an MP3 player , it will add to the total available memory the ammount of memory deleted 
    public void deleteMusic(int size) {
        memory += size;
        System.out.println("Deleted music of size " + size + "MB");
    }

    @Override
    public String toString() {
        return "MP3{model='" + getModel() + "', memory=" + memory + "MB}";
    }

    @Override
    public void display() {
        System.out.println("MP3");
        super.display();
        System.out.println("Available memory=" + memory + "MB");
    }
}