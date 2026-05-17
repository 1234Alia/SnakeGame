import java.util.Scanner;

public class ExceptionExample {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        try {
       
     System.out.print("Enter first number: ");
            int num1 = input.nextInt();

            System.out.print("Enter second number: ");
            int num2 = input.nextInt();

            int result = num1 / num2;

            System.out.println("Result: " + result);

        } catch (ArithmeticException e) {
            System.out.println("Error: Cannot divide by zero!");

        } catch (Exception e) {
            System.out.println("Error: Invalid input! Please enter numbers only.");

        } finally {
            System.out.println("Program finished (this always runs).");
            input.close();
        }
    }
}
// Base class: User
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

// Patient class (inherits User)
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

// inheritance occurs here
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

    public Appointment(Patient patient, Doctor doctor, String date) {
        this.patient = patient;
        this.doctor = doctor;
        this.date = date;
    }

    public void showAppointment() {
        System.out.println(" Appointment Details");
        System.out.println("Date: " + date);

        System.out.println("Patient Info:");
        patient.showPatient();

        System.out.println("Doctor Info:");
        doctor.showDoctor();
    }
}

// Main class
public class hospital {
    public static void main(String[] args) {

    
        Patient p1 = new Patient("Alia", 10, "Flu");

    
        Doctor d1 = new Doctor("Dr. Semi", 201, "General Physician");

    
        Appointment a1 = new Appointment(p1, d1, "20-Apr-2026");

        
        a1.showAppointment();
    }
}