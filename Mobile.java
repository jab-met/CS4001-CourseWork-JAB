public class Mobile extends Gadget {
    private int credit;
    // this will be the constructor so each mobile will have Model, price, wieght , size and credit ( which is a specific attribute just for mobile gadgets)
    public Mobile(String model, double price, int weight, String size, int credit) {
        super(model, price, weight, size);
        this.credit = credit;
    }

    public int getCredit() { return credit; } // this will return the credits of that mobile gadget
    // this is the add credit method , so it will add credit to a specific gadget and it will also check that it is a positive integer or it will not allow it 
    public void addCredit(int amount) {
        if (amount > 0) {
            credit += amount;
        } else {
            System.out.println("Enter a positive amount.");
        }
    }
    // this method will be the one that allows you to make a call with a mobile , but the mobile has to have enough credit otherwise you will not be able to make the call 
    public void makeCall(String phoneNumber, int duration) {
        if (duration <= credit) {
            System.out.println("Calling " + phoneNumber + " for " + duration + " minutes.");
            credit -= duration;
        } else {
            System.out.println("Insufficient credit to make the call.");
        }
    }

    @Override
    public String toString() {
        return "Mobile{model='" + getModel() + "', credit=" + credit + "}";
    }

    @Override
    public void display() {
        System.out.println("Mobile");
        super.display();
        System.out.println("Credit=" + credit + " minutes");
    }
}