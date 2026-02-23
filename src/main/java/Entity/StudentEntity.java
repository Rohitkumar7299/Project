package Entity;

public class StudentEntity {

    private int id;
    private String name;
    private String email;
    private String address;

    // Default Constructor
    public StudentEntity() {}

    // Constructor without id
    public StudentEntity(String name, String email, String address) {
        this.name = name;
        this.email = email;
        this.address = address;
    }

    // Constructor with id
    public StudentEntity(int id, String name, String email, String address) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.address = address;
    }

    // ===== Getters =====

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getAddress() {
        return address;
    }

    // ===== Setters =====

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setAddress(String address) {
        this.address = address;
    }
}