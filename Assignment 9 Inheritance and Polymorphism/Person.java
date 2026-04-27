//A program showing the person class
//Siyabonga Ground
//16 October 2024

public class Person {
    private String fullName;
    private int personAge;
    private String personGender;

    // Constructor
    public Person(String fullName, int personAge, String personGender) {
        this.fullName = fullName;
        this.personAge = personAge;
        this.personGender = personGender;
    }

    // Copy constructor
    public Person(Person otherPerson) {
        this.fullName = otherPerson.fullName;
        this.personAge = otherPerson.personAge;
        this.personGender = otherPerson.personGender;
    }

    // Getter methods
    public String getName() { return fullName; }
    public int getAge() { return personAge; }
    public String getGender() { return personGender; }

    // Setter methods
    public void setName(String fullName) { this.fullName = fullName; }
    public void setAge(int personAge) { this.personAge = personAge; }
    public void setGender(String personGender) { this.personGender = personGender; }

}
