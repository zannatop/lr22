interface Ist {
    int getIst();
}
interface Device {
    void charge();
}

class Ist380V implements Ist {
    public int getIst() {
        return 380;
    }
}

class Zar220V implements Device {
    public void charge() {
        System.out.println("Зарядка устройства с напряжением 220 В");
    }
}

class IstAdapter implements Device {
    private Ist ist;
    private Device charger;

    public IstAdapter(Ist ist, Device charger) {
        this.ist = ist;
        this.charger = charger;
    }

    public void charge() {
        int voltage = ist.getIst();
        System.out.println("Преобразование напряжения с 380 В до 220 В");
        charger.charge();
    }
}

public class Main {
    public static void main(String[] args) {
        Ist istoch = new Ist380V();
        Device charger = new Zar220V();
        Device adapter = new IstAdapter(istoch, charger);

        adapter.charge();
    }
}