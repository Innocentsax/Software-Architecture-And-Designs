class Student {
    String regNo;
    String name;
    String program;

    void attendClass() {
        System.out.println("Student attending class");
    }

    void displayInfo() {
        System.out.println(regNo + " " + name + " " + program);
    }
}

class UndergraduateStudent extends Student {
    void registerSemester() {
        System.out.println("Registering undergraduate semester");
    }
}

class GraduateStudent extends Student {
    void submitThesis() {
        System.out.println("Submitting thesis");
    }
}

class DiplomaStudent extends Student {
    void completeTraining() {
        System.out.println("Completing practical training");
    }
}

public class WithGeneralisation {
    public static void main(String[] args) {
        UndergraduateStudent ug = new UndergraduateStudent();
        ug.regNo = "UG-01";
        ug.name = "Ali";
        ug.program = "BS CS";
        ug.attendClass();
        ug.registerSemester();
        ug.displayInfo();

        GraduateStudent g = new GraduateStudent();
        g.regNo = "G-01";
        g.name = "Sara";
        g.program = "MS CS";
        g.attendClass();
        g.submitThesis();
        g.displayInfo();
    }
}
