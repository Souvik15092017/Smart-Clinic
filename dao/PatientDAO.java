package dao;

import java.sql.*;
import java.util.List;
import java.util.ArrayList;

import model.Patient;
import util.DatabaseUtil;

public class PatientDAO {
    public boolean addPatient(Patient p)
    {
        Connection conn=null;
        PreparedStatement preparedStatement=null;
        try{
            conn=DatabaseUtil.getConnection();
            if(conn==null)
            return false;

            String query="INSERT INTO PATIENTS(ID,NAME,EMAIL,PASSWORD,AGE,GENDER,MEDICAL_HISTORY)VALUES(?,?,?,?,?,?,?);";
            preparedStatement=conn.prepareStatement(query);

            preparedStatement.setInt(1, p.getId());
            preparedStatement.setString(2, p.getName());
            preparedStatement.setString(3, p.getEmail());
            preparedStatement.setString(4, p.getPassword());
            preparedStatement.setInt(5, p.getAge());
            preparedStatement.setString(6, p.getGender());
            preparedStatement.setString(7, p.getMedicalHistory());

            int rows_affected=preparedStatement.executeUpdate();
            if(rows_affected>0)
            {
                return true;
            }
            else
            {
                return false;
            }
        }
        catch(SQLException e)
        {
            System.out.println("Error occured in creating the prepared Statement!:"+e.getMessage());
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
                System.out.println("The error occured in wrapping up resources:"+e.getMessage());
            }
        }
    }
    public Patient getPatientById(int id)
    {
        Connection conn=null;
        PreparedStatement preparedStatement=null;

        try{
            conn=DatabaseUtil.getConnection();
            if(conn==null)
            return null;

            String query="SELECT * FROM PATIENTS WHERE ID=?;";
            preparedStatement=conn.prepareStatement(query);
            preparedStatement.setInt(1, id);

            ResultSet res=preparedStatement.executeQuery();
            if(res.next())
            {
                int patientID=res.getInt("ID");
                String name=res.getString("NAME");
                String mail=res.getString("EMAIL");
                String password=res.getString("PASSWORD");
                int age=res.getInt("AGE");
                String gender=res.getString("GENDER");
                String medical_history=res.getString("MEDICAL_HISTORY");

                res.close();
                preparedStatement.close();
                conn.close();

                return new Patient(patientID, name, mail, password, gender, medical_history, age);
            }
            else
            {
                return null;
            }
        }
        catch(SQLException e)
        {
            System.out.println("Error in the prepared statement category:"+e.getMessage());
            return null;
        }
    }

    public List<Patient> getAllPatients()
    {
        List<Patient> patients=new ArrayList<>();
        Connection conn=null;
        PreparedStatement preparedStatement=null;
        ResultSet res=null;

        try{
            conn=DatabaseUtil.getConnection();
            if(conn==null)
            return patients;

            String query="SELECT * FROM PATIENTS;";
            preparedStatement=conn.prepareStatement(query);
            res=preparedStatement.executeQuery();

            while(res.next())
            {
                int id = res.getInt("ID");
                String name = res.getString("NAME");
                String email = res.getString("EMAIL");
                String password = res.getString("PASSWORD");
                int age=res.getInt("AGE");
                String gender = res.getString("GENDER");
                String medical_history = res.getString("MEDICAL_HISTORY");

                Patient patient=new Patient(id, name, email, password, gender, medical_history, age);
                patients.add(patient);
            }
        }
        catch(SQLException e)
        {
            System.out.println("Problem in prepared Statement:"+e.getMessage());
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
                System.out.println("Failure is cleaning the resources!:"+e.getMessage());
            }
        }
        return patients;
    }

    public boolean updatePatient(Patient p)
    {
        Connection conn=null;
        PreparedStatement preparedStatement=null;

        try{
            conn=DatabaseUtil.getConnection();
            if(conn==null)
            return false;

            String query="UPDATE PATIENTS SET NAME=?,EMAIL=?,PASSWORD=?,AGE=?,GENDER=?,MEDICAL_HISTORY=? WHERE ID=?;";
            preparedStatement=conn.prepareStatement(query);
            preparedStatement.setString(1, p.getName());
            preparedStatement.setString(2, p.getEmail());
            preparedStatement.setString(3, p.getPassword());
            preparedStatement.setInt(4,p.getAge());
            preparedStatement.setString(5, p.getGender());
            preparedStatement.setString(6, p.getMedicalHistory());
            preparedStatement.setInt(7,p.getId());

            int rows_affected=preparedStatement.executeUpdate();

            if(rows_affected>0)
            {
                return true;
            }

            else
            {
                return false;
            }
            
        }
        catch(SQLException e)
        {
            System.out.println("Sorry the prepared statement failed:"+e.getMessage());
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
                System.out.println("Difficulty is cleaning the resources:"+e.getMessage());
            }
        }
    }

    public boolean deletePatient(int id) 
    {

        Connection conn = null;
        PreparedStatement ps = null;

        try {
            conn = DatabaseUtil.getConnection();
            if (conn == null) return false;

            String query = "DELETE FROM PATIENTS WHERE ID = ?;";
            ps = conn.prepareStatement(query);
            ps.setInt(1, id);

            int rows = ps.executeUpdate();
            return rows > 0;
        } 

        catch (SQLException e) 
        {
            System.out.println("Error deleting patient: " + e.getMessage());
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
