public class User {
    private String code;
    private String name;
    private String document;
    private String email;
    private String books;
    private String author;


public User(String code, String name, String document, String email){
    this.code = code;
    this.name = name;
    this.document = document;
    this.email = email;
}

public String getCode() {
    return code;
}

public String getName() {
    return name;
}

public String getDocument() {
    return document;
}

public String getEmail(){
    return email;
    }

    public String getBooks(){
    return books;
    }
        public String getAuthor(){
    return author;
    }
}