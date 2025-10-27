//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Autor dostoevsky = new Autor("Федор", "Достоевский");
        Book prestuplenieiNakazanie = new Book("Преступление и наказание", dostoevsky, 1865);
        System.out.println("prestuplenieiNakazanie.getTitle() = " + prestuplenieiNakazanie.getTitle());
        System.out.println("prestuplenieiNakazanie.getAutor() = " + prestuplenieiNakazanie.getAutor());
        System.out.println("prestuplenieiNakazanie.getYearOfPublication() = " + prestuplenieiNakazanie.getYearOfPublication());
        prestuplenieiNakazanie.setYearOfPublication(1866);
        System.out.println("prestuplenieiNakazanie.getYearOfPublication() = " + prestuplenieiNakazanie.getYearOfPublication());
        Autor gastonLeroux = new Autor("Гастон", "Леру");
        Book thePhantomOfTheOpera = new Book("Призрак оперы", gastonLeroux, 1909);
        System.out.println("thePhantomOfTheOpera.getTitle() = " + thePhantomOfTheOpera.getTitle());
        System.out.println("thePhantomOfTheOpera.getAutor() = " + thePhantomOfTheOpera.getAutor());
        System.out.println("thePhantomOfTheOpera.getYearOfPublication() = " + thePhantomOfTheOpera.getYearOfPublication());
        thePhantomOfTheOpera.setYearOfPublication(1910);
        System.out.println("thePhantomOfTheOpera.getYearOfPublication() = " + thePhantomOfTheOpera.getYearOfPublication());
    }
}
