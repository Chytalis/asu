// Kelas Induk (superclass/parent)
class motor {
    void bersuara() {
        System.out.println("Suara Motor");
    }
}

// Kelas Turunan (Subkelas/child)
class Supra extends motor {
    @Override // Anotasi untuk menandakan method overriding
    void bersuara() { //method
        System.out.println("vrooom");
    }
}

class Harley extends motor {
    @Override
    void bersuara() {
        System.out.println("mmmmmbrrr");
    }
}

class Mio extends motor{
    @Override
    void bersuara(){
        System.out.println("hemmmbbber");
    }
}

//output
public class Main {
    public static void main(String[] args) {
        motor motor1 = new Supra(); // vroom
        motor motor2 = new Harley(); // mmmbbrr
        motor motor3 = new Mio(); // hemmbbber
        motor motor = new motor();

        motor1.bersuara(); 
        motor2.bersuara(); 
        motor3.bersuara();
        motor.bersuara();
    }
}