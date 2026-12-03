class Student extends SchoolPerson {
    // Fields
    private boolean present = false;
    private int grade;// 9,  , 10, 11,11.5, 12
    private long creditCardNumber = 1234567890123456L;
    private Teacher myTeacher;

    // Constructor
    Student(String myName, int myGrade, long myCC) {
        setName(myName);
        setGrade(myGrade);
        creditCardNumber = myCC;
    }

    // Getter//Setter method
    long getCreditCardNumber(Teacher id) {
        // check for Security here!
        if (id.name.equalsIgnoreCase("Mr. Reddy")) {
            return creditCardNumber;
        } else {
            return 11111111111L;
        }
    }

    // Methods
    void announcePresent() {
        setPresent(true);
        System.out.println(getName() + " grade " + getGrade() + " is present!");
    }

    void turnInHomework() {
        System.out.println("Student " + getName() + " turned in HW to " + getMyTeacher().name);
    }

    void askBathroom() {
        System.out.println("Student " + getName() + " asks " + getMyTeacher().name + " to go to Bathroom.");
        getMyTeacher().bathroomRequest();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isPresent() {
        return present;
    }

    public void setPresent(boolean present) {
        this.present = present;
    }

    public int getGrade() {
        return grade;
    }

    public void setGrade(int grade) {
        this.grade = grade;
    }

    public Teacher getMyTeacher() {
        return myTeacher;
    }

    public void setMyTeacher(Teacher myTeacher) {
        this.myTeacher = myTeacher;
    }

    public String toString() {
        String objectToString = super.toString();

        return "Student object: " + name + " ALSO: " + objectToString;
    }

    public void endLesson() {
        super.endLesson();
        System.out.println(name + " SECRETLY SAYS: Phew!  Glad that's over!");
    }

}
