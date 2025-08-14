package dao;

import util.DatabaseUtil;
import model.Appointment;
import model.Doctor;
import model.Patient;

import java.sql.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import java.util.ArrayList;

public class AppointmentDAO {
    public boolean addAppointment(Appointment a)
    {
        Connection conn=null;
        PreparedStatement preparedStatement=null;

        try
        {
            conn=DatabaseUtil.getConnection();
            String query="INSERT INTO APPOINTMENTS(DOCTOR_ID,PATIENT_ID,DATE,TIME,STATUS)VALUES(?,?,?,?,?);";
            preparedStatement=conn.prepareStatement(query);
            preparedStatement.setInt(1, a.getDoctor().getId());
            preparedStatement.setInt(2,a.getPatient().getId());
            preparedStatement.setDate(3, java.sql.Date.valueOf(a.getDate()));
            preparedStatement.setTime(4, java.sql.Time.valueOf(a.getTime()));
            preparedStatement.setString(5, a.getStatus());
            int rows_affected=preparedStatement.executeUpdate();
            if(rows_affected>0)
            {
                return true;
            }
            else{
                return false;
            }

        }
        catch(SQLException e)
        {
            System.out.println("there was an error is prepared statement:"+e.getMessage());
            return false;
        }

        finally
        {
            try{
                if(preparedStatement!=null)
                preparedStatement.close();

                if(conn!=null)
                conn.close();
            }
            catch(SQLException e)
            {
                System.out.println("Error in closing the connections:"+e.getMessage());
            }
        }
    }
    public Appointment getAppointmentById(int id) {

        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            conn = DatabaseUtil.getConnection();
            if (conn == null) return null;

            String query = "SELECT * FROM APPOINTMENTS WHERE ID = ?;";
            ps = conn.prepareStatement(query);
            ps.setInt(1, id);
            rs = ps.executeQuery();

            if (rs.next()) {
                int doctorId = rs.getInt("DOCTOR_ID");
                int patientId = rs.getInt("PATIENT_ID");
                LocalDate date = rs.getDate("DATE").toLocalDate();
                LocalTime time = rs.getTime("TIME").toLocalTime();
                String status = rs.getString("STATUS");

                Doctor doctor = new DoctorDAO().getDoctorbyID(doctorId);
                Patient patient = new PatientDAO().getPatientById(patientId);

                return new Appointment(id, doctor, patient, date, time, status);
            } 
            else 
            {
                return null;
            }

        } 
        catch (SQLException e) {
            System.out.println("Error fetching appointment by ID: " + e.getMessage());
            return null;
        } 
        finally {
            try 
            {
                if (rs != null) rs.close();
                if (ps != null) ps.close();
                if (conn != null) conn.close();
            } 
            catch (SQLException e) 
            {
                System.out.println("Error closing resources: " + e.getMessage());
            }
        }
    }

    public List<Appointment> getAllAppointments() 
    {

        List<Appointment> appointments = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try 
        {
            conn = DatabaseUtil.getConnection();
            if (conn == null) return appointments;

            String query = "SELECT * FROM APPOINTMENTS;";
            ps = conn.prepareStatement(query);
            rs = ps.executeQuery();

            while (rs.next()) 
            {
                int id = rs.getInt("ID");
                int doctorId = rs.getInt("DOCTOR_ID");
                int patientId = rs.getInt("PATIENT_ID");
                LocalDate date = rs.getDate("DATE").toLocalDate();
                LocalTime time = rs.getTime("TIME").toLocalTime();
                String status = rs.getString("STATUS");

                Doctor doctor = new DoctorDAO().getDoctorbyID(doctorId);
                Patient patient = new PatientDAO().getPatientById(patientId);

                Appointment a = new Appointment(id, doctor, patient, date, time, status);
                appointments.add(a);
            }

        } 
        catch (SQLException e) 
        {
            System.out.println("Error fetching appointments: " + e.getMessage());
        } 
        finally 
        {
            try 
            {
                if (rs != null) rs.close();
                if (ps != null) ps.close();
                if (conn != null) conn.close();
            } 
            catch (SQLException e) 
            {
                System.out.println("Cleanup error: " + e.getMessage());
            }
        }

        return appointments;
    }

    public List<Appointment> getAppointmentsByDoctorId(int doctorId)
    {
        List<Appointment> appointment=new ArrayList<>();
        Connection conn=null;
        ResultSet res=null;
        PreparedStatement preparedStatement=null;

        try
        {
            conn=DatabaseUtil.getConnection();
            if(conn==null)
            return appointment;

            String query="SELECT * FROM APPOINTMENTS WHERE DOCTOR_ID=?;";
            preparedStatement=conn.prepareStatement(query);
            preparedStatement.setInt(1, doctorId);
            res=preparedStatement.executeQuery();

            DoctorDAO doctorDAO=new DoctorDAO();
            Doctor doctor=doctorDAO.getDoctorbyID(doctorId);
            PatientDAO patientDAO=new PatientDAO();
            while(res.next())
            {
                int appointment_id=res.getInt("ID");
                // int doctor_id=res.getInt("DOCTOR_ID");
                int patient_id=res.getInt("PATIENT_ID");
                LocalDate date=res.getDate("DATE").toLocalDate();
                LocalTime time=res.getTime("TIME").toLocalTime();
                String status=res.getString("STATUS");

                
                Patient patient=patientDAO.getPatientById(patient_id);

                Appointment apt=new Appointment(appointment_id, doctor, patient, date, time, status);
                appointment.add(apt);

            }


        }
        catch(SQLException e)
        {
            System.out.println("Fault in prepared statemnt:"+e.getMessage());
        }

        finally
        {
            try{
                if(res!=null)
                res.close();
                if(preparedStatement!=null)
                preparedStatement.close();
                if(conn!=null)
                conn.close();
            }
            catch(SQLException e)
            {
                System.out.println("Clean up problem:"+e.getMessage());
            }
        }
        return appointment;
    }

    public List<Appointment> getAppointmentsByPatientId(int patientId) 
    {
        List<Appointment> appointments = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            conn = DatabaseUtil.getConnection();
            if (conn == null) return appointments;

            String query = "SELECT * FROM APPOINTMENTS WHERE PATIENT_ID = ?;";
            ps = conn.prepareStatement(query);
            ps.setInt(1, patientId);
            rs = ps.executeQuery();

            DoctorDAO doctorDAO = new DoctorDAO();
            PatientDAO patientDAO = new PatientDAO();
            Patient patient = patientDAO.getPatientById(patientId);

            while (rs.next()) 
            {
                int appointmentId = rs.getInt("ID");
                int doctorId = rs.getInt("DOCTOR_ID");
                LocalDate date = rs.getDate("DATE").toLocalDate();
                LocalTime time = rs.getTime("TIME").toLocalTime();
                String status = rs.getString("STATUS");

                Doctor doctor = doctorDAO.getDoctorbyID(doctorId);

                Appointment appointment = new Appointment(appointmentId, doctor, patient, date, time, status);
                appointments.add(appointment);
            }

        } 
        catch (SQLException e) 
        {
        System.out.println("Error retrieving appointments by patient ID: " + e.getMessage());
        } 
        finally 
        {
            try 
            {
                if (rs != null) rs.close();
                if (ps != null) ps.close();
                if (conn != null) conn.close();
            } 
            catch (SQLException e) 
            {
                System.out.println("Cleanup error: " + e.getMessage());
            }
        }

        return appointments;
    }

    public boolean updateAppointmentStatus(int appointmentId, String newStatus) 
    {
        Connection conn = null;
        PreparedStatement ps = null;

        try 
        {
            conn = DatabaseUtil.getConnection();
            if (conn == null) return false;

            String query = "UPDATE APPOINTMENTS SET STATUS = ? WHERE ID = ?;";
            ps = conn.prepareStatement(query);
            ps.setString(1, newStatus);
            ps.setInt(2, appointmentId);

            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;
        
        } 
        catch (SQLException e) 
        {
            System.out.println("Error updating appointment status: " + e.getMessage());
            return false;
        } 
        finally 
        {
            try 
            {
                if (ps != null) ps.close();
                if (conn != null) conn.close();
            } 
            catch (SQLException e) 
            {
                System.out.println("Cleanup error: " + e.getMessage());
            }
        }
    }

    public boolean deleteAppointment(int appointmentId) 
    {
        Connection conn = null;
        PreparedStatement ps = null;

        try 
        {
            conn = DatabaseUtil.getConnection();
            if (conn == null) return false;

            String query = "DELETE FROM APPOINTMENTS WHERE ID = ?;";
            ps = conn.prepareStatement(query);
            ps.setInt(1, appointmentId);

            int rows = ps.executeUpdate();
            return rows > 0;

        } 
        catch (SQLException e) 
        {
            System.out.println("Error deleting appointment: " + e.getMessage());
            return false;
        } 
        finally 
        {
            try 
            {
                if (ps != null) ps.close();
                if (conn != null) conn.close();
            } 
            catch (SQLException e) 
            {
                System.out.println("Cleanup error: " + e.getMessage());
            }
        }
    }

}
