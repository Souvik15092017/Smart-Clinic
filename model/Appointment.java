package model;

import java.time.LocalDate;
import java.time.LocalTime;

public class Appointment {
    private int appointmentId;
    private Doctor doctor;
    private Patient patient;
    LocalDate date;
    LocalTime time;
    String status;

    public Appointment()
    {
        this.appointmentId=0;
        this.doctor=null;
        this.patient=null;
        this.date=LocalDate.now();
        this.time=LocalTime.now();
        this.status="";
    }

    public Appointment(int id,Doctor doctor,Patient patient,LocalDate date,LocalTime time,String status)
    {
        this.appointmentId=id;
        this.doctor=doctor;
        this.patient=patient;
        this.date=date;
        this.time=time;
        this.status=status;
    }

    public int getId()
    {
        return this.appointmentId;
    }

    public void setId(int id)
    {
        this.appointmentId=id;
    }

    public Doctor getDoctor()
    {
        return this.doctor;
    }

    public void setDoctor(Doctor doc)
    {
        this.doctor=doc;
    }

    public Patient getPatient()
    {
        return this.patient;
    }

    public void setPatient(Patient pt)
    {
        this.patient=pt;
    }

    public LocalDate getDate()
    {
        return this.date;
    }

    public void setDate(LocalDate dt)
    {
        this.date=dt;
    }

    public LocalTime getTime()
    {
        return this.time;
    }

    public void setTime(LocalTime time)
    {
        this.time=time;
    }

    public String getStatus()
    {
        return this.status;
    }

    public void setStatus(String status)
    {
        this.status=status;
    }

    @Override
    public String toString()
    {
        return "Appointment ["+"ID="+this.appointmentId+", Doctor="+this.doctor.getName()+", Patient="
                +this.patient.getName()+", Date="+this.date+", Time="+this.time+", Status="+this.status+"]";
    }
}
