package model;

import java.util.List;
import java.util.ArrayList;

public class Prescription {
    private int prescriptionId;
    private Appointment appointment;
    String diagnosis;
    List<String> medicine;

    public Prescription()
    {
        this.prescriptionId=0;
        this.appointment=null;
        this.diagnosis="";
        this.medicine=new ArrayList<>();
    }

    public Prescription(int id,Appointment apt,String diagnosis,List<String> ls)
    {
        this.prescriptionId=id;
        this.appointment=apt;
        this.diagnosis=diagnosis;
        this.medicine=ls;
    }

    public int getprescriptionId()
    {
        return this.prescriptionId;
    }

    public void setprescriptionId(int prescriptionId)
    {
        this.prescriptionId=prescriptionId;
    }

    public Appointment getAppointment()
    {
        return this.appointment;
    }

    public void setAppointment(Appointment apt)
    {
        this.appointment=apt;
    }

    public String getDiagnosis()
    {
        return this.diagnosis;
    }

    public void setDiagnosis(String diagnosis)
    {
        this.diagnosis=diagnosis;
    }

    public List<String> getMedicine()
    {
        return this.medicine;
    }

    public void setMedicine(List<String> md)
    {
        this.medicine=md;
    }

    @Override
    public String toString()
    {
        return "Prescription [ID=" + prescriptionId +
           ", Doctor=" + appointment.getDoctor().getName() +
           ", Patient=" + appointment.getPatient().getName() +
           ", Diagnosis=" + diagnosis +
           ", Medicines=" + medicine + "]";
    }
}


