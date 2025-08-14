package service;

import model.Appointment;
import dao.AppointmentDAO;
import java.util.List;

public class AppointmentService {
    private AppointmentDAO appointmentDAO;

    public AppointmentService()
    {
        appointmentDAO=new AppointmentDAO();
    }

    public boolean addAppointment(Appointment a)
    {
        return appointmentDAO.addAppointment(a);
    }

    public Appointment getAppointmentById(int id)
    {
        return appointmentDAO.getAppointmentById(id);
    }

    public List<Appointment> getAllAppointments()
    {
        List<Appointment> appointments;
        appointments=appointmentDAO.getAllAppointments();
        return appointments;
    }

    public List<Appointment> getAppointmentsByDoctorId(int doctor_id)
    {
        List<Appointment> appointments;
        appointments=appointmentDAO.getAppointmentsByDoctorId(doctor_id);
        return appointments;
    }

    public List<Appointment> getAppointmentsByPatientsId(int patient_id)
    {
        List<Appointment> appointments;
        appointments=appointmentDAO.getAppointmentsByPatientId(patient_id);
        return appointments;
    }

    public boolean updateAppointment(int appointment_id,String newStatus)
    {
        return appointmentDAO.updateAppointmentStatus(appointment_id, newStatus);
    }

    public boolean deleteAppointment(int id)
    {
        return appointmentDAO.deleteAppointment(id);
    }
}
