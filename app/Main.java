package app;

import model.*;
import service.*;

import java.util.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class Main {
    private static Scanner sc = new Scanner(System.in);
    private static AdminService adminService = new AdminService();
    private static DoctorService doctorService = new DoctorService();
    private static PatientService patientService = new PatientService();
    private static AppointmentService appointmentService = new AppointmentService();
    private static PrescriptionService prescriptionService = new PrescriptionService();
    private static LoginService loginService = new LoginService();
    private static int prescription_id=1;
    private static int appointment_id=1;

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n==== SMART CLINIC SYSTEM PRESENTS ====\n1. Login as Admin\n2. Login as Doctor\n3. Login as Patient\n4. Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt(); sc.nextLine();
            switch (choice) {
                case 1 -> adminLogin();
                case 2 -> doctorLogin();
                case 3 -> patientLogin();
                case 4 -> {
                    System.out.println("Exiting... Goodbye!");
                    return;
                }
                default -> System.out.println("Invalid choice. Try again.");
            }
        }
    }

    private static void adminLogin() {
        System.out.print("Username: ");
        String username = sc.nextLine();
        System.out.print("Password: ");
        String password = sc.nextLine();
        if (adminService.login(username, password)) {
            System.out.println("Admin login successful.");
            while (true) {
                System.out.println("\n--- Admin Menu ---\n1. Register Doctor\n2. Update Doctor\n3. Delete Doctor\n4. Register Patient\n5. Update Patient\n6. Delete Patient\n7. View Appointments by Doctor ID\n8. View Appointments by Patient ID\n9. View all Doctors.\n10. View all the patients.\n11. Back to Main Menu");
                System.out.print("Choose: ");
                int opt = sc.nextInt(); sc.nextLine();
                switch (opt) {
                    case 1 -> registerDoctor();
                    case 2 -> updateDoctor();
                    case 3 -> deleteDoctor();
                    case 4 -> registerPatient();
                    case 5 -> updatePatient();
                    case 6 -> deletePatient();
                    case 7 -> getAppointmentsByDoctorId();
                    case 8 -> getAppointmentsByPatientId();
                    case 9 -> getAllDoctors();
                    case 10 -> getAllPatients();
                    case 11 -> { return; }
                    default -> System.out.println("Invalid option.");
                }
            }
        } else {
            System.out.println("Invalid admin credentials.");
        }
    }

    private static void doctorLogin() {
        System.out.print("Email: ");
        String email = sc.nextLine();
        System.out.print("Password: ");
        String password = sc.nextLine();
        Doctor doctor = loginService.loginDoctor(email, password);
        if (doctor != null) {
            System.out.println("Doctor login successful.");
            while (true) {
                System.out.println("\n--- Doctor Menu ---\n1. View Appointments\n2. Add Prescription\n3. Back");
                System.out.print("Choose: ");
                int opt = sc.nextInt(); sc.nextLine();
                switch (opt) {
                    case 1 -> getAppointmentsByDoctorId(doctor.getId());
                    case 2 -> addPrescription();
                    case 3 -> { return; }
                    default -> System.out.println("Invalid option.");
                }
            }
        } else {
            System.out.println("Invalid doctor credentials.");
        }
    }

    private static void patientLogin() {
        System.out.print("Email: ");
        String email = sc.nextLine();
        System.out.print("Password: ");
        String password = sc.nextLine();
        Patient patient = loginService.loginPatient(email, password);
        if (patient != null) {
            System.out.println("Patient login successful.");
            while (true) {
                System.out.println("\n--- Patient Menu ---\n1. View All Doctors\n2. Book Appointment\n3. View My Appointments\n4. Cancel Appointment\n5. Back");
                System.out.print("Choose: ");
                int opt = sc.nextInt(); sc.nextLine();
                switch (opt) {
                    case 1 -> getAllDoctors();
                    case 2 -> bookAppointment(patient);
                    case 3 -> getAppointmentsByPatientId(patient.getId());
                    case 4 -> deleteAppointment();
                    case 5 -> { return; }
                    default -> System.out.println("Invalid option.");
                }
            }
        } else {
            System.out.println("Invalid patient credentials.");
        }
    }

    // All helper methods implementation comes next
    private static void registerDoctor()
    {
        System.out.print("Please enter the doctor id:");
        int id=sc.nextInt();
        sc.nextLine();
        System.out.print("Please enter the name of the doctor:");
        String name=sc.nextLine();
        System.out.print("Please enter the email of the doctor:");
        String email=sc.nextLine();
        System.out.print("Please enter the password:");
        String password=sc.nextLine();
        System.out.print("Please enter the specialisation of the doctor:");
        String specialisation=sc.nextLine();
        System.out.print("Enter the availability of the doctor:");
        String availabiity=sc.nextLine();

        Doctor doctor=new Doctor(id, name, email, password, specialisation, availabiity);
        boolean res=doctorService.addDoctor(doctor);
        System.out.println();
        System.out.println();
        if(res==true)
        {
            System.out.println(name+" has been registered successfully!");
        }
        else
        {
            System.out.println("Sorry we could not add the doctor!");
        }

    }

    private static void updateDoctor()
    {
        System.out.print("Please enter the doctor id that needs to be updated:");
        int id=sc.nextInt();
        sc.nextLine();
        System.out.print("Please enter the new name of the doctor:");
        String name=sc.nextLine();
        System.out.print("Please enter the new email of the doctor:");
        String email=sc.nextLine();
        System.out.print("Please enter the new password:");
        String password=sc.nextLine();
        System.out.print("Please enter the new specialisation of the doctor:");
        String specialisation=sc.nextLine();
        System.out.print("Enter the new availability of the doctor:");
        String availabiity=sc.nextLine();

        Doctor doctor=new Doctor(id, name, email, password, specialisation, availabiity);
        boolean res=doctorService.updateDoctor(doctor);
        if(res==true)
        {
            System.out.println("Doctor with the id: "+id+" has been successfully updated!");
        }
        else
        {
            System.out.println("The doctor could not be updated....Sorry!");
        }
    }

    private static void deleteDoctor()
    {
        System.out.print("Please enter the id of the doctor you want to delete:");
        int id=sc.nextInt();
        System.out.println();
        // Once the doctor is deleted delete the pending appointments.
        List<Appointment> appointments=appointmentService.getAppointmentsByDoctorId(id);
        for(Appointment apt : appointments)
        {
            if(apt.getStatus().equalsIgnoreCase("completed")==false)
            {
                appointmentService.deleteAppointment(apt.getId());
            }
        }
        boolean res=doctorService.deleteDoctor(id);
        if(res==true)
        {
            System.out.println("The doctor with id: "+id+" has been successfully deleted!");

        }
        else
        {
            System.out.println("The doctor could not be deleted.....sorry!");
        }
    }

    private static void registerPatient()
    {
        System.out.print("Please enter the patient id:");
        int id=sc.nextInt();
        sc.nextLine();
        System.out.print("Please enter the name of the patient:");
        String name=sc.nextLine();
        System.out.print("Please enter the email of the patient:");
        String email=sc.nextLine();
        System.out.print("Please enter the password:");
        String password=sc.nextLine();
        System.out.print("Please enter the gender of the patient:");
        String gender=sc.nextLine();
        System.out.print("Enter the medical history of the patient:");
        String medical_history=sc.nextLine();
        System.out.print("Enter the age of the patient:");
        int age=sc.nextInt();
        Patient patient=new Patient(id, name, email, password, gender, medical_history, age);
        boolean res=patientService.addPatient(patient);
        if(res==true)
        {
            System.out.println("The patient "+name+" has been registered successfully!");
        }
        else
        {
            System.out.println("Sorry we could not register the patient!");
        }
    }

    private static void updatePatient()
    {
        System.out.print("Please enter the id of the patient u wanna update:");
        int id=sc.nextInt();
        sc.nextLine();
        System.out.print("Please enter the new name of the patient:");
        String name=sc.nextLine();
        System.out.print("Please enter the new email of the patient:");
        String email=sc.nextLine();
        System.out.print("Please enter the new password:");
        String password=sc.nextLine();
        System.out.print("Please enter the gender of the new patient:");
        String gender=sc.nextLine();
        System.out.print("Enter the updated medical history of the patient:");
        String medical_history=sc.nextLine();
        System.out.print("Enter the updated age of the patient:");
        int age=sc.nextInt();
        Patient patient=new Patient(id, name, email, password, gender, medical_history, age);
        boolean res=patientService.updatePatient(patient);
        if(res==true)
        {
            System.out.println("The patient with the id: "+id+" has been successfully updated!");
        }
        else
        {
            System.out.println("The patient could not be updated......Sorry!");
        }
    }
    private static void deletePatient()
    {
        System.out.print("Please enter the id of the patient you wanna delete:");
        int id=sc.nextInt();
        System.out.println();
        List<Appointment> appointments=appointmentService.getAppointmentsByPatientsId(id);
        for(Appointment apt : appointments)
        {
            appointmentService.deleteAppointment(apt.getId());
        }
        boolean res=patientService.deletePatient(id);
        if(res==true)
        {
            System.out.println("The patient with the id: "+id+" has been deleted!");
        }
        else
        {
            System.out.println("Sorry the patient could not be deleted!");
        }
    }
    private static void getAppointmentsByDoctorId()
    {
        System.out.print("Please enter the id of the doctor whose pending appointments you wanna see:");
        int id=sc.nextInt();
        System.out.println();

        List<Appointment> appointments;
        appointments=appointmentService.getAppointmentsByDoctorId(id);

        for(Appointment apt : appointments)
        {
            if(apt.getStatus().equalsIgnoreCase("completed")==false)
            System.out.println(apt.toString());
        }
    }

    private static void getAppointmentsByPatientId()
    {
        System.out.print("Please enter the id of the patient whose upcoming appointments you wanna see:");
        int id=sc.nextInt();
        System.out.println();

        List<Appointment>appointments;
        appointments=appointmentService.getAppointmentsByPatientsId(id);

        for(Appointment apt : appointments)
        {
            if(apt.getStatus().equalsIgnoreCase("completed")==false)
            System.out.println(apt.toString());
        }
    }

    private static void getAppointmentsByDoctorId(int doctor_id)
    {
        List<Appointment> appointments=appointmentService.getAppointmentsByDoctorId(doctor_id);
        for(Appointment apt : appointments)
        {
            System.out.println(apt.toString());
        }

    }

    private static void addPrescription()
    {
        System.out.print("Please enter the appointment id:");
        int appointmentId=sc.nextInt();
        sc.nextLine();
        Appointment appointment=appointmentService.getAppointmentById(appointmentId);
        System.out.print("Please enter the diagnosis:");
        String diagnosis=sc.nextLine();
        System.out.print("Please mention the medicines(separate by commas):");
        String medinices=sc.nextLine();

        List<String> medicines=new ArrayList<>(Arrays.asList(medinices.split(",")));
        
        Prescription prescription=new Prescription(prescription_id, appointment, diagnosis, medicines);
        prescription_id++;

        boolean res=prescriptionService.addPrescription(prescription);
        if(res==true)
        {
            System.out.println("The prescription is added successfully!");
        }
        else
        {
            System.out.println("Sorry the prescription could not be added!");
        }

        boolean file_res=util.FileUtil.savePrescriptionToFile(prescription);
        if(file_res==true)
        {
            System.out.println("Prescription saved to file!");
        }
        else
        {
            System.out.println("Sorry prescription was not saved!");
        }
        appointmentService.updateAppointment(appointmentId, "completed");
    }

    private static void getAllDoctors()
    {
        List<Doctor> doctors=doctorService.getAllDoctors();
        for(Doctor doc : doctors)
        {
            System.out.println(doc.toString());
        }
    }

    private static void getAllPatients()
    {
        List<Patient> patients=patientService.getAllPatients();
        for(Patient pat : patients)
        {
            System.out.println(pat.toString());
        }
    }

    private static void bookAppointment(Patient patient)
    {
        System.out.print("Enter the id of the doctor: ");
        int doctor_id = sc.nextInt();
        sc.nextLine(); // Consume the newline

        Doctor doctor = doctorService.getDoctorbyID(doctor_id);
        if (doctor == null) {
            System.out.println("No doctor found with ID: " + doctor_id);
            return;
        }

        String inputdate = "";
        while (inputdate.isBlank()) {
            System.out.print("Please enter the date (YYYY-MM-DD): ");
            inputdate = sc.nextLine().trim();
            if (inputdate.isBlank()) {
                System.out.println("Date cannot be empty. Please try again.");
            }
        }

        LocalDate date;
        try 
        {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            date = LocalDate.parse(inputdate, formatter);
        } 
        catch (Exception e) 
        {
            System.out.println("Invalid date format. Please follow YYYY-MM-DD.");
            return;
        }  
        String inputTime = "";
        LocalTime time = null;
        while (true) {
            System.out.print("Please enter the time (HH:mm): ");
            inputTime = sc.nextLine().trim();
            try {
                    DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm");
                    time = LocalTime.parse(inputTime, timeFormatter);
                    break; // Valid input
                } 
                catch (Exception e) 
                {
                    System.out.println("Invalid time format. Please try again.");
                }
        }    
        
        Appointment appointment=new Appointment(appointment_id, doctor, patient, date, time, "pending");
        boolean res=appointmentService.addAppointment(appointment);
        
        if(res==true)
        {
            System.out.println("Your appointment has been successfully placed!");
            
        }
        else
        {
            System.out.println("Sorry we could not place the appointment!");
        }

    }

    private static void getAppointmentsByPatientId(int patient_id)
    {
        List<Appointment> appointments=appointmentService.getAppointmentsByPatientsId(patient_id);
        for(Appointment apt : appointments)
        {
            System.out.println(apt.toString());
        }
    }

    private static void deleteAppointment()
    {
        System.out.print("Please enter the appointment id:");
        int appointment_id=sc.nextInt();
        System.out.println();
        boolean res=appointmentService.deleteAppointment(appointment_id);
        if(res==true)
        {
            System.out.println("Appointment is deleted!");
        }
        else
        {
            System.out.println("Sorry could not delete it!");
        }
    }
}

