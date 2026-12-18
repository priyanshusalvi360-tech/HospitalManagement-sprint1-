package com.dec11;

import java.util.HashMap;
import java.util.InputMismatchException;
import java.util.Map;
import java.util.Scanner;

// Custom Exception: Patient Not Found
class PatientNotFoundException extends Exception {
    public PatientNotFoundException(String message) {
        super(message);
    }
}

// Custom Exception: Duplicate Patient ID
class DuplicatePatientException extends Exception {
    public DuplicatePatientException(String message) {
        super(message);
    }
}

// Custom Exception: Invalid Age
class InvalidAgeException extends Exception {
    public InvalidAgeException(String message) {C
        super(message);
    }
}

// Custom Exception: Invalid Bill Amount
class InvalidBillException extends Exception {
    public InvalidBillException(String message) {
        super(message);
    }
}

// Patient Class
class Patient {

    int patientId;
    String patientName;
    int age;
    String gender;
    String disease;
    String contact;
    double billAmount;

    // Constructor
    Patient(int patientId, String patientName, int age,
            String gender, String disease,
            String contact, double billAmount) {

        this.patientId = patientId;
        this.patientName = patientName;
        this.age = age;
        this.gender = gender;
        this.disease = disease;
        this.contact = contact;
        this.billAmount = billAmount;
    }

    // Display Patient Details
    void display() {

        System.out.println("Patient ID: " + patientId);
        System.out.println("Patient Name: " + patientName);
        System.out.println("Age: " + age);
        System.out.println("Gender: " + gender);
        System.out.println("Disease: " + disease);
        System.out.println("Contact: " + contact);
        System.out.println("Bill Amount: Rs. " + billAmount);

        System.out.println("------------------------");
    }
}

// Main Hospital Management System
public class HOSPITALMANAGEMENT  {

    // HashMap: Key = Patient ID, Value = Patient Object
    static HashMap<Integer, Patient> patients = new HashMap<>();

    static Scanner sc = new Scanner(System.in);

    // Add Patient
    static void addPatient()
            throws DuplicatePatientException,
                   InvalidAgeException,
                   InvalidBillException {

        System.out.print("Enter Patient ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (patients.containsKey(id)) {
            throw new DuplicatePatientException(
                    "Patient ID already exists!");
        }

        System.out.print("Enter Patient Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        if (age <= 0 || age > 120) {
            throw new InvalidAgeException(
                    "Please enter a valid patient age!");
        }

        System.out.print("Enter Gender: ");
        String gender = sc.nextLine();

        System.out.print("Enter Disease: ");
        String disease = sc.nextLine();

        System.out.print("Enter Contact Number: ");
        String contact = sc.nextLine();

        System.out.print("Enter Bill Amount: ");
        double bill = sc.nextDouble();

        if (bill < 0) {
            throw new InvalidBillException(
                    "Bill amount cannot be negative!");
        }

        Patient p = new Patient(id, name, age, gender,
                                disease, contact, bill);

        patients.put(id, p);

        System.out.println("Patient added successfully!");
    }

    // Display All Patients
    static void displayPatients() {

        if (patients.isEmpty()) {
            System.out.println("No patients available!");
            return;
        }

        for (Map.Entry<Integer, Patient> entry :
                patients.entrySet()) {

            entry.getValue().display();
        }
    }

    // Search Patient
    static void searchPatient()
            throws PatientNotFoundException {

        System.out.print("Enter Patient ID: ");
        int id = sc.nextInt();

        if (!patients.containsKey(id)) {
            throw new PatientNotFoundException(
                    "Patient not found!");
        }

        patients.get(id).display();
    }

    // Update Patient
    static void updatePatient()
            throws PatientNotFoundException,
                   InvalidAgeException,
                   InvalidBillException {

        System.out.print("Enter Patient ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (!patients.containsKey(id)) {
            throw new PatientNotFoundException(
                    "Patient not found!");
        }

        Patient p = patients.get(id);

        System.out.print("Enter New Patient Name: ");
        p.patientName = sc.nextLine();

        System.out.print("Enter New Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        if (age <= 0 || age > 120) {
            throw new InvalidAgeException(
                    "Invalid patient age!");
        }

        p.age = age;

        System.out.print("Enter New Gender: ");
        p.gender = sc.nextLine();

        System.out.print("Enter New Disease: ");
        p.disease = sc.nextLine();

        System.out.print("Enter New Contact: ");
        p.contact = sc.nextLine();

        System.out.print("Enter New Bill Amount: ");
        double bill = sc.nextDouble();

        if (bill < 0) {
            throw new InvalidBillException(
                    "Invalid bill amount!");
        }

        p.billAmount = bill;

        System.out.println("Patient updated successfully!");
    }

    // Delete Patient
    static void deletePatient()
            throws PatientNotFoundException {

        System.out.print("Enter Patient ID: ");
        int id = sc.nextInt();

        if (!patients.containsKey(id)) {
            throw new PatientNotFoundException(
                    "Patient not found!");
        }

        patients.remove(id);

        System.out.println("Patient deleted successfully!");
    }

    // Search Patient By Disease
    static void searchByDisease() {

        sc.nextLine();

        System.out.print("Enter Disease: ");
        String disease = sc.nextLine();

        boolean found = false;

        for (Patient p : patients.values()) {

            if (p.disease.equalsIgnoreCase(disease)) {

                p.display();
                found = true;
            }
        }

        if (!found) {
            System.out.println(
                    "No patients found with this disease!");
        }
    }

    // Main Method
    public static void main(String[] args) {

        int choice = 0;

        do {

            try {

                System.out.println(
                    "\n===== HOSPITAL MANAGEMENT SYSTEM =====");

                System.out.println("1. Add Patient");
                System.out.println("2. Display All Patients");
                System.out.println("3. Search Patient");
                System.out.println("4. Update Patient");
                System.out.println("5. Delete Patient");
                System.out.println("6. Search By Disease");
                System.out.println("7. Exit");

                System.out.print("Enter Choice: ");

                choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        addPatient();
                        break;

                    case 2:
                        displayPatients();
                        break;

                    case 3:
                        searchPatient();
                        break;

                    case 4:
                        updatePatient();
                        break;

                    case 5:
                        deletePatient();
                        break;

                    case 6:
                        searchByDisease();
                        break;

                    case 7:
                        System.out.println(
                                "Thank you for using Hospital Management System!");
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }

            } catch (PatientNotFoundException |
                     DuplicatePatientException |
                     InvalidAgeException |
                     InvalidBillException e) {

                System.out.println("Error: " + e.getMessage());

            } catch (InputMismatchException e) {

                System.out.println(
                        "Please enter valid input!");

                sc.nextLine();

            } catch (Exception e) {

                System.out.println("Error: " + e.getMessage());

                sc.nextLine();
            }

        } while (choice != 7);

        sc.close();
    }
}