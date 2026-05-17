public class hospitalll {
    // user
class User {
    String name;
    int id;

    public User(String name, int id) {
        this.name = name;
        this.id = id;
    }

    public void displayInfo() {
        System.out.println("Name: " + name + ", ID: " + id);
    }
}

// Patient class
class Patient extends User {
    String disease;

    public Patient(String name, int id, String disease) {
        super(name, id);
        this.disease = disease;
    }

    public void showPatient() {
        displayInfo();
        System.out.println("Disease: " + disease);
    }
}

// Doctor class
class Doctor extends User {
    String specialization;

    public Doctor(String name, int id, String specialization) {
        super(name, id);
        this.specialization = specialization;
    }

    public void showDoctor() {
        displayInfo();
        System.out.println("Specialization: " + specialization);
    }
}

// Appointment class
class Appointment {
    Patient patient;
    Doctor doctor;
    String date;

    public Appointment(Patient patient, Doctor doctor, String date) throws Exception {
        //  validate using exception
        if (patient == null || doctor == null) {
            throw new Exception("Patient or Doctor cannot be null!");
        }
        this.patient = patient;
        this.doctor = doctor;
        this.date = date;
    }

    public void showAppointment() {
        System.out.println("\n--- Appointment Details ---");
        System.out.println("Date: " + date);

        System.out.println("\nPatient Info:");
        patient.showPatient();

        System.out.println("\nDoctor Info:");
        doctor.showDoctor();
    }
}

// Main class
public class hospitalll {
    public static void main(String[] args) {

        try {
    
            Patient p1 = new Patient("Alia", 10, "Flu");

        
            Doctor d1 = new Doctor("Dr. ", 201, "General Physician");

        
            Appointment a1 = new Appointment(p1, d1, "20-Apr-2026");

            
            a1.showAppointment();

        } catch (Exception e) {
            
            System.out.println("Error: " + e.getMessage());
        }
    }
}
}
