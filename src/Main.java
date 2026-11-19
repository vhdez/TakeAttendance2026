import java.util.ArrayList;

class Main {

	// Methods
	static void main(String[] args) { // functions ---> NOW: functions are also methods
		// Construct
		Student student1 = new Student("Aquil", 12, 2348572398237593802L);  // object construction
		Student student2 = new Student("Cesia", 11,0L);  // object
		Student student3 = new Student("Jack", 12, 2457567699434L);  // object
		Student student4 = new Student("Elena",11, 999999966666999L);  // object

		Teacher mrH = new Teacher();  // object
		mrH.name = "Mr. Hernandez";
		mrH.classTaught = "Advanced Computer Science";
		mrH.allStudents.add(student1);
		mrH.allStudents.add(student2);
		mrH.allStudents.add(student3);
		mrH.allStudents.add(student4);

		Teacher mrReddy = new Teacher();  // object
		mrReddy.name = "Mr. Reddy";

		student1.myTeacher = mrH;
		student2.myTeacher = mrH;
		student3.myTeacher = mrH;
		student4.myTeacher = mrH;

		//student1.announcePresent();
		student2.announcePresent();
		student3.announcePresent();
		student4.announcePresent();
		mrH.greetStudents();
		mrH.takeAttendance();
		mrH.collectHW();
		student1.turnInHomework();
		student2.turnInHomework();
		student3.turnInHomework();
		student4.turnInHomework();
		mrH.giveLesson();
		student2.askBathroom();

		mrReddy.giveLesson();
		mrReddy.collectDues(student3);
		mrReddy.collectDues(student1);

	}
}