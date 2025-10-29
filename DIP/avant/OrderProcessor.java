package DIP.avant;

public class OrderProcessor {
    private MySQLDatabase database;
    public OrderProcessor(){
        this.database=new MySQLDatabase();
    }

    public void processorOder(String order){
        database.save(order);
    }

}
