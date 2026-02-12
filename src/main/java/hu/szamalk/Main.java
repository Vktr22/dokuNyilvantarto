package hu.szamalk;




public class Main {
    public static void main(String[] args) {
        MuveletekDokumentumokkal muvelet = new MuveletekDokumentumokkal();

        muvelet.loadFromFile("dokumentumAdatok.txt");


        System.out.println("=== Összes dokumentum ===");
        muvelet.listAll().forEach(System.out::println);

        System.out.println("\n=== Keresés: 'szerződés' ===");
        muvelet.searchByCim("szerződés").forEach(System.out::println);


    }
}