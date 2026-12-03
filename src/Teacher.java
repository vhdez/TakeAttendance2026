import java.util.ArrayList;

class Teacher extends SchoolPerson{
    // Fields
    String classTaught = "Math";
    int studentsPresent;
    ArrayList<Student> allStudents;

    public Teacher(String name, String classTaught, int studentsPresent, ArrayList<Student> allStudents) {
        this.name = name;
        this.classTaught = classTaught;
        this.studentsPresent = studentsPresent;
        this.allStudents = new ArrayList<>();;
    }

    void greetStudents() {
        for (Student eachStudent: allStudents) {
            if (eachStudent.isPresent()) {
                System.out.println(name + " says: Hello " + eachStudent.getName() + "!");
            }
        }
    }

    // Methods
    void takeAttendance() {
        for (Student eachStudent: allStudents) {
            if (eachStudent.isPresent()){
                studentsPresent = studentsPresent + 1;
            }
        }
        System.out.println(name + " says: There are " + studentsPresent + " students present in " + classTaught);
    }

    void collectHW() {
        System.out.println(name + " says: Students, turn in HW.");
    }

    void giveLesson() {
        System.out.println(name + " says: Let's learn about... " + classTaught);
        if (this.name.equalsIgnoreCase("Mr. Hernandez")){
            Student sadStudent = allStudents.get(0);
            System.out.println("HAHA  I CAN steal " + sadStudent.getName() + "'s CC");
            this.goesShoppingOnline(sadStudent.getCreditCardNumber(this));
        }
    }

    void goesShoppingOnline(long creditCard) {
        System.out.println(name + " says: I'm secretly shopping with CC " + creditCard);
    }

    void bathroomRequest() {
        System.out.println(name + " says: No!  Go during lunch.");
    }

    void collectDues(Student aStudent) {
        System.out.println(name + " collected dues from " + aStudent.getName() + " using credit card " + aStudent.getCreditCardNumber(this));
    }

}