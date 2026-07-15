abstract class Appliance {
    String applianceName;
    int hoursUsed;

    Appliance(String applianceName, int hoursUsed) {
        this.applianceName = applianceName;
        this.hoursUsed = hoursUsed;
    }

    abstract double calculatePowerConsumption();
}

class Fan extends Appliance {
    Fan(String applianceName, int hoursUsed) {
        super(applianceName, hoursUsed);
    }

    double calculatePowerConsumption() {
        return 75 * hoursUsed;
    }
}

class AirConditioner extends Appliance {
    AirConditioner(String applianceName, int hoursUsed) {
        super(applianceName, hoursUsed);
    }

    double calculatePowerConsumption() {
        return 1500 * hoursUsed;
    }
}

class WashingMachine extends Appliance {
    WashingMachine(String applianceName, int hoursUsed) {
        super(applianceName, hoursUsed);
    }

    double calculatePowerConsumption() {
        return 500 * hoursUsed;
    }
}

public class SmartHome {
    public static void main(String[] args) {

        Fan f = new Fan("Ceiling Fan", 8);
        AirConditioner ac = new AirConditioner("Split AC", 5);
        WashingMachine wm = new WashingMachine("Washing Machine", 2);

        Appliance[] appliances = {f, ac, wm};

        for (Appliance a : appliances) {
            System.out.println(a.applianceName + " : " +
                    a.calculatePowerConsumption() + " Watts");
        }
    }
}