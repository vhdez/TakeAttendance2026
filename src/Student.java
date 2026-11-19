class Student {
    // Fields
    String name;
    boolean present = false;
    int grade;// 9,  , 10, 11,11.5, 12
    private long creditCardNumber = 1234567890123456L;
    Teacher myTeacher;

    // Constructor
    Student(String myName, int myGrade, long myCC) {
        name = myName;
        grade = myGrade;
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
        present = true;
        System.out.println(name + " grade " + grade + " is present!");
    }

    void turnInHomework() {
        System.out.println("Student " + name + " turned in HW to " + myTeacher.name);
    }

    void askBathroom() {
        System.out.println("Student " + name + " asks " + myTeacher.name + " to go to Bathroom.");
        myTeacher.bathroomRequest();
    }
}
