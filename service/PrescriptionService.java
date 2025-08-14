package service;

import java.util.List;

import dao.PrescriptionDAO;

import model.Prescription;

public class PrescriptionService 
{

    private PrescriptionDAO prescriptionDAO;

    public PrescriptionService() 
    {
        prescriptionDAO = new PrescriptionDAO();
    }

    public boolean addPrescription(Prescription p) 
    {
        return prescriptionDAO.addPrescription(p);
    }

    public Prescription getPrescriptionByAppointmentId(int appointmentId) 
    {
        return prescriptionDAO.getPrescriptionByAppointmentId(appointmentId);
    }

    public List<Prescription> getAllPrescriptions() 
    {
        return prescriptionDAO.getAllPrescriptions();
    }

    public boolean deletePrescription(int id) 
    {
        return prescriptionDAO.deletePrescription(id);
    }
}
