class Main {

	// Methods
	static void main(String[] args) { // functions ---> NOW: functions are also methods
		// Construct
		System.out.println("Hello everyone!");
		Object myObject = new Object();
		String elenaNOT = myObject.toString();
		System.out.println(elenaNOT);
		Student student1 = new Student("Aquil", 12, 2348572398237593802L);
		String cesiaNOT = student1.toString();
		System.out.println(cesiaNOT);

		Teacher mrH = new Teacher("Mr. Hernandez", "Advanced Computer Science", 0, null);  // object

		student1.endLesson();
		mrH.endLesson();




//	Student student2 = new Student("Cesia", 11, 0L);  // object
//	Student student3 = new Student("Jack", 12, 2457567699434L);  // object
//	Student student4 = new Student("Elena", 11, 999999966666999L);  // object
//
//	Teacher mrH = new Teacher("Mr. Hernandez", "Advanced Computer Science", 0, null);  // object
//	mrH.allStudents.add(student1);
//	mrH.allStudents.add(student2);
//	mrH.allStudents.add(student3);
//	mrH.allStudents.add(student4);
//
//	Teacher mrReddy = new Teacher("Mr. Reddy", "Pre-Calc", 0, null);  // object
//	mrReddy.name = "Mr. Reddy";
//
//	student1.setMyTeacher(mrH);
//	student2.setMyTeacher(mrH);
//	student3.setMyTeacher(mrH);
//	student4.setMyTeacher(mrH);
//
//	//student1.announcePresent();
//	student2.announcePresent();
//	student3.announcePresent();
//	student4.announcePresent();
//	mrH.greetStudents();
//	mrH.takeAttendance();
//	mrH.collectHW();
//	student1.turnInHomework();
//	student2.turnInHomework();
//	student3.turnInHomework();
//	student4.turnInHomework();
//	mrH.giveLesson();
//	student2.askBathroom();
//
//	mrReddy.giveLesson();
//	mrReddy.collectDues(student3);
//	mrReddy.collectDues(student1);

	}
}