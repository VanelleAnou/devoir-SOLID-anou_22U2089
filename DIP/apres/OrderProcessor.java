package DIP.apres;

public class OrderProcessor {
    private Database database;
    public OrderProcessor(Database database){
        this.database= database;
    }
    public void processorOder(String order){
        database.save(order);
    }
}
