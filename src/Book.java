public class Book {
    private String title;
    private Autor autor;
    private int yearOfPublication;

    public Book(String title, Autor autor, int yearOfPublication) {
        this.title = title;
        this.autor = autor;
        this.yearOfPublication = yearOfPublication;
    }

    public String getTitle() {
        return this.title;
    }

    public Autor getAutor() {
        return this.autor;
    }

    public int getYearOfPublication() {
        return this.yearOfPublication;
    }

    public void setYearOfPublication(int yearOfPublication) {
        this.yearOfPublication = yearOfPublication;
    }
}
