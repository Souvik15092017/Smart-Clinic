package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import model.Doctor;
import util.DatabaseUtil;

public class DoctorDAO {
    public boolean addDoctor(Doctor d)
    {
        try{
            Connection conn=DatabaseUtil.getConnection();
            if(conn==null)
                return false;

            String query= "INSERT INTO Doctors(ID,NAME,EMAIL,PASSWORD,SPECIALISATION,AVAILABILITY)VALUES(?,?,?,?,?,?);";
            PreparedStatement preparedStatement=conn.prepareStatement(query);
            preparedStatement.setInt(1, d.getId());
            preparedStatement.setString(2, d.getName());
            preparedStatement.setString(3, d.getEmail());
            preparedStatement.setString(4,d.getPassword());
            preparedStatement.setString(5,d.getSpecialisation());
            preparedStatement.setString(6,d.getAvailability());

            int rows_affected=preparedStatement.executeUpdate();

            preparedStatement.close();
            conn.close();
            
            if(rows_affected>0)
            return true;
            else
            return false;

        }
        catch(SQLException e)
        {
            System.out.println("Error has occured in adding elements in databsee:"+e.getMessage());
            return false;
        }

    }

    public Doctor getDoctorbyID(int id)
    {
        try
        {
            Connection conn=DatabaseUtil.getConnection();
            if(conn==null)
            return null;

            String query="SELECT * FROM Doctors Where ID=?;";
            PreparedStatement preparedStatement=conn.prepareStatement(query);
            preparedStatement.setInt(1, id);
            ResultSet res=preparedStatement.executeQuery();
            if(res.next())
            {
                int doctorId=res.getInt("ID");
                String name=res.getString("NAME");
                String Email=res.getString("EMAIL");
                String password=res.getString("PASSWORD");
                String specialisation=res.getString("SPECIALISATION");
                String availability=res.getString("AVAILABILITY");

                preparedStatement.close();
                res.close();
                conn.close();

                return new Doctor(doctorId,name,Email,password,specialisation,availability);
            }
            else
            {
                return null;
            }
        }
        catch(SQLException e)
        {
            System.out.println("Sorry the statement could not be prepared:"+e.getMessage());
            return null;
        }
    }
    public List<Doctor> getAllDoctors() {

        List<Doctor> doctors = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            conn = DatabaseUtil.getConnection();
            if (conn == null) return doctors;

            String query = "SELECT * FROM Doctors;";
            ps = conn.prepareStatement(query);
            rs = ps.executeQuery();

            while (rs.next()) {
                int id = rs.getInt("ID");
                String name = rs.getString("NAME");
                String email = rs.getString("EMAIL");
                String password = rs.getString("PASSWORD");
                String specialisation = rs.getString("SPECIALISATION");
                String availability = rs.getString("AVAILABILITY");

                Doctor doctor = new Doctor(id, name, email, password, specialisation, availability);
                doctors.add(doctor);
            }
        } 
        catch (SQLException e) {

            System.out.println("Error fetching all doctors: " + e.getMessage());
        } 
        finally {
            try {
                if (rs != null) rs.close();
                if (ps != null) ps.close();
                if (conn != null) conn.close();
            } 
            catch (SQLException e) {
                System.out.println("Cleanup error: " + e.getMessage());
            }
        }

        return doctors;
    }

    public boolean updateDoctor(Doctor d)
    {
        Connection conn=null;
        PreparedStatement preparedStatement=null;

        try{
            conn=DatabaseUtil.getConnection();
            if(conn==null)
            {
                return false;
            }
            String query="UPDATE DOCTORS SET NAME=?,EMAIL=?,PASSWORD=?,SPECIALISATION=?,AVAILABILITY=? WHERE ID=?;";
            preparedStatement=conn.prepareStatement(query);
            preparedStatement.setString(1,d.getName());
            preparedStatement.setString(2,d.getEmail());
            preparedStatement.setString(3,d.getPassword());
            preparedStatement.setString(4, d.getSpecialisation());
            preparedStatement.setString(5, d.getAvailability());
            preparedStatement.setInt(6,d.getId());

            int rows_affected=preparedStatement.executeUpdate();

            if(rows_affected>0)
            return true;
            else
            return false;

        }
        catch(SQLException e)
        {
            System.out.println("Error updating the doctors:"+e.getMessage());
            return false;
        }

        finally{
            try{
                if(preparedStatement!=null)
                preparedStatement.close();

                if(conn!=null)
                conn.close();
            }
            catch(SQLException e)
            {
                System.out.println("Clean up error:"+e.getMessage());
            }
        }
        
    }

    public boolean deleteDoctor(int id) 
    {

        Connection conn = null;
        PreparedStatement ps = null;

        try {
            conn = DatabaseUtil.getConnection();
            if (conn == null) return false;

            String query = "DELETE FROM Doctors WHERE ID = ?;";
            ps = conn.prepareStatement(query);
            ps.setInt(1, id);

            int rows = ps.executeUpdate();
            return rows > 0;
        } 

        catch (SQLException e) 
        {
            System.out.println("Error deleting doctor: " + e.getMessage());
            return false;
        } 
        finally {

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
