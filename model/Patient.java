package model;

public class Patient extends User {
    private String gender;
    private String medicalHistory;
    private int age;

    public Patient()
    {
        super();
        this.gender="";
        this.medicalHistory="";
        this.age=0;
    }

    public Patient(int id,String name,String email,String password,String gender,String medicalHistory,int age)
    {
        super(id,name,email,password);
        this.gender=gender;
        this.medicalHistory=medicalHistory;
        this.age=age;
    }

    public String getRole()
    {
        return "Patient";
    }

    public int getAge()
    {
        return this.age;
    }

    public void setAge(int age)
    {
        this.age=age;
    }

    public String getGender()
    {
        return this.gender;
    }

    public void setGender(String gender)
    {
        this.gender=gender;
    }

    public String getMedicalHistory()
    {
        return this.medicalHistory;
    }

    public void setMedicalHistory(String medicalHistory)
    {
        this.medicalHistory=medicalHistory;
    }

    @Override
    public String toString()
    {
        String flag=super.toString();
        return flag+", Age="+this.age+", Gender="+this.gender+", Medical History="+this.medicalHistory;
    }
}
