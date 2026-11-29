public class WithoutDecomposition {
    String ovenBrand;
    int burner1Level;
    int burner2Level;
    int burner3Level;
    int burner4Level;

    void turnOnBurner1() {
        burner1Level = 5;
        System.out.println("Burner 1 on");
    }

    void turnOnBurner2() {
        burner2Level = 5;
        System.out.println("Burner 2 on");
    }

    void turnOnBurner3() {
        burner3Level = 5;
        System.out.println("Burner 3 on");
    }

    void turnOnBurner4() {
        burner4Level = 5;
        System.out.println("Burner 4 on");
    }

    void showStatus() {
        System.out.println(burner1Level + " " + burner2Level + " " +
                           burner3Level + " " + burner4Level);
    }

    public static void main(String[] args) {
        WithoutDecomposition oven = new WithoutDecomposition();
        oven.turnOnBurner1();
        oven.turnOnBurner3();
        oven.showStatus();
    }
}
