package mediaRentalManager;

import java.util.ArrayList;

class Customer {
    private final String name;
    private final String address;
    private final Plan plan;
    private final ArrayList<String> queue  = new ArrayList<>();
    private final ArrayList<String> rented = new ArrayList<>();

    Customer(String name, String address, Plan plan) {
        this.name = name;
        this.address = address;
        this.plan = (plan == null ? Plan.LIMITED : plan);
    }

    public String getName()   { return name; }
    public String getAddress(){ return address; }
    public Plan getPlan()     { return plan; }

    public ArrayList<String> getQueue()  { return queue; }
    public ArrayList<String> getRented() { return rented; }

    public void addToQueue(String title) {
        if (title == null) return;
        if (queue.contains(title)) return;
        if (rented.contains(title)) return;
        queue.add(title);
    }

    public void removeFromQueue(String title) {
        queue.remove(title);
    }

    public boolean hasRented(String title) {
        return rented.contains(title);
    }

    public void moveFromQueueToRented(String title) {
        queue.remove(title);
        if (!rented.contains(title)) rented.add(title);
    }

    public boolean removeFromRented(String title) {
        return rented.remove(title);
    }
}
