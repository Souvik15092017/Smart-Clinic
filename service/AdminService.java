package service;

import dao.AdminDAO;
import dao.DoctorDAO;
import dao.PatientDAO;
import model.Doctor;
import model.Patient;

public class AdminService 
{
    private AdminDAO adminDAO = new AdminDAO();
    private DoctorDAO doctorDAO = new DoctorDAO();
    private PatientDAO patientDAO = new PatientDAO();


    public boolean login(String username, String password) 
    {
        return adminDAO.validateAdmin(username, password);
    }

    public void addDoctor(Doctor doctor) 
    {
        doctorDAO.addDoctor(doctor);
    }

    public void deleteDoctorById(int doctorId) 
    {
        doctorDAO.deleteDoctor(doctorId);
    }

  
    public void addPatient(Patient patient) 
    {
        patientDAO.addPatient(patient);
    }

    public void deletePatientById(int patientId) 
    {
        patientDAO.deletePatient(patientId);
    }
}

