
class SmartDevice {
    String deviceName;
    boolean status; 
    public SmartDevice(String deviceName) {
        this.deviceName = deviceName;
        this.status = true; 
    }

    public void showStatus() {
        System.out.println(deviceName + " is " + (status ? "ON" : "OFF"));
    }
}


class SmartClassroom extends SmartDevice {
    public SmartClassroom(String deviceName) {
        super(deviceName);
    }

    public void controlLights() {
        System.out.println(deviceName + ": Adjusting lights...");
    }

    public void controlAC() {
        System.out.println(deviceName + ": Adjusting AC temperature...");
    }

    public void controlProjector() {
        System.out.println(deviceName + ": Projector is ready.");
    }
}


class SmartLab extends SmartDevice {
    public SmartLab(String deviceName) {
        super(deviceName);
    }

    public void manageEquipment() {
        System.out.println(deviceName + ": Equipment systems checked.");
    }

    public void safetySystem() {
        System.out.println(deviceName + ": Safety system activated.");
    }
}


class SmartLibrary extends SmartDevice {
    public SmartLibrary(String deviceName) {
        super(deviceName);
    }

    public void trackOccupancy() {
        System.out.println(deviceName + ": Current occupancy recorded.");
    }

    public void bookAvailability() {
        System.out.println(deviceName + ": Checking book availability...");
    }
}


public class SmartCampusSystem {
    public static void main(String[] args) {
        
        SmartDevice[] devices = {
            new SmartClassroom("Classroom 101"),
            new SmartLab("Physics Lab"),
            new SmartLibrary("Central Library")
        };

      
        for (SmartDevice d : devices) {
            d.showStatus(); 

            if (d instanceof SmartClassroom) {
                SmartClassroom c = (SmartClassroom) d;
                c.controlLights();
                c.controlAC();
                c.controlProjector();
            } else if (d instanceof SmartLab) {
                SmartLab l = (SmartLab) d;
                l.manageEquipment();
                l.safetySystem();
            } else if (d instanceof SmartLibrary) {
                SmartLibrary lib = (SmartLibrary) d;
                lib.trackOccupancy();
                lib.bookAvailability();
            }

            System.out.println("---------------------------");
        }
    }
}
