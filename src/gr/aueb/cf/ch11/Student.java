package gr.aueb.cf.ch11;


/**
 * POJO (Plain Old Java Object) class that represents a Student.
 * Java Bean are data classes that represent a Student
 * Data class με τουλάχιστον ένα default constructor, getters και setters με σύμβααση.
 */
public class Student {
    private int id;
    private String firstname;
    private String lastname;


    // Default constructor - parameterless constructor
    public Student() {

    }

    public Student(int id) {
        this.id = id;

    }


    public Student(int id, String firstname, String lastname) {
        this.id = id;
        this.firstname = firstname;
        this.lastname = lastname;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFirstname() {
        return firstname;
    }

    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }
}








//    // Overloaded constructor
//    public Student(int id, String firstname, String lastname) {
//    this.id = id;
//    this.firstname = firstname;
//    this.lastname = lastname;
//    }
//    public void setId(int id) {
//        this.id = id;
//    }
//
//    public void setFirstname(String firstname) {
//        this.firstname = firstname;
//    }
//
//    public void setLastname(String lastname) {
//        this.lastname = lastname;
//    }
//
//    public int getId() {
//        return id;
//    }
//
//    public String getFirstname(){
//        return firstname;
//    }
//
//    public String getLastname (){
//        return firstname;
//    }

