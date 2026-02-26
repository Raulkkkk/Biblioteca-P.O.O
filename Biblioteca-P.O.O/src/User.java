public class User {
    private String name;
    private String document;

    public User(String name) {
        this.name = name;
    }

    public String getName(){
        return name;
    }

    public String getDocument(){
        return document;
    }

    public Boolean verificaDocument() {
        return true;
    }
}
