package enrollment.model;

/** Plain subject record. ENCAPSULATION via private fields + accessors. */
public class Subject {

    private int subjectId;
    private String subjectName;
    private String category;     // MAJOR | MINOR
    private String gradeLevel;   // 11 | 12
    private String strand;       // STEM | ABM | HUMSS | ICT
    private String semester;     // 1 | 2

    public Subject() {}

    public Subject(int subjectId, String subjectName, String category,
                   String gradeLevel, String strand, String semester) {
        this.subjectId = subjectId;
        this.subjectName = subjectName;
        this.category = category;
        this.gradeLevel = gradeLevel;
        this.strand = strand;
        this.semester = semester;
    }

    public int getSubjectId() { return subjectId; }
    public void setSubjectId(int subjectId) { this.subjectId = subjectId; }

    public String getSubjectName() { return subjectName; }
    public void setSubjectName(String subjectName) { this.subjectName = subjectName; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getGradeLevel() { return gradeLevel; }
    public void setGradeLevel(String gradeLevel) { this.gradeLevel = gradeLevel; }

    public String getStrand() { return strand; }
    public void setStrand(String strand) { this.strand = strand; }

    public String getSemester() { return semester; }
    public void setSemester(String semester) { this.semester = semester; }
}
