public class Book {

    private String name;
    private boolean coverType;
    private double cost;

    public Book(String name, boolean coverType, double cost) {
        this.name = name;
        this.coverType = coverType;
        this.cost = cost;
    }

    public String getName() {
        return name;
    }

    public String getCoverType(boolean coverType) {
        if (!coverType) {
            return getName() + " is a paper back.";
        }
        else {
            return getName() + " is a hard cover.";
        }
    }

    public String getCost(double cost) {
        return getName() + " costs " + cost + ".";
    }

    public void changeCost(double cost) {
        this.cost = cost;
    }

}