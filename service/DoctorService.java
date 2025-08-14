package service;

import dao.DoctorDAO;
import model.Doctor;
import java.util.List;

public class DoctorService {
    private DoctorDAO doctorDAO;
    public DoctorService()
    {
        doctorDAO=new DoctorDAO();
    }

    public boolean addDoctor(Doctor d)
    {
        return doctorDAO.addDoctor(d);
    }

    public Doctor getDoctorbyID(int id)
    {
        return doctorDAO.getDoctorbyID(id);
    }

    public List<Doctor> getAllDoctors()
    {
        List<Doctor> doctors=doctorDAO.getAllDoctors();
        return doctors;
    }

    public boolean updateDoctor(Doctor d)
    {
        return doctorDAO.updateDoctor(d);
    }

    public boolean deleteDoctor(int id)
    {
        return doctorDAO.deleteDoctor(id);
    }

}
