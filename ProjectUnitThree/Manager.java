public class Manager extends Employee {

    public String getEmployeeHours() {

        
    }

    public String changeBookCost(Book book, double  cost) {
        if (cost > 0) {
            book.changeCost(cost);
            return book.getName() + " is now $" + cost;
        }
        else {
            return cost + " is an invalid price";
        }
    }
}