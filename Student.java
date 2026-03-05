class Student {

    private String roll;
    private String name;
    private String grade;

    public Student(String roll, String name, String grade) {
        this.roll = roll;
        this.name = name;
        this.grade = grade;
    }

    public String getRoll() {
        return roll;
    }

    public String getName() {
        return name;
    }

    public String getGrade() {
        return grade;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }
}