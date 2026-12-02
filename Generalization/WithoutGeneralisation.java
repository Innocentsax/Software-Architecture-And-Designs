class UndergraduateStudent {
    String regNo;
    String name;
    String program;

    void attendClass() {
        System.out.println("Undergraduate attending class");
    }

    void displayInfo() {
        System.out.println(regNo + " " + name + " " + program);
    }

    void registerSemester() {
        System.out.println("Registering undergraduate semester");
    }
}

class GraduateStudent {
    String regNo;
    String name;
    String program;

    void attendClass() {
        System.out.println("Graduate attending class");
    }

    void displayInfo() {
        System.out.println(regNo + " " + name + " " + program);
    }

    void submitThesis() {
        System.out.println("Submitting thesis");
    }
}

class DiplomaStudent {
    String regNo;
    String name;
    String program;

    void attendClass() {
        System.out.println("Diploma attending class");
    }

    void displayInfo() {
        System.out.println(regNo + " " + name + " " + program);
    }

    void completeTraining() {
        System.out.println("Completing practical training");
    }
}

public class WithoutGeneralisation {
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
