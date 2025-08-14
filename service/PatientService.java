package service;

import dao.PatientDAO;
import model.Patient;
import java.util.List;

public class PatientService {
    private PatientDAO patientDAO;
    public PatientService()
    {
        patientDAO=new PatientDAO();
    }

    public boolean addPatient(Patient p)
    {
        return patientDAO.addPatient(p);
    }

    public Patient getPatientById(int id)
    {
        return patientDAO.getPatientById(id);
    }

    public List<Patient> getAllPatients()
    {
        List<Patient> patients;
        patients=patientDAO.getAllPatients();
        return patients;
    }

    public boolean updatePatient(Patient p)
    {
        return patientDAO.updatePatient(p);
    }

    public boolean deletePatient(int id)
    {
        return patientDAO.deletePatient(id);
    }
}
