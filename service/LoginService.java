package service;

import dao.DoctorDAO;
import dao.PatientDAO;
import model.Doctor;
import model.Patient;
import java.util.List;

public class LoginService {
    
    public Doctor loginDoctor(String email,String password)
    {
        List<Doctor> doctors;
        DoctorDAO doctorDAO=new DoctorDAO();
        doctors=doctorDAO.getAllDoctors();
        for(Doctor doc : doctors)
        {
            if(doc.getEmail().equalsIgnoreCase(email) && doc.getPassword().equalsIgnoreCase(password))
            {
                return doc;
            }
        }
        return null;
    }

    public Patient loginPatient(String email,String password)
    {
        List<Patient> patients;
        PatientDAO patientDAO=new PatientDAO();
        patients=patientDAO.getAllPatients();

        for(Patient pat : patients)
        {
            if(pat.getEmail().equalsIgnoreCase(email) && pat.getPassword().equalsIgnoreCase(password))
            {
                return pat;
            }
        }
        return null;
    }
}
