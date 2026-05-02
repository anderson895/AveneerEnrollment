package enrollment.model;

/**
 * Student user. INHERITANCE from User.
 * Holds enrollment-related fields. ENCAPSULATION via private fields.
 */
public class Student extends User {

    private int studentId;
    private String lrn;
    private String firstName;
    private String lastName;
    private String middleName;
    private String gender;
    private String birthdate;     // yyyy-MM-dd
    private String address;
    private String contact;
    private String email;
    private String gradeLevel;    // "11" or "12"
    private String strand;        // STEM | ABM | HUMSS | ICT
    private String enrolleeType;  // New Enrollee | Continuing | Transferee
    private String schoolYear;
    private boolean archived;

    public Student() { super(); }

    public Student(int userId, String username, String password, String fullName) {
        super(userId, username, password, fullName);
    }

    @Override
    public String getRole() {
        return "STUDENT";
    }

    @Override
    public String welcomeMessage() {
        return "Welcome Student " + getFullName() +
               (strand != null ? " (" + gradeLevel + "-" + strand + ")" : "");
    }

    // ---- getters / setters ----
    public int getStudentId() { return studentId; }
    public void setStudentId(int studentId) { this.studentId = studentId; }

    public String getLrn() { return lrn; }
    public void setLrn(String lrn) { this.lrn = lrn; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getMiddleName() { return middleName; }
    public void setMiddleName(String middleName) { this.middleName = middleName; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public String getBirthdate() { return birthdate; }
    public void setBirthdate(String birthdate) { this.birthdate = birthdate; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getContact() { return contact; }
    public void setContact(String contact) { this.contact = contact; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getGradeLevel() { return gradeLevel; }
    public void setGradeLevel(String gradeLevel) { this.gradeLevel = gradeLevel; }

    public String getStrand() { return strand; }
    public void setStrand(String strand) { this.strand = strand; }

    public String getEnrolleeType() { return enrolleeType; }
    public void setEnrolleeType(String enrolleeType) { this.enrolleeType = enrolleeType; }

    public String getSchoolYear() { return schoolYear; }
    public void setSchoolYear(String schoolYear) { this.schoolYear = schoolYear; }

    public boolean isArchived() { return archived; }
    public void setArchived(boolean archived) { this.archived = archived; }
}
