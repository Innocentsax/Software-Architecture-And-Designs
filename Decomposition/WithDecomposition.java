class Burner {
    int level;

    void turnOn() {
        level = 5;
        System.out.println("Burner on");
    }
}

class Oven {
    String brand;
    Burner[] burners;

    Oven() {
        burners = new Burner[4];
        for (int i = 0; i < 4; i++) {
            burners[i] = new Burner();
        }
    }

    void showStatus() {
        for (Burner b : burners) {
            System.out.print(b.level + " ");
        }
        System.out.println();
    }
}

public class WithDecomposition {
    public static void main(String[] args) {
        Oven oven = new Oven();
        oven.burners[0].turnOn();
        oven.burners[2].turnOn();
        oven.showStatus();
    }
}
