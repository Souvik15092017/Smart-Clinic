package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import model.Appointment;
import model.Prescription;
import util.DatabaseUtil;


public class PrescriptionDAO {
    
    public boolean addPrescription(Prescription p)
    {
        Connection conn=null;
        PreparedStatement preparedStatement=null;
        try
        {
            conn=DatabaseUtil.getConnection();
            if(conn==null)
            return false;

            String query="INSERT INTO PRESCRIPTIONS(APPOINTMENT_ID,DIAGNOSIS,MEDICINES) VALUES (?,?,?);";
            preparedStatement=conn.prepareStatement(query);
            StringBuilder medicinestr=new StringBuilder();
            for(String med : p.getMedicine())
            {
                medicinestr.append(med).append(",");
            }
            if(medicinestr.length()>0)
            {
                medicinestr.setLength(medicinestr.length()-1);
            }
            preparedStatement.setInt(1,p.getAppointment().getId());
            preparedStatement.setString(2, p.getDiagnosis());
            preparedStatement.setString(3, medicinestr.toString());

            int rows_affected=preparedStatement.executeUpdate();
            if(rows_affected>0)
            return true;
            else
            return false;
        }
        catch(SQLException e)
        {
            System.out.println("Error in prepared statement:"+e.getMessage());
            return false;
        }

        finally
        {
            try
            {
                if(preparedStatement!=null)
                preparedStatement.close();
                if(conn!=null)
                conn.close();
            }
            catch(SQLException e)
            {
                System.out.println("The clean up has failed:"+e.getMessage());
                return false;
            }
        }
    }

    public Prescription getPrescriptionByAppointmentId(int appointmentId)
    {
        Connection conn=null;
        PreparedStatement preparedStatement=null;
        ResultSet res=null;
        try
        {
            conn=DatabaseUtil.getConnection();
            if(conn==null)
            return null;

            String query="SELECT * FROM PRESCRIPTIONS WHERE APPOINTMENT_ID=?;";
            preparedStatement=conn.prepareStatement(query);
            preparedStatement.setInt(1, appointmentId);
            res=preparedStatement.executeQuery();
            if(res.next())
            {
                int id=res.getInt("ID");
                String diagnosis=res.getString("DIAGNOSIS");
                String medicinesText=res.getString("MEDICINES");

                List<String> medicines = new ArrayList<>();
                if (medicinesText != null && !medicinesText.isEmpty()) {
                    String[] medArray = medicinesText.split(",");
                    medicines = Arrays.asList(medArray);
                }

                AppointmentDAO appointmentDAO=new AppointmentDAO();
                Appointment appointment=appointmentDAO.getAppointmentById(appointmentId);

                Prescription prescription=new Prescription(id, appointment, diagnosis, medicines);
                return prescription;

            }
            else
            {
                return null;
            }
        }
        catch(SQLException e)
        {
            System.out.println("Sorry problem in the prepared statement:"+e.getMessage());
            return null;
        }
        finally
        {
            try
            {
                if(res!=null)
                res.close();
                if(preparedStatement!=null)
                preparedStatement.close();
                if(conn!=null)
                conn.close();
            }
            catch(SQLException e)
            {
                System.out.println("Problem in clearing the resources!");
                return null;
            }
        }

    }
    public List<Prescription> getAllPrescriptions() 
    {
        List<Prescription> prescriptions = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try 
        {
            conn = DatabaseUtil.getConnection();
            if (conn == null) return prescriptions;

            String query = "SELECT * FROM PRESCRIPTIONS;";
            ps = conn.prepareStatement(query);
            rs = ps.executeQuery();

            AppointmentDAO appointmentDAO = new AppointmentDAO();

            while (rs.next()) 
            {
                int id = rs.getInt("ID");
                int appointmentId = rs.getInt("APPOINTMENT_ID");
                String diagnosis = rs.getString("DIAGNOSIS");
                String medicinesText = rs.getString("MEDICINES");

                List<String> medicines = new ArrayList<>();
                if (medicinesText != null && !medicinesText.isEmpty()) 
                {
                    String[] medArray = medicinesText.split(",");
                    medicines = Arrays.asList(medArray);
                }

                Appointment appointment = appointmentDAO.getAppointmentById(appointmentId);

                prescriptions.add(new Prescription(id, appointment, diagnosis, medicines));
            }

        } 
        catch (SQLException e) 
        {
            System.out.println("Error fetching prescriptions: " + e.getMessage());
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

        return prescriptions;
    }

    public boolean deletePrescription(int id) 
    {
        Connection conn = null;
        PreparedStatement ps = null;

        try 
        {
            conn = DatabaseUtil.getConnection();
            if (conn == null) return false;

            String query = "DELETE FROM PRESCRIPTIONS WHERE ID = ?;";
            ps = conn.prepareStatement(query);
            ps.setInt(1, id);

            int rows = ps.executeUpdate();
            return rows > 0;

        } 
        catch (SQLException e) 
        {
            System.out.println("Error deleting prescription: " + e.getMessage());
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
                System.out.println("Cleanup failed: " + e.getMessage());
            }
        }
    }
}
