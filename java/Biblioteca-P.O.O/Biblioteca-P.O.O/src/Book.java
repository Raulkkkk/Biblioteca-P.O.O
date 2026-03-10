public class Book {

    private String code;
    private String name;
    private String author;
    private boolean emprestado;

    public Book(String code, String name, String author) {
        this.code = code;
        this.name = name;
        this.author = author;
        this.emprestado = false;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getAuthor() {
        return author;
    }

    public boolean isEmprestado() {
        return emprestado;
    }

    public void emprestar() {
        emprestado = true;
    }

    public void devolver() {
        emprestado = false;
    }
}