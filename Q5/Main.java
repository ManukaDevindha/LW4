package Q5;

public class Main {

    public static void main(String[] args) {

        // Lecturer Object
        Lecturer lec = new Lecturer();
        lec.setLecturerName("Mr. Perera");
        lec.setCourseTeaching("OOP");

        // Course Object
        Course course = new Course();
        course.setCourseName("Object Oriented Programming");
        course.setCourseCode("CTEC22043");
        course.setLecturer(lec);

        // Student Object
        Student stu = new Student();
        stu.setStudentName("Nimal");
        stu.setDegreeName("Software Engineering");
        stu.setCourseFollowing("OOP");

        // Display Details
        System.out.println("Course Name: "
                + course.getCourseName());

        System.out.println("Course Code: "
                + course.getCourseCode());

        System.out.println("Lecturer: "
                + course.getLecturer().getLecturerName());

        System.out.println("Student Name: "
                + stu.getStudentName());

        System.out.println("Degree: "
                + stu.getDegreeName());

        System.out.println("Course Following: "
                + stu.getCourseFollowing());
    }
}