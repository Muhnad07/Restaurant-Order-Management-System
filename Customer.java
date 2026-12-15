public class Customer {
    private Chef chef;
    private String name;

    public Customer(String name, Chef chef) {
        this.name = name;
        this.chef = chef;
    }

    public Chef getChef() {
        return chef;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
