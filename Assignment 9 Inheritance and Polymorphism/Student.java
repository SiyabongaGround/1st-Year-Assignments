//A program showing the student class
//Siyabonga Ground
//17 October 2024

public class Student extends Person {
    private String universityName;
    private String studyProgram;
    private int yearOfStudy;
    private String hobbies;

    // Constructor
    public Student(String fullName, int personAge, String personGender, String universityName, String studyProgram, int yearOfStudy, String hobbies) {
        super(fullName, personAge, personGender);
        this.universityName = universityName;
        this.studyProgram = studyProgram;
        this.yearOfStudy = yearOfStudy;
        this.hobbies = hobbies;
    }

    // Copy constructor
    public Student(Student otherStudent) {
        super(otherStudent.getName(), otherStudent.getAge(), otherStudent.getGender());
        this.universityName = otherStudent.universityName;
        this.studyProgram = otherStudent.studyProgram;
        this.yearOfStudy = otherStudent.yearOfStudy;
        this.hobbies = otherStudent.hobbies;
    }

    // Getter methods
    public String getNameOfInstitution() { return universityName; }
    public String getProgramOfStudy() { return studyProgram; }
    public int getYearOfStudy() { return yearOfStudy; }
    public String getHobbies() { return hobbies; }

    // Setter methods
    public void setNameOfInstitution(String universityName) { this.universityName = universityName; }
    public void setProgramOfStudy(String studyProgram) { this.studyProgram = studyProgram; }
    public void setYearOfStudy(int yearOfStudy) { this.yearOfStudy = yearOfStudy; }
    public void setHobbies(String hobbies) { this.hobbies = hobbies; }
}
