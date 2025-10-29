package DIP.apres;

public class Main {
    public static void main(String[] args) {
        Database database;
        database= new MySQLDatabase();
        OrderProcessor order= new OrderProcessor(database);
        order.processorOder(("'Données a sauvegarder' "));

        database = new MongoDBDatabase();
        OrderProcessor order1 = new OrderProcessor(database);
        order1.processorOder("'Données a sauvegarder' ");

    }

}
