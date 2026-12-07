public class Simple_Factory {

    public static void main(String[] args) {

           Knife k1 = Factory.Craete_Knives("Steak_Knife");

        
        k1.Indentify();
        k1.Sharpening();
        k1.Packaging();
    }
}



interface Knife {

    void Indentify();   // Method to identify the knife
    void Sharpening();  // Method to sharpen the knife
    void Packaging();   // Method to package the knife
}



class Chef_Knife implements Knife {

    public void Indentify() {
        System.out.println("The Chef_Knife is identified");
    }

    public void Sharpening() {
        System.out.println("The Chef_Knife is sharpened");
    }

    public void Packaging() {
        System.out.println("The Chef_knife is packaged");
    }
}



class Steak_Knife implements Knife {

    public void Indentify() {
        System.out.println("The Steak_Knife is identified");
    }

    public void Sharpening() {
        System.out.println("The Steak_Knife is sharpened");
    }

    public void Packaging() {
        System.out.println("The Steak_knife is packaged");
    }
}



class Factory {

    
    public static Knife Craete_Knives(String type) {

        if (type.equalsIgnoreCase("Chef_knife")) {
            
            return new Chef_Knife();
        }

        else if (type.equalsIgnoreCase("Steak_Knife")) {
            
            return new Steak_Knife();
        }

        else {
           
            return null;
        }
    }
}