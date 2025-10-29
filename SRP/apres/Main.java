package SRP.apres;

public class Main {
    public static void main(String[] args) {
        // Création d’un livre
        BookSRP book = new BookSRP("Les principes SOLID", "Etudiants de M1-GL", "Revisions des principes SOLID");

        // Création des services
        BookPrinter printer = new BookPrinter();
        BookSaver saver = new BookSaver();
        BookBusinessLogic business = new BookBusinessLogic();

        // Utilisation des services
        printer.printToScreen(book);
        printer.printToHTML(book);

        saver.saveToDatabase(book);
        saver.saveToFile(book, "livre_SOLID.txt");

        business.emprunter(book, "Marcial");
        business.autreService(book);
    }
}
